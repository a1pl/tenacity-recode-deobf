"""
Deobfuscator for dev/tenacity (Tenacity Minecraft client).

The obfuscated jar renames every class to C<N> and flattens most methods
through a VM-style dispatcher, but a few things always survive intact:

  * Module subclasses call `super(name, C16.CATEGORY, description)` in their
    constructor. Even when the constructor body is VM-obfuscated, the
    decompiler leaves the three arguments as local-variable assignments
    right before the `<init>` call:

        String var2 = "KillAura";
        C16 var3 = C16.COMBAT;
        String var4 = "...";
        var1.<init>(var2, var3, var4);

    That `name` + `category` pair uniquely identifies the module.

  * Every obfuscated class lives in the single flat `dev.tenacity` package,
    so classes reference each other by bare identifier with no imports.
    Once a class is moved to a subpackage, every other file that mentions
    its old token needs an `import` added and the token renamed in place.

This script finds Module subclasses via that constructor pattern, matches
them against a reference source tree (an unobfuscated version of the same
project, e.g. checked out alongside this one) by name, and if a match is
found, moves the class to the reference tree's package/filename and
rewrites every reference to it across the whole `dev/tenacity` tree.

Classes with no match in the reference tree (new/renamed modules) are left
in place and just reported, since there's nothing to imitate the layout of.

Usage:
    python deobfuscator.py --scan          # report what would change
    python deobfuscator.py --apply         # move + rewrite for real

Extending it: the constructor-argument-extraction trick generalizes to any
base class whose constructor takes a name string as its first argument
(Setting subclasses, Command subclasses, etc.) - add another `--kind` block
following the same extract -> match -> rename shape as MODULE_KIND below.
"""

import argparse
import json
import os
import re
import sys

ROOT = os.path.dirname(os.path.abspath(__file__))
OBF_DIR = os.path.join(ROOT, "dev", "tenacity")
REFERENCE_DIR = os.path.join(ROOT, "unobf", "src", "java", "dev", "tenacity")

TOKEN_RE = re.compile(r"\bC\d+\b")

# Matches the VM-obfuscated local-variable pattern:
#   String varN = "Name";
#   C16 varM = C16.CATEGORY;
CTOR_ARGS_LOCALVAR_RE = re.compile(
    r'String\s+var\d+\s*=\s*"([^"]+)"\s*;\s*\n\s*C16\s+var\d+\s*=\s*C16\.(\w+)\s*;'
)
# Matches a plain, non-obfuscated constructor call:
#   super("Name", C16.CATEGORY, ...)
CTOR_ARGS_DIRECT_RE = re.compile(r'super\(\s*"([^"]+)"\s*,\s*C16\.(\w+)')

CLASS_DECL_RE = re.compile(
    r"\bpublic\s+(?:final\s+|abstract\s+)?class\s+(\w+)\s+extends\s+(\w+)\b"
)

CATEGORY_FALLBACK_FOLDER = {
    "COMBAT": "module/impl/combat",
    "MOVEMENT": "module/impl/movement",
    "PLAYER": "module/impl/player",
    "MISC": "module/impl/misc",
    "EXPLOIT": "module/impl/exploit",
    "RENDER": "module/impl/render",
    "SCRIPTS": "module/impl/scripts",
}


def read(path):
    with open(path, "r", encoding="utf-8", errors="replace") as f:
        return f.read()


def write(path, content):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        f.write(content)


def find_java_files(base):
    for root, _, files in os.walk(base):
        for fn in files:
            if fn.endswith(".java"):
                yield os.path.join(root, fn)


def norm(name):
    return re.sub(r"[^a-z0-9]", "", name.lower())


def build_reference_index():
    """simple-class-name (normalized) -> path relative to dev/tenacity, for every
    reference-tree .java file under module/impl/**"""
    index = {}
    base = os.path.join(REFERENCE_DIR, "module", "impl")
    if not os.path.isdir(base):
        return index
    for path in find_java_files(base):
        simple = os.path.splitext(os.path.basename(path))[0]
        rel = os.path.relpath(path, REFERENCE_DIR).replace("\\", "/")
        index.setdefault(norm(simple), []).append(("module/impl_relative_root", rel))
    return index


