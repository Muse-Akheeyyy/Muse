#!/usr/bin/env bash
# Regenerates branding/overlay and branding/delete.txt from the current tree.
#
# Run this after changing Muse branding by hand (icons, logo, README, badges),
# or after a sync that changed a branding asset. It records the difference
# between the upstream ref and HEAD inside the branding-owned paths only, so
# scripts/rebrand.sh can put the same result back after any upstream merge.
set -euo pipefail
cd "$(git rev-parse --show-toplevel)"

upstream_ref="${1:-upstream/main}"
git rev-parse --verify --quiet "$upstream_ref^{commit}" >/dev/null ||
    { echo "unknown upstream ref: $upstream_ref" >&2; exit 1; }

paths=(
    assets/app-icons
    assets/badges
    assets/ic_launcher-playstore.png
    assets/muse-social-preview.png
    assets/hero.svg
    assets/download-button.svg
    androidApp/src/main/res/drawable-nodpi
    shared/src/commonMain/composeResources/drawable/logo.png
    shared/src/commonMain/composeResources/drawable/creator_avatar.webp
    desktopApp/src/desktopMain/resources
    iosApp/iosApp/Assets.xcassets
    README.md
)
for dir in androidApp/src/main/res/mipmap*; do
    [ -d "$dir" ] && paths+=("$dir")
done

rm -rf branding/overlay
mkdir -p branding/overlay
: >branding/delete.txt

while IFS= read -r -d '' status && IFS= read -r -d '' path; do
    case "$status" in
        D) printf '%s\n' "$path" >>branding/delete.txt ;;
        [AMT])
            mkdir -p "branding/overlay/$(dirname "$path")"
            git cat-file blob "HEAD:$path" >"branding/overlay/$path"
            ;;
    esac
done < <(git diff --no-renames --name-status -z "$upstream_ref" HEAD -- "${paths[@]}")

sort -u -o branding/delete.txt branding/delete.txt

echo "branding/overlay: $(find branding/overlay -type f | wc -l | tr -d ' ') files"
echo "branding/delete.txt: $(wc -l <branding/delete.txt | tr -d ' ') paths"
