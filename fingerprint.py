"""
Fingerprints remaining obfuscated dev/tenacity classes for fast manual identification.

Unlike deobfuscator.py, this does NOT rename or match anything - it just extracts and prints
the signal a human needs to identify each file in one glance:
  - declaration (class/enum/interface, superclass, interfaces)
  - constructor signatures
  - public method signatures
  - string literals (the strongest signal - often has module/setting/UI names verbatim)
  - enum constants
  - field types (deduped)
  - how many places reference this class, and what those call sites look like (often reveals
    a field name or variable name that hints at purpose even without unobf matching)

Usage:
    python fingerprint.py                  # report all remaining flat CNNN.java, most-referenced first
    python fingerprint.py C301 C315        # report just specific files
    python fingerprint.py --min-refs 10    # only files referenced at least N times elsewhere
"""

import argparse
import io
import os
import re
import sys
from collections import defaultdict

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")

ROOT = os.path.dirname(os.path.abspath(__file__))
OBF_DIR = os.path.join(ROOT, "dev", "tenacity")

TOKEN_RE = re.compile(r"\bC\d+\b")
STRING_RE = re.compile(r'"((?:[^"\\]|\\.)*)"')
DECL_RE = re.compile(r"\b(public\s+)?(final\s+|abstract\s+)?(class|enum|interface)\s+(\w+)"
                      r"(?:\s+extends\s+([\w.<>,\s]+?))?(?:\s+implements\s+([\w.<>,\s]+?))?\s*\{")
CTOR_OR_METHOD_RE = re.compile(
    r"^\s*(?:@\w+\s*)*(?:public|protected|private|static|final|synchronized|\s)*"
    r"([\w<>\[\],.]+\s+)?(\w+)\s*\(([^;{)]{0,200})\)\s*(?:throws\s+[\w.,\s]{0,100})?\{",
    re.M,
)
FIELD_RE = re.compile(r"^\s*(?:private|public|protected|static|final|transient|volatile)\s+"
                       r"([\w<>\[\],.]+)\s+\w+\s*(?:=|;)", re.M)


def is_meaningful_string(s):
    if len(s) < 3:
        return False
    if re.fullmatch(r"[%\d.\-,fdsx\s]+", s):
        return False
    if re.fullmatch(r"[/\\.]+", s):
        return False
    # obfuscation artifacts: unicode art, hash-like tokens
    if re.fullmatch(r"[A-Za-z0-9+/=]{20,}", s):
        return False
    # ascii/braille art dumps (loading screen decorations etc): mostly non-ascii block chars
    non_ascii = sum(1 for c in s if ord(c) > 0x2000)
    if non_ascii > len(s) * 0.3:
        return False
    return True


def find_flat_files():
    out = []
    for fn in os.listdir(OBF_DIR):
        if re.fullmatch(r"C\d+\.java", fn):
            out.append(fn)
    return out


def load(path):
    with open(path, "r", encoding="utf-8", errors="replace") as f:
        return f.read()


def build_usage_index(all_java_files):
    """token -> list of (file_path, context_line) for every non-import reference."""
    index = defaultdict(list)
    for p in all_java_files:
        content = load(p)
        for i, line in enumerate(content.split("\n")):
            if line.strip().startswith("import "):
                continue
            for m in TOKEN_RE.finditer(line):
                index[m.group(0)].append((p, line.strip()))
    return index


def fingerprint(fn, usage_index):
    path = os.path.join(OBF_DIR, fn)
    content = load(path)
    token = fn[:-5]

    lines = []
    lines.append(f"{'=' * 70}")
    lines.append(f"{fn}  ({len(content.splitlines())} lines, {len(content)} bytes)")

    decls = DECL_RE.findall(content)
    for is_public, mod, kind, name, extends, implements in decls[:3]:
        parts = [kind, name]
        if extends:
            parts.append(f"extends {extends.strip()}")
        if implements:
            parts.append(f"implements {implements.strip()}")
        lines.append("  " + " ".join(parts))

    strings = sorted(set(s for s in STRING_RE.findall(content) if is_meaningful_string(s)), key=len, reverse=True)
    if strings:
        lines.append("  STRINGS:")
        for s in strings[:15]:
            lines.append(f"    {s!r}")

    ctors_methods = []
    for ret, name, params in CTOR_OR_METHOD_RE.findall(content):
        ret = (ret or "").strip()
        params = re.sub(r"\s+", " ", params.strip())
        if len(params) > 80:
            params = params[:80] + "..."
        ctors_methods.append(f"{ret} {name}({params})".strip())
    ctors_methods = sorted(set(ctors_methods))
    if ctors_methods:
        lines.append("  SIGNATURES:")
        for sig in ctors_methods[:20]:
            lines.append(f"    {sig}")

    field_types = sorted(set(FIELD_RE.findall(content)))
    if field_types:
        lines.append("  FIELD TYPES: " + ", ".join(field_types[:20]))

    enum_body = re.search(r"enum\s+\w+[^{]{0,100}\{\s*([^;}]{0,1000})", content)
    if enum_body:
        consts = re.findall(r"\b([A-Z][A-Z0-9_]{1,})\b", enum_body.group(1))
        if consts:
            lines.append("  ENUM CONSTANTS: " + ", ".join(sorted(set(consts))))

    refs = usage_index.get(token, [])
    outside_refs = [(p, l) for p, l in refs if os.path.basename(p) != fn]
    lines.append(f"  REFERENCED {len(outside_refs)} times elsewhere" + (":" if outside_refs else ""))
    seen_files = set()
    shown = 0
    for p, line in outside_refs:
        rel = os.path.relpath(p, OBF_DIR)
        if rel in seen_files:
            continue
        seen_files.add(rel)
        # trim overly long lines
        display_line = line if len(line) <= 100 else line[:100] + "..."
        lines.append(f"    [{rel}] {display_line}")
        shown += 1
        if shown >= 8:
            remaining = len(outside_refs) - shown
            if remaining > 0:
                lines.append(f"    ... and {len(set(os.path.relpath(p, OBF_DIR) for p,_ in outside_refs)) - shown} more files")
            break

    return "\n".join(lines)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("tokens", nargs="*", help="specific tokens (e.g. C301) to report; default is all remaining")
    ap.add_argument("--min-refs", type=int, default=0, help="only show files referenced at least N times elsewhere")
    ap.add_argument("--sort", choices=["refs", "name", "size"], default="refs")
    args = ap.parse_args()

    all_java_files = []
    for root, _, files in os.walk(OBF_DIR):
        for fn in files:
            if fn.endswith(".java"):
                all_java_files.append(os.path.join(root, fn))

    print(f"Scanning {len(all_java_files)} files for usage index...", file=sys.stderr)
    usage_index = build_usage_index(all_java_files)

    if args.tokens:
        targets = [t if t.endswith(".java") else t + ".java" for t in args.tokens]
    else:
        targets = find_flat_files()

    def ref_count(fn):
        token = fn[:-5]
        return len(set(os.path.relpath(p, OBF_DIR) for p, _ in usage_index.get(token, [])
                        if os.path.basename(p) != fn))

    if args.min_refs:
        targets = [t for t in targets if ref_count(t) >= args.min_refs]

    if args.sort == "refs":
        targets.sort(key=lambda t: -ref_count(t))
    elif args.sort == "size":
        targets.sort(key=lambda t: -os.path.getsize(os.path.join(OBF_DIR, t)))
    else:
        targets.sort()

    print(f"Reporting {len(targets)} files\n", file=sys.stderr)

    for fn in targets:
        print(fingerprint(fn, usage_index))
        print()


if __name__ == "__main__":
    main()
