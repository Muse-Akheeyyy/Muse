#!/usr/bin/env python3
"""Resolves merge conflicts that consist only of Kotlin import lines.

Muse renames every import from com.metrolist.* to io.github.museakheeyyy.muse.*,
so an upstream commit that adds an import to a file Muse already touched
conflicts on the import block even though the code is unchanged. Such a block is
resolved by keeping both sides, removing duplicates and sorting the whole import
list the way ktlint expects.

An import that only Muse's side carries is dropped when the merged code no longer
uses it, which happens when upstream deletes a symbol along with its uses. Kotlin
accessors used through delegates or operators never spell their name, so those
stay, and a wildcard import is always kept.

Files with any other kind of conflict are left untouched for the caller.
Prints the resolved paths, one per line; anything dropped goes to stderr.
"""

import os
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


# ktlint's import-ordering rule sorts the tree alphabetically, but keeps `java`,
# `javax`, `kotlin` and aliases at the end in that order. Plain `sorted()` puts
# `java.net` above `kotlinx` and `kotlin.math` above `org.jetbrains`, which fails
# the check on every merged import block, so use the same groups as ktlint.
IMPORT_GROUPS = {"java": 1, "javax": 2, "kotlin": 3}

# Kotlin calls these through a delegate or an operator, so the name never appears
# in the body even though the import is required. A wildcard import carries no
# name to look for, so it is always kept.
IMPLICIT_NAMES = {
    "*",
    "getValue",
    "setValue",
    "provideDelegate",
    "plus",
    "minus",
    "times",
    "div",
    "rem",
    "unaryPlus",
    "unaryMinus",
    "not",
    "inc",
    "dec",
    "contains",
    "get",
    "set",
    "invoke",
    "iterator",
    "hasNext",
    "next",
    "compareTo",
    "equals",
    "hashCode",
    "toString",
    "rangeTo",
    "rangeUntil",
    *(f"component{index}" for index in range(1, 10)),
}


def import_key(line):
    path = line[len("import ") :] if line.startswith("import ") else line
    alias = " as " in path
    return (4 if alias else IMPORT_GROUPS.get(path.split(".")[0], 0), path)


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


def imported_name(line):
    path = line[len("import "):].strip()
    if " as " in path:
        path = path.split(" as ")[-1]
    return path.rsplit(".", 1)[-1]


def resolve(path):
    with open(path, "r", encoding="utf-8", errors="surrogateescape") as handle:
        lines = handle.read().splitlines(keepends=True)

    merged = []
    ours_only = set()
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
        theirs_lines = {line.strip() for line in theirs if line.strip()}
        ours_only.update(
            line.strip() for line in ours if line.strip() and line.strip() not in theirs_lines
        )

    block = import_block(merged)
    if block is None:
        return False
    start, end = block

    body_text = "".join(line for line in merged if not line.strip().startswith("import "))
    imports = []
    for line in merged[start:end]:
        stripped = line.strip()
        if not stripped:
            continue
        if not stripped.startswith("import "):
            return False
        name = imported_name(stripped)
        if stripped in ours_only and name not in IMPLICIT_NAMES and name not in body_text:
            print(f"{path}: dropped unused import {name}", file=sys.stderr)
            continue
        imports.append(stripped)

    ordered = sorted(set(imports), key=import_key)
    resolved = merged[:start] + [f"{line}\n" for line in ordered] + merged[end:]
    with open(path, "w", encoding="utf-8", errors="surrogateescape", newline="\n") as handle:
        handle.write("".join(resolved))
    return True


def main():
    resolved = []
    for path in unmerged_files():
        # A rename/delete conflict can be recorded under a path the file no
        # longer lives at, so there is nothing to read there. Drop its index
        # entry instead of crashing the resolver or leaving it conflicted.
        if not os.path.exists(path):
            subprocess.run(["git", "rm", "-q", "-f", "--ignore-unmatch", "--", path], check=False)
            print(f"{path}: dropped missing path", file=sys.stderr)
            continue
        if resolve(path):
            resolved.append(path)
    if resolved:
        subprocess.run(["git", "add", "--"] + resolved, check=True)
        print("\n".join(resolved))


if __name__ == "__main__":
    sys.exit(main())
