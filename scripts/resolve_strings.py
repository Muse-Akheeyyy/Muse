#!/usr/bin/env python3
"""Merges a conflicted Compose string catalog per key instead of per line.

Upstream and Muse both edit the English catalog: upstream adds and rewords
strings, Muse owns its brand values. A line-based merge conflicts on every
neighbouring change, so the catalog is merged as a map of key to element.

Muse's file keeps its order and comments, a key takes upstream's element when
only upstream changed it, and upstream's new keys are appended before the
closing tag. Keys Muse changed stay as Muse wrote them. Multi-line elements
such as plurals and string arrays are moved whole.

Usage: resolve_strings.py <path>
"""

import re
import subprocess
import sys

KEY = re.compile(r'<(?:string|plurals|string-array|bool|integer)\s+name="([^"]+)"')
TAG = re.compile(r"<(?:string|plurals|string-array|bool|integer)\b")


def stage(number, path):
    result = subprocess.run(
        ["git", "show", f":{number}:{path}"],
        capture_output=True, text=True, encoding="utf-8", errors="replace")
    return result.stdout or ""


def ends(line, name):
    stripped = line.rstrip()
    return stripped.endswith(f"</{name}>") or stripped.endswith("/>")


def blocks(text):
    """Map each key to the lines of its whole element."""
    lines = text.splitlines()
    entries = {}
    i = 0
    while i < len(lines):
        match = KEY.search(lines[i])
        if not match:
            i += 1
            continue
        name = TAG.search(lines[i]).group(0)[1:]
        block = [lines[i]]
        while not ends(block[-1], name):
            i += 1
            block.append(lines[i])
        entries[match.group(1)] = block
        i += 1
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
    base = blocks(stage(1, path))
    ours_text = stage(2, path)
    ours = blocks(ours_text)
    theirs_text = stage(3, path)
    theirs = blocks(theirs_text)
    if not ours_text or not theirs_text:
        return 1

    # Upstream owns every key it touched that Muse left alone.
    upstream_changed = {
        key for key, block in theirs.items()
        if base.get(key) != block and ours.get(key) == base.get(key)
    }

    out = []
    seen = set()
    lines = ours_text.splitlines()
    i = 0
    while i < len(lines):
        match = KEY.search(lines[i])
        if not match:
            out.append(lines[i])
            i += 1
            continue
        key = match.group(1)
        block = ours[key]
        seen.add(key)
        if key in upstream_changed:
            out.extend(theirs[key])
        elif key not in theirs and key in base and ours.get(key) == base.get(key):
            # Removed upstream and untouched by Muse.
            pass
        else:
            out.extend(block)
        i += len(block)

    # Keys upstream added. Keys Muse removed stay removed.
    added = [key for key in order(theirs_text) if key not in seen and key not in base]
    if added:
        closing = max(i for i, line in enumerate(out) if "</resources>" in line)
        for key in added:
            out[closing:closing] = theirs[key]
            closing += len(theirs[key])

    with open(path, "w", encoding="utf-8", newline="\n") as handle:
        handle.write("\n".join(out) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
