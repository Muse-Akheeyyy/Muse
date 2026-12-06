#!/usr/bin/env python3
"""Merges a conflicted Compose string catalog.

String resources are a map of key to line, so the merge is done per key instead
of per line: upstream's file is the base, and every key Muse changed or added
wins. That keeps upstream's new strings and translations work while preserving
Muse branding and prose.

Usage: resolve_strings.py <path>
"""

import re
import subprocess
import sys

KEY = re.compile(r'<(?:string|plurals|string-array|bool|integer)\s+name="([^"]+)"')


def stage(number, path):
    result = subprocess.run(
        ["git", "show", f":{number}:{path}"], capture_output=True, text=True, encoding="utf-8", errors="replace")
    return result.stdout or ""


def index(text):
    entries = {}
    for line in text.splitlines():
        match = KEY.search(line)
        if match:
            entries[match.group(1)] = line
    return entries


def main():
    path = sys.argv[1]
    base = index(stage(1, path))
    ours = index(stage(2, path))
    theirs = stage(3, path)
    if not theirs:
        return 1

    out = []
    seen = set()
    for line in theirs.splitlines():
        match = KEY.search(line)
        if not match:
            out.append(line)
            continue
        key = match.group(1)
        seen.add(key)
        if key in ours and ours[key] != base.get(key):
            out.append(ours[key])
        else:
            out.append(line)

    extra = [line for key, line in ours.items() if key not in seen]
    if extra:
        closing = max(i for i, line in enumerate(out) if "</resources>" in line)
        out[closing:closing] = extra

    with open(path, "w", encoding="utf-8", newline="\n") as handle:
        handle.write("\n".join(out) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
