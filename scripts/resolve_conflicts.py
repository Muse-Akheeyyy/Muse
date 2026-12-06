#!/usr/bin/env python3
"""Resolves merge conflicts that consist only of Kotlin import lines.

Muse renames every import from com.metrolist.* to io.github.museakheeyyy.muse.*,
so an upstream commit that adds an import to a file Muse already touched
conflicts on the import block even though the code is unchanged. Such a block is
resolved by keeping both sides, removing duplicates and sorting the whole import
list the way ktlint expects.

Files with any other kind of conflict are left untouched for the caller.
Prints the resolved paths, one per line.
"""

import subprocess
import sys


def unmerged_files():
    out = subprocess.run(
        ["git", "diff", "--name-only", "--diff-filter=U"],
        capture_output=True, text=True, encoding="utf-8", errors="replace", check=True)
    return [line for line in out.stdout.splitlines() if line]


def split_conflicts(lines):
    """Yields (kind, payload) tuples: ('text', line) or ('conflict', (ours, theirs))."""
    i = 0
    while i < len(lines):
        if lines[i].startswith("<<<<<<<"):
            j = i + 1
            ours = []
            while j < len(lines) and not lines[j].startswith("======="):
                ours.append(lines[j])
                j += 1
            j += 1
            theirs = []
            while j < len(lines) and not lines[j].startswith(">>>>>>>"):
                theirs.append(lines[j])
                j += 1
            yield "conflict", (ours, theirs)
            i = j + 1
            continue
        yield "text", lines[i]
        i += 1


def import_block(lines):
    """Returns (start, end) of the top-level import block, or None."""
    start = None
    end = None
    for index, line in enumerate(lines):
        stripped = line.strip()
        if stripped.startswith("import "):
            if start is None:
                start = index
            end = index + 1
        elif start is not None and stripped:
            break
    if start is None:
        return None
    return start, end


def resolve(path):
    with open(path, "r", encoding="utf-8", errors="surrogateescape") as handle:
        lines = handle.read().splitlines(keepends=True)

    merged = []
    for kind, payload in split_conflicts(lines):
        if kind == "text":
            merged.append(payload)
            continue
        ours, theirs = payload
        body = [line.strip() for line in ours + theirs if line.strip()]
        if not body or any(not line.startswith("import ") for line in body):
            return False
        merged.extend(ours)
        merged.extend(theirs)

    block = import_block(merged)
    if block is None:
        return False
    start, end = block

    imports = []
    for line in merged[start:end]:
        stripped = line.strip()
        if not stripped:
            continue
        if not stripped.startswith("import "):
            return False
        imports.append(stripped)

    resolved = merged[:start] + [f"{line}\n" for line in sorted(set(imports))] + merged[end:]
    with open(path, "w", encoding="utf-8", errors="surrogateescape", newline="\n") as handle:
        handle.write("".join(resolved))
    return True


def main():
    resolved = [path for path in unmerged_files() if resolve(path)]
    if resolved:
        subprocess.run(["git", "add", "--"] + resolved, check=True)
        print("\n".join(resolved))


if __name__ == "__main__":
    sys.exit(main())
