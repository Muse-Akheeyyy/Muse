# Muse branding

This directory keeps the fork's identity separate from upstream code so a merge
from Metrolist stays mechanical.

- `strings.txt` — English catalog keys whose values Muse owns. `scripts/rebrand.sh`
  writes these values after every merge. Add a line here before changing a brand
  string by hand, otherwise the next sync re-applies the old value.
- `keep-ours.txt` — paths where the Muse version wins on a merge conflict. A path
  listed here is owned by Muse: upstream changes to it arrive only when someone
  merges them by hand.
- `overlay/` — files copied over the tree after a merge: app icons, launcher
  icons, logos, badges, README.
- `delete.txt` — upstream paths Muse removes, such as icon sets the fork does not
  ship.
- `prune.txt` — whole trees Muse does not ship at all: the desktop and iOS apps,
  their release workflows, packaging recipes and desktop-only scripts. `scripts/rebrand.sh`
  deletes them after every merge so a sync cannot bring them back.

## Changing branding

1. Edit the real file (an icon under `androidApp/src/main/res`, `README.md`, a
   value in the string catalog).
2. Run `scripts/save-branding.sh`. It records the difference from `upstream/main`
   for the branding-owned paths, or updates `delete.txt` when a file was removed.
3. Commit `branding/` with the change.

String values are recorded in `branding/strings.txt` instead, because that file
mixes branding with hundreds of upstream strings.

## Keeping the fork in sync

```
scripts/sync-upstream.sh
```

merges `upstream/main`, renames upstream packages, restores the brand strings and
copies the overlay. It exits 0 when the branch is ready, 3 when a file changed on
both sides in a way that needs judgement, and 4 when branding drifted. Import-only
conflicts and string catalogs are resolved automatically.
