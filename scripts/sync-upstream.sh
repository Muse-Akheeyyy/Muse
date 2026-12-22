#!/usr/bin/env bash
# Merges upstream Metrolist into Muse and re-applies branding.
#
# Exit codes:
#   0  branch is ready to push (clean merge, or conflicts resolved by branding rules)
#   3  a conflict needs a human decision; the merge was aborted and nothing changed
#   4  branding drifted after the merge
#   5  the working tree has uncommitted changes
#
# Usage: scripts/sync-upstream.sh [branch-name]
set -euo pipefail
cd "$(git rev-parse --show-toplevel)"

# The merge stages everything in the tree and the abort below cleans untracked
# files, so any uncommitted work would be swept into the sync commit or lost.
# `git status` counts every file a Windows checkout rewrote with LF endings, so
# compare content instead and only treat real edits and new files as work.
if [ -n "$(git ls-files --others --exclude-standard)" ] ||
    ! git diff --quiet || ! git diff --cached --quiet; then
    echo "commit or stash your changes before syncing" >&2
    exit 5
fi

branch="${1:-sync/upstream-$(date -u +%Y-%m-%d)}"
upstream_ref="${UPSTREAM_REF:-upstream/main}"
if [ -z "${SKIP_FETCH:-}" ]; then
    git fetch --quiet upstream main
fi

python=python3
command -v python3 >/dev/null 2>&1 || python=python

is_ours() {
    local path=$1 pattern
    while IFS= read -r pattern; do
        pattern=${pattern%$'\r'}
        case "$pattern" in ''|'#'*) continue ;; esac
        # shellcheck disable=SC2254
        case "$path" in $pattern) return 0 ;; esac
    done <branding/keep-ours.txt
    return 1
}

base=$(git merge-base main "$upstream_ref")
worktree=$(mktemp -d)/expected
cleanup() { git worktree remove --force "$worktree" 2>/dev/null || true; }
trap cleanup EXIT

# What Muse would look like if every code change came from upstream: upstream at
# the merge base with the branding script applied. A conflicted file that still
# matches this is untouched by Muse, so upstream's side can be taken safely.
expected_tree() {
    git -c core.autocrlf=false worktree add -q --detach "$worktree" "$base"
    mkdir -p "$worktree/branding" "$worktree/scripts"
    cp -R branding/. "$worktree/branding/"
    cp -R scripts/. "$worktree/scripts/"
    (cd "$worktree" && scripts/rebrand.sh >/dev/null)
}

git checkout -q -B "$branch" main

conflicted=0
if ! git merge --no-ff --no-commit "$upstream_ref" >/dev/null 2>&1; then
    conflicted=1
fi

# Branding first: renamed imports make the two sides comparable.
scripts/rebrand.sh

if [ "$conflicted" = 1 ]; then
    auto_resolved=()
    if ! resolved=$("$python" scripts/resolve_conflicts.py); then
        echo "scripts/resolve_conflicts.py failed" >&2
        exit 1
    fi
    while IFS= read -r path; do
        [ -n "$path" ] && auto_resolved+=("$path")
    done <<< "$resolved"
    strings="shared/src/commonMain/composeResources/values/strings.xml"
    if git diff --name-only --diff-filter=U | grep -qxF "$strings"; then
        if "$python" scripts/resolve_strings.py "$strings"; then
            git add -- "$strings"
            auto_resolved+=("$strings")
        fi
    fi

    mapfile -t files < <(git diff --name-only --diff-filter=U)
    if [ ${#files[@]} -gt 0 ]; then
        expected_tree
        ours=$(mktemp -d)
        for file in "${files[@]}"; do
            mkdir -p "$ours/$(dirname "$file")"
            git show ":2:$file" >"$ours/$file" 2>/dev/null || rm -f "$ours/$file"
        done

        genuine=()
        for file in "${files[@]}"; do
            if is_ours "$file"; then
                if git cat-file -e ":2:$file" 2>/dev/null; then
                    git checkout --ours -- "$file"
                    git add -- "$file"
                else
                    git rm -q -f -- "$file" 2>/dev/null || true
                fi
                continue
            fi

            skip=0
            for done_path in ${auto_resolved[@]+"${auto_resolved[@]}"}; do
                [ "$done_path" = "$file" ] && skip=1 && break
            done
            [ "$skip" = 1 ] && continue

            # Muse's side is exactly upstream plus branding, so it holds no Muse
            # work worth keeping: take upstream and re-apply branding instead.
            if [ -f "$ours/$file" ] && [ -f "$worktree/$file" ] &&
                cmp -s "$ours/$file" "$worktree/$file"; then
                if git cat-file -e ":3:$file" 2>/dev/null; then
                    git checkout --theirs -- "$file"
                    git add -- "$file"
                else
                    git rm -q -f -- "$file" 2>/dev/null || true
                fi
                continue
            fi

            genuine+=("$file")
        done
        rm -rf "$ours"

        if [ ${#genuine[@]} -gt 0 ]; then
            echo "Upstream changes conflict with Muse code. Needs a human:"
            printf '  %s\n' "${genuine[@]}"
            git merge --abort 2>/dev/null || true
            git reset -q --hard main
            git clean -qfd
            git checkout -q main
            git branch -q -D "$branch" 2>/dev/null || true
            exit 3
        fi

        scripts/rebrand.sh
    fi
fi

cleanup
trap - EXIT

# Stage the rebranding too: it edits the working tree and `git commit` only takes the index.
git add -A

if ! scripts/rebrand.sh --check >/dev/null 2>&1; then
    echo "branding drifted after the merge" >&2
    exit 4
fi

if git diff --cached --quiet; then
    echo "already up to date with upstream"
    git checkout -q main
    git branch -q -D "$branch" 2>/dev/null || true
    exit 0
fi

git commit -q -m "chore(sync): merge upstream Metrolist $(date -u +%Y-%m-%d)"
echo "ready: $branch"
