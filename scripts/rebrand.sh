#!/usr/bin/env bash
# Re-applies Muse branding to the working tree.
#
# Run after merging upstream Metrolist. It is idempotent: on an already
# branded tree it changes nothing, which is what `--check` verifies in CI.
#
#   1. package rename  com.metrolist.*  ->  io.github.museakheeyyy.muse.*
#   2. source tree move of newly added upstream files
#   3. brand strings in the English catalog (branding/strings.txt)
#   4. branding assets from branding/overlay, minus branding/delete.txt
#   5. deletion of the platform surface Muse does not ship (branding/prune.txt)
#
# com.metrolist.innertubex is an external library and is never renamed.
set -euo pipefail
cd "$(git rev-parse --show-toplevel)"

check=0
[ "${1:-}" = "--check" ] && check=1

# 1. Package rename in code and build files.
rename_content() {
    sed -i -E \
        -e 's/com\.metrolist\.music\.listentogether/@@KEEP_LISTENTOGETHER@@/g' \
        -e 's/com\.metrolist\.shared\b/io.github.museakheeyyy.muse.shared/g' \
        -e 's/com\.metrolist\.android\b/io.github.museakheeyyy.muse.android/g' \
        -e 's/com\.metrolist\.desktop\b/io.github.museakheeyyy.muse.desktop/g' \
        -e 's/com\.metrolist\.music\b/io.github.museakheeyyy.muse/g' \
        -e 's/com\.metrolist\.listentogether\b/io.github.museakheeyyy.muse.listentogether/g' \
        -e 's/com\.metrolist\.MetrolistApp\b/io.github.museakheeyyy.muse/g' \
        -e 's#com/metrolist/shared\b#io/github/museakheeyyy/muse/shared#g' \
        -e 's#com/metrolist/android\b#io/github/museakheeyyy/muse/android#g' \
        -e 's#com/metrolist/desktop\b#io/github/museakheeyyy/muse/desktop#g' \
        -e 's/@@KEEP_LISTENTOGETHER@@/com.metrolist.music.listentogether/g' \
        "$1"
}

mapfile -t files < <(git grep -lI -E 'com[./]metrolist' -- \
    androidApp shared listenTogetherProto fastlane || true)
if [ ${#files[@]} -gt 0 ]; then
    for file in "${files[@]}"; do
        rename_content "$file"
    done
fi

# 2. Move upstream source trees and Room schemas into the Muse package path.
relocate() {
    local src=$1 dst=$2 file rel
    [ -e "$src" ] || return 0
    if [ ! -e "$dst" ] && [ -z "$(git ls-files -u -- "$src")" ]; then
        mkdir -p "$(dirname "$dst")"
        git mv "$src" "$dst"
        return 0
    fi
    find "$src" -type f 2>/dev/null | while read -r file; do
        # git refuses to move a conflicted path, so leave it for the merge.
        if [ -n "$(git ls-files -u -- "$file")" ]; then
            continue
        fi
        rel=${file#"$src"/}
        if [ -e "$dst/$rel" ]; then
            git rm -q -f -- "$file" 2>/dev/null || rm -f -- "$file"
        else
            mkdir -p "$dst/$(dirname "$rel")"
            git mv "$file" "$dst/$rel"
        fi
    done
    # A path Muse deleted but upstream changed exists only in the index, and Muse
    # does not ship it, so it stays deleted. A path Muse still has is left for the
    # merge to resolve.
    git ls-files -u -- "$src" | awk '{print $4}' | sort -u | while read -r file; do
        [ -n "$file" ] || continue
        if git cat-file -e ":2:$file" 2>/dev/null; then
            echo "conflict kept for review: $file" >&2
            continue
        fi
        git rm -q -f -- "$file" 2>/dev/null || rm -f -- "$file"
    done
    find "$src" -depth -type d -empty -delete 2>/dev/null || true
}

while IFS= read -r dir; do
    prefix=${dir%%/com/metrolist/*}
    rel=${dir#*/com/metrolist/}
    case "$rel" in
        shared|shared/*) relocate "$dir" "$prefix/io/github/museakheeyyy/muse/$rel" ;;
        android|android/*) relocate "$dir" "$prefix/io/github/museakheeyyy/muse/$rel" ;;
        desktop|desktop/*) relocate "$dir" "$prefix/io/github/museakheeyyy/muse/$rel" ;;
        listentogether|listentogether/*) relocate "$dir" "$prefix/io/github/museakheeyyy/muse/$rel" ;;
    esac
done < <(find androidApp shared listenTogetherProto -type d \
    -path '*/com/metrolist/*' -prune 2>/dev/null | sort)

while IFS= read -r dir; do
    parent=$(dirname "$dir")
    base=$(basename "$dir")
    new=$(printf '%s' "$base" | sed -E 's/^com\.metrolist\.(shared|android|desktop)\./io.github.museakheeyyy.muse.\1./')
    [ "$new" = "$base" ] && continue
    relocate "$dir" "$parent/$new"
done < <(find . -type d -name 'com.metrolist.*' -not -path './.git/*' -prune 2>/dev/null | sort)

# 3. Brand strings in the English catalog.
strings_file=shared/src/commonMain/composeResources/values/strings.xml
if [ -f "$strings_file" ] && [ -f branding/strings.txt ]; then
    while IFS='=' read -r key value; do
        # A Windows checkout hands the value back with its CR; strip it so the
        # brand string never gains a stray carriage return.
        value=${value%$'\r'}
        case "$key" in ''|'#'*) continue ;; esac
        [ -n "$value" ] || continue
        KEY=$key VALUE=$value perl -0pi -e \
            'my $k = $ENV{KEY}; my $v = $ENV{VALUE}; s{(<string name="\Q$k\E"[^>]*>).*?(</string>)}{$1$v$2}s' \
            "$strings_file"
    done <branding/strings.txt
fi

# 4. Branding assets.
if [ -d branding/overlay ]; then
    while IFS= read -r -d '' rel; do
        rel=${rel#branding/overlay/}
        mkdir -p "$(dirname "$rel")"
        cp "branding/overlay/$rel" "$rel"
    done < <(find branding/overlay -type f -print0)
fi
if [ -f branding/delete.txt ]; then
    while IFS= read -r path; do
        path=${path%$'\r'}
        [ -n "$path" ] || continue
        rm -f "$path"
    done <branding/delete.txt
fi

# 5. Paths Muse does not ship at all, such as the desktop and iOS apps upstream
#    still carries. Deleting them here keeps a merge from resurrecting them.
if [ -f branding/prune.txt ]; then
    while IFS= read -r path; do
        path=${path%$'\r'}
        case "$path" in ''|'#'*) continue ;; esac
        # Stage tracked paths so a merge conflict inside one is resolved by removal.
        git rm -r -q -f --ignore-unmatch -- "$path" >/dev/null 2>&1 || true
        rm -rf -- "$path"
    done <branding/prune.txt
fi

if [ "$check" = 1 ]; then
    if ! git diff --quiet; then
        echo "rebrand.sh would change the tree:" >&2
        git diff --name-only >&2
        exit 1
    fi
    echo "branding is in sync"
fi