def extract_module_ctor_args(content):
    m = CTOR_ARGS_DIRECT_RE.search(content) or CTOR_ARGS_LOCALVAR_RE.search(content)
    if not m:
        return None, None
    return m.group(1), m.group(2)


def scan_modules():
    """Find every class in dev/tenacity that extends a class literally named
    'Module' or the still-obfuscated Module token, and has a recoverable
    (name, category) from its constructor."""
    ref_index = build_reference_index()

    found = []  # dicts: path, class_name, extends, module_name, category, target_rel (or None)
    for path in find_java_files(OBF_DIR):
        content = read(path)
        m = CLASS_DECL_RE.search(content)
        if not m:
            continue
        class_name, extends = m.group(1), m.group(2)
        # A class "extends Module" is either already renamed to Module, or is
        # still the obfuscated token - callers pass which token to look for.
        found.append((path, class_name, extends, content))

    return found, ref_index


def resolve_module_targets(module_token):
    """Scan for classes extending `module_token` (e.g. 'Module' or 'C73'),
    pull their constructor name/category, and match against the reference
    tree. Returns list of dicts describing each match/non-match."""
    ref_index = build_reference_index()
    results = []
    for path in find_java_files(OBF_DIR):
        content = read(path)
        m = CLASS_DECL_RE.search(content)
        if not m or m.group(2) != module_token:
            continue
        class_name = m.group(1)
        if not re.fullmatch(r"C\d+", class_name):
            continue  # already deobfuscated, leave it alone
        name, category = extract_module_ctor_args(content)
        entry = {
            "path": path,
            "class_name": class_name,
            "module_name": name,
            "category": category,
            "target_rel": None,
        }
        if name:
            candidates = ref_index.get(norm(name))
            if candidates:
                entry["target_rel"] = candidates[0][1]
            elif category in CATEGORY_FALLBACK_FOLDER:
                new_simple = re.sub(r"[^A-Za-z0-9]", "", name)
                entry["target_rel"] = f"{CATEGORY_FALLBACK_FOLDER[category]}/{new_simple}.java"
                entry["is_new_module"] = True
        results.append(entry)
    return results


def apply_rename(rename_map, dry_run=True):
    """rename_map: old_class_token -> {new_name, new_pkg, new_rel (relative to dev/tenacity)}"""
    all_files = list(find_java_files(OBF_DIR))
    contents = {p: read(p) for p in all_files}

    # Recognize the file's own type as class/enum/interface - not just class - so enums (e.g. the
    # C16 category enum) get properly moved instead of silently content-substituted in place,
    # leaving a stale duplicate at the old path.
    SELF_TYPE_RE = re.compile(r"\b(?:class|enum|interface)\s+(\w+)\b")
    token_to_path = {}
    for p in all_files:
        m = SELF_TYPE_RE.search(contents[p])
        if m:
            cname = m.group(1)
            if cname in rename_map:
                token_to_path[cname] = p
    path_to_token = {p: t for t, p in token_to_path.items()}

    def referenced_tokens(content):
        return set(TOKEN_RE.findall(content)) & rename_map.keys()

    # Drop any pre-existing "import dev.tenacity.TOKEN;" for a token being moved - it's a stale
    # flat-package import that TOKEN_RE.sub would otherwise silently rewrite in place (leaving a
    # wrong path like "dev.tenacity.NewName" instead of the real new package). The needed-imports
    # step below adds the correct one fresh.
    stale_import_res = {
        tok: re.compile(rf"^import\s+dev\.tenacity\.{tok}\s*;\n", re.M) for tok in rename_map
    }

    new_contents = {}
    for p in all_files:
        content = contents[p]
        self_token = path_to_token.get(p)
        referenced = referenced_tokens(content)

        for tok in referenced:
            content = stale_import_res[tok].sub("", content)

        def sub(m):
            tok = m.group(0)
            return rename_map[tok]["new_name"] if tok in rename_map else tok

        new_content = TOKEN_RE.sub(sub, content)

        if self_token:
            own_pkg = rename_map[self_token]["new_pkg"]
            new_content = re.sub(
                r"^package\s+[\w.]+\s*;", f"package {own_pkg};", new_content, count=1, flags=re.M
            )
        else:
            pm = re.search(r"^package\s+([\w.]+)\s*;", content, re.M)
            own_pkg = pm.group(1) if pm else "dev.tenacity"

        needed = set()
        for ref in referenced:
            if ref == self_token:
                continue
            info = rename_map[ref]
            if info["new_pkg"] != own_pkg:
                needed.add(f'{info["new_pkg"]}.{info["new_name"]}')

        if needed:
            existing = set(re.findall(r"^import\s+([\w.]+)\s*;", new_content, re.M))
            needed -= existing
            if needed:
                pm = re.search(r"^package\s+[\w.]+\s*;\s*\n", new_content, re.M)
                insert_at = pm.end() if pm else 0
                block = "".join(f"import {imp};\n" for imp in sorted(needed))
                new_content = new_content[:insert_at] + block + new_content[insert_at:]

        new_contents[p] = new_content

    moved, updated = 0, 0
    for p in all_files:
        self_token = path_to_token.get(p)
        content = new_contents[p]
        if self_token:
            dest = os.path.join(OBF_DIR, rename_map[self_token]["new_rel"].replace("/", os.sep))
            if not dry_run:
                write(dest, content)
                os.remove(p)
            moved += 1
        elif content != contents[p]:
            if not dry_run:
                write(p, content)
            updated += 1

    return moved, updated


