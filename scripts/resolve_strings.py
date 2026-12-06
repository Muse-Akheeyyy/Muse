#!/usr/bin/env python3
"""Merges a conflicted Compose string catalog per key instead of per line.

Upstream and Muse both edit the English catalog: upstream adds and rewords
strings, Muse owns its brand values. A line-based merge conflicts on every
neighbouring change, so the catalog is merged as a map of key to line.

Muse's file keeps its order and comments, a key takes upstream's line when only
upstream changed it, and upstream's new keys are appended before the closing
tag. Keys Muse changed stay as Muse wrote them.

Usage: resolve_strings.py <path>
"""

import re
import subprocess
import sys

KEY = re.compile(r'<(?:string|plurals|string-array|bool|integer)\s+name="([^"]+)"')


def stage(number, path):
    result = subprocess.run(
        ["git", "show", f":{number}:{path}"],
        capture_output=True, text=True, encoding="utf-8", errors="replace")
    return result.stdout or ""


def index(text):
    entries = {}
    for line in text.splitlines():
        match = KEY.search(line)
        if match:
            entries[match.group(1)] = line
    return entries


def order(text):
    keys = []
    for line in text.splitlines():
        match = KEY.search(line)
        if match:
            keys.append(match.group(1))
    return keys


def main():
    path = sys.argv[1]
    base = index(stage(1, path))
    ours_text = stage(2, path)
    ours = index(ours_text)
    theirs_text = stage(3, path)
    theirs = index(theirs_text)
    if not ours_text or not theirs_text:
        return 1

    # Upstream owns every key it touched that Muse left alone.
    upstream_changed = {
        key for key, line in theirs.items()
        if base.get(key) != line and ours.get(key) == base.get(key)
    }

    out = []
    seen = set()
    for line in ours_text.splitlines():
        match = KEY.search(line)
        if not match:
            out.append(line)
            continue
        key = match.group(1)
        seen.add(key)
        if key in upstream_changed:
            out.append(theirs[key])
        elif key not in theirs and key in base and ours.get(key) == base.get(key):
            # Removed upstream and untouched by Muse.
            continue
        else:
            out.append(line)

    # Keys upstream added. Keys Muse removed stay removed.
    added = [key for key in order(theirs_text) if key not in seen and key not in base]
    if added:
        closing = max(i for i, line in enumerate(out) if "</resources>" in line)
        out[closing:closing] = [theirs[key] for key in added]

    with open(path, "w", encoding="utf-8", newline="\n") as handle:
        handle.write("\n".join(out) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