def build_rename_map(module_results):
    rename_map = {}
    for r in module_results:
        if not r["target_rel"]:
            continue
        old_token = r["class_name"]
        new_rel = r["target_rel"]
        new_name = os.path.splitext(os.path.basename(new_rel))[0]
        pkg_path = os.path.dirname(new_rel).replace("\\", "/")
        new_pkg = "dev.tenacity" + ("." + pkg_path.replace("/", ".") if pkg_path else "")
        rename_map[old_token] = {"new_name": new_name, "new_pkg": new_pkg, "new_rel": new_rel}
    return rename_map


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--module-token", default="Module",
                     help="class name/token that Module subclasses currently extend (default: 'Module', use e.g. 'C73' if not yet renamed)")
    ap.add_argument("--apply", action="store_true", help="actually move/rewrite files (default is dry-run report)")
    args = ap.parse_args()

    if not os.path.isdir(REFERENCE_DIR):
        print(f"Reference tree not found at {REFERENCE_DIR}; nothing to match against.", file=sys.stderr)
        sys.exit(1)

    results = resolve_module_targets(args.module_token)
    matched = [r for r in results if r["target_rel"] and not r.get("is_new_module")]
    new_modules = [r for r in results if r.get("is_new_module")]
    unresolved = [r for r in results if not r["target_rel"]]

    print(f"Found {len(results)} classes extending '{args.module_token}'")
    print(f"  matched to reference tree: {len(matched)}")
    print(f"  new modules (no reference match, placed by category): {len(new_modules)}")
    print(f"  unresolved (no name/category recoverable): {len(unresolved)}")
    print()
    for r in matched:
        print(f"  {os.path.basename(r['path'])} ({r['class_name']}) -> {r['target_rel']}")
    if new_modules:
        print("\nNew modules:")
        for r in new_modules:
            print(f"  {os.path.basename(r['path'])} ({r['class_name']}) \"{r['module_name']}\" -> {r['target_rel']}")
    if unresolved:
        print("\nUnresolved:")
        for r in unresolved:
            print(f"  {os.path.basename(r['path'])} ({r['class_name']})")

    rename_map = build_rename_map(matched + new_modules)
    if not rename_map:
        print("\nNothing to rename.")
        return

    moved, updated = apply_rename(rename_map, dry_run=not args.apply)
    verb = "Would move" if not args.apply else "Moved"
    print(f"\n{verb} {moved} files, {'would update' if not args.apply else 'updated'} {updated} referencing files.")
    if not args.apply:
        print("Re-run with --apply to write changes.")


if __name__ == "__main__":
    main()
