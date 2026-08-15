#!/usr/bin/env python3
"""
Skidfuscator static triage.

Scans a jar (via javap disassembly) for the artifacts Skidfuscator leaves behind,
and shortlists the injected string-decryptor methods so they can be hooked or
solved without executing the sample.

Usage:
    python skid_triage.py <sample.jar> [--javap javap] [--json out.json]
"""

from __future__ import annotations

import argparse
import json
import re
import subprocess
import sys
import zipfile
from collections import defaultdict
from dataclasses import dataclass, field, asdict
from pathlib import Path

# Descriptors of the decryptor stubs Skidfuscator injects, per generator variant.
# BytesV3            -> ([B[BI)Ljava/lang/String;   keys passed inline
# BytesClinitV3      -> ([BI)Ljava/lang/String;     keys in a static field
# ByteBufferClinitV3 -> ([BI)Ljava/lang/String;     8-byte index into a pooled string
DECRYPTOR_DESCS = {
    "([B[BI)Ljava/lang/String;": "BytesV3EncryptionGenerator",
    "([BI)Ljava/lang/String;": "BytesClinitV3 / ByteBufferClinitV3",
}

# `javap -c` prints signatures in source form and only emits `descriptor:` lines
# under -v, which is far too much output for a large jar. So match the source
# form and map it back to a descriptor ourselves.
SIG_TO_DESC = {
    "byte[],byte[],int": "([B[BI)Ljava/lang/String;",
    "byte[],int": "([BI)Ljava/lang/String;",
}

# Wrapper calls injected by the hash-based comparison transforms
# (transform/impl/hash/*.java). These are NOT decoy/junk - they hide a real
# secret the sample compares against - but they are also not more control
# flow to untangle, so they get their own bucket and a concrete next step
# instead of being mixed into the decryptor list.
#
# InstanceOfHashTransformer:      `x instanceof T` -> sdk/SDK.checkType(x, xx3(T's
#                                  internal name), <block-predicate-encrypted seed>)
# StringEquals(IgnoreCase)HashTransformer: for `x.equals(LITERAL)` / `.equalsIgnoreCase`
#                                  where exactly one side is a compile-time constant,
#                                  the literal is replaced by its xx3 hash (as a decimal
#                                  string) and the other side is wrapped in
#                                  sdk/SDK.hash(..) before the ORIGINAL .equals() call -
#                                  which is otherwise untouched. The visible decimal
#                                  literal is xx3-hash(secretString) - the secret itself
#                                  (a password, magic command, env fingerprint, etc.)
#                                  is not recoverable from the sample alone.
WRAPPER_DESCS = {
    "(Ljava/lang/Object;Ljava/lang/String;I)Z": "InstanceOfHashTransformer (instanceof check)",
    "(Ljava/lang/String;)Ljava/lang/String;": "StringEquals(IgnoreCase)HashTransformer (.equals()/.equalsIgnoreCase() against a hidden secret)",
}

# AhegaoTransformer (transform/impl/misc/AhegaoTransformer.java) injects one
# unused `private static String[]` field per class, populated only in <clinit>
# with ASCII art and never read anywhere - pure noise, safe to skip entirely.
AHEGAO_FIELD_RE = re.compile(r"nothing_to_see_here")

METHOD_RE = re.compile(
    r"^\s{2}(?P<flags>(?:public|private|protected|static|final|synchronized|native|abstract|strictfp|\s)*)"
    r"(?P<ret>[\w.$\[\]]+)\s+(?P<name>[\w$<>]+)\((?P<args>[^)]*)\);"
)
DESC_RE = re.compile(r"^\s*descriptor:\s*(?P<desc>\S+)")
CLASS_RE = re.compile(r"^(?:public\s+|final\s+|abstract\s+)*(?:class|interface|enum)\s+(?P<name>[\w.$]+)")
INVOKE_RE = re.compile(
    r"invoke(?:static|interface)\s+#\d+\s*//\s*(?:InterfaceMethod|Method)\s+"
    r"(?:(?P<owner>[\w/$.]+)\.)?(?P<name>[\w$]+):(?P<desc>\([^)]*\)\S+)"
)


@dataclass
class Decryptor:
    clazz: str
    name: str
    descriptor: str
    variant: str
    callsites: int = 0
    # Distinct integer constants seen pushed at call sites (candidate block predicates).
    observed_keys: list[int] = field(default_factory=list)


@dataclass
class ClassReport:
    name: str
    decryptors: list[Decryptor] = field(default_factory=list)
    # Static byte[] producer methods: ()[B with no args, used for key/data blobs.
    array_factories: list[str] = field(default_factory=list)
    has_clinit: bool = False
    string_pool_field: str | None = None
    flattening_score: int = 0
    # desc -> call count, for the hash-wrapped instanceof/.equals() sites.
    wrapper_calls: dict[str, int] = field(default_factory=lambda: defaultdict(int))
    ahegao_noise: bool = False


def run_javap(jar: Path, classes: list[str], javap: str) -> str:
    """Disassemble a batch of classes. Returns raw javap text."""
    out_chunks: list[str] = []
    # Batch to keep command lines under Windows' 32k limit.
    batch: list[str] = []
    size = 0
    for c in classes:
        if size + len(c) > 24000:
            out_chunks.append(_javap_call(jar, batch, javap))
            batch, size = [], 0
        batch.append(c)
        size += len(c) + 1
    if batch:
        out_chunks.append(_javap_call(jar, batch, javap))
    return "\n".join(out_chunks)


def _javap_call(jar: Path, classes: list[str], javap: str) -> str:
    if not classes:
        return ""
    cmd = [javap, "-p", "-c", "-cp", str(jar), *classes]
    proc = subprocess.run(cmd, capture_output=True, text=True, errors="replace")
    if proc.returncode != 0 and not proc.stdout:
        print(f"[!] javap failed: {proc.stderr.strip()[:400]}", file=sys.stderr)
    return proc.stdout


def list_classes(jar: Path) -> list[str]:
    with zipfile.ZipFile(jar) as zf:
        names = [n for n in zf.namelist() if n.endswith(".class")]
    return [n[: -len(".class")].replace("/", ".") for n in names]


def parse(disasm: str) -> dict[str, ClassReport]:
    reports: dict[str, ClassReport] = {}
    current: ClassReport | None = None
    # Track the last few integer constants pushed, to attribute keys to call sites.
    recent_ints: list[int] = []
    invoke_index: dict[tuple[str, str, str], list[int]] = defaultdict(list)

    for line in disasm.splitlines():
        cm = CLASS_RE.match(line)
        if cm:
            name = cm.group("name")
            current = reports.setdefault(name, ClassReport(name=name))
            recent_ints.clear()
            continue

        if current is None:
            continue

        if not current.ahegao_noise and AHEGAO_FIELD_RE.search(line):
            current.ahegao_noise = True

        mm = METHOD_RE.match(line)
        if mm:
            name = mm.group("name")
            args = mm.group("args").strip()
            ret = mm.group("ret")
            flags = mm.group("flags")
            recent_ints.clear()
            if name == "<clinit>":
                current.has_clinit = True
            if not args and ret in ("byte[]", "int[]"):
                current.array_factories.append(name)

            # Decryptor stubs are always static and return String.
            if "static" in flags and ret.endswith("String") and name not in ("<init>", "<clinit>"):
                desc = SIG_TO_DESC.get(args.replace(" ", ""))
                if desc:
                    current.decryptors.append(
                        Decryptor(
                            clazz=current.name,
                            name=name,
                            descriptor=desc,
                            variant=DECRYPTOR_DESCS[desc],
                        )
                    )
            continue

        # Present only under `javap -v`; harmless to also honour it.
        dm = DESC_RE.match(line)
        if dm:
            continue

        # Cheap control-flow-flattening heuristic: dense switch dispatch + goto churn.
        if "lookupswitch" in line or "tableswitch" in line:
            current.flattening_score += 3
        elif re.search(r"\bgoto\b", line):
            current.flattening_score += 1

        # Track integer pushes so we can associate literal keys with decryptor calls.
        im = re.search(r"\b(?:bipush|sipush)\s+(-?\d+)", line)
        if im:
            recent_ints.append(int(im.group(1)))
            if len(recent_ints) > 4:
                recent_ints.pop(0)
        elif re.search(r"\biconst_(m?\d)", line):
            tok = re.search(r"\biconst_(m?\d)", line).group(1)
            recent_ints.append(-1 if tok == "m1" else int(tok))
            if len(recent_ints) > 4:
                recent_ints.pop(0)
        elif "ldc" in line:
            lm = re.search(r"//\s*int\s+(-?\d+)", line)
            if lm:
                recent_ints.append(int(lm.group(1)))
                if len(recent_ints) > 4:
                    recent_ints.pop(0)

        inv = INVOKE_RE.search(line)
        if inv:
            desc = inv.group("desc")
            if desc in DECRYPTOR_DESCS:
                owner = (inv.group("owner") or current.name).replace("/", ".")
                key = (owner, inv.group("name"), desc)
                if recent_ints:
                    invoke_index[key].append(recent_ints[-1])
                else:
                    invoke_index[key].append(0)
            elif desc in WRAPPER_DESCS and inv.group("name") in ("checkType", "hash"):
                current.wrapper_calls[desc] += 1

    # Attach call-site stats back onto the decryptor records.
    for rep in reports.values():
        for d in rep.decryptors:
            hits = invoke_index.get((d.clazz, d.name, d.descriptor), [])
            d.callsites = len(hits)
            d.observed_keys = sorted(set(hits))[:32]

    return reports


def main() -> int:
    ap = argparse.ArgumentParser(description="Skidfuscator static triage")
    ap.add_argument("jar", type=Path)
    ap.add_argument("--javap", default="javap", help="path to javap binary")
    ap.add_argument("--json", type=Path, help="write full report as JSON")
    ap.add_argument("--limit", type=int, default=0, help="only scan first N classes (fast pass)")
    args = ap.parse_args()

    if not args.jar.exists():
        print(f"[!] no such file: {args.jar}", file=sys.stderr)
        return 1

    classes = list_classes(args.jar)
    if args.limit:
        classes = classes[: args.limit]
    print(f"[*] {len(classes)} classes in {args.jar.name}")

    disasm = run_javap(args.jar, classes, args.javap)
    if not disasm.strip():
        print("[!] javap produced no output - is the JDK on PATH?", file=sys.stderr)
        return 1

    reports = parse(disasm)

    decryptors = [d for r in reports.values() for d in r.decryptors]
    flattened = sorted(
        (r for r in reports.values() if r.flattening_score > 20),
        key=lambda r: -r.flattening_score,
    )
    wrapper_totals: dict[str, int] = defaultdict(int)
    for r in reports.values():
        for desc, count in r.wrapper_calls.items():
            wrapper_totals[desc] += count
    ahegao_classes = [r.name for r in reports.values() if r.ahegao_noise]

    print(f"\n=== Skidfuscator indicators ===")
    print(f"  candidate decryptor methods : {len(decryptors)}")
    print(f"  heavily flattened classes   : {len(flattened)}")
    print(f"  hash-wrapped instanceof/equals calls : {sum(wrapper_totals.values())}")
    print(f"  Ahegao decoy-field classes  : {len(ahegao_classes)}")

    if decryptors:
        print(f"\n=== String decryptors (hook these) ===")
        for d in sorted(decryptors, key=lambda x: -x.callsites):
            print(f"  {d.clazz}.{d.name}{d.descriptor}")
            print(f"      variant   : {d.variant}")
            print(f"      callsites : {d.callsites}")
            if d.observed_keys:
                preview = ", ".join(str(k) for k in d.observed_keys[:8])
                print(f"      keys seen : {preview}")
    else:
        print("\n[!] No decryptor signature matched. Either strings aren't encrypted,")
        print("    or this build uses a generator variant not in DECRYPTOR_DESCS.")

    if flattened:
        print(f"\n=== Most flattened classes ===")
        for r in flattened[:15]:
            print(f"  {r.flattening_score:5d}  {r.name}")

    if wrapper_totals:
        print(f"\n=== Hash-wrapped comparisons (not noise - a real secret is hidden here) ===")
        for desc, count in wrapper_totals.items():
            print(f"  {WRAPPER_DESCS[desc]}: {count} call site(s)")
        print("  The decimal literal beside each call is an xx3/XXH3 hash of the real")
        print("  value (a type's internal name, or a compared-against string/password/")
        print("  command) - not recoverable from the sample alone without either an")
        print("  XXH3 implementation to brute-force candidate strings, or reading the")
        print("  still-plaintext comparison at runtime (breakpoint/hook the surrounding")
        print("  java/lang/String.equals or instanceof-adjacent branch).")

    if ahegao_classes:
        print(f"\n=== Ahegao noise (AhegaoTransformer) - skip entirely ===")
        print(f"  {len(ahegao_classes)} class(es) carry an unused private static String[]")
        print("  field (name contains \"nothing_to_see_here\") populated only in <clinit>")
        print("  with ASCII art and never read anywhere. Dead data, not logic - ignore it")
        print("  rather than spending time on it in a decompile.")

    if decryptors or wrapper_totals or ahegao_classes:
        print(f"\n=== Reading the decompiled output ===")
        print("  - Wrapper calls above (sdk/SDK.checkType / sdk/SDK.hash) are semantically")
        print("    `instanceof` / `.equals()` / `.equalsIgnoreCase()` under the hood - Skidfuscator")
        print("    must preserve that behavior, so mentally substitute them back in and move on;")
        print("    the interesting part is whatever value they're being compared against.")
        print("  - Every non-entry-point method also gains one extra trailing `int` parameter")
        print("    (InterproceduralTransformer): a value threaded from the caller and XORed into")
        print("    the callee's block predicates. It is real plumbing, not a wrapper to unwrap -")
        print("    it is *why* call signatures look padded and why SkidStatic's number/predicate")
        print("    recovery has to walk a multi-instruction XOR chain instead of one local load.")

    if args.json:
        payload = {
            "jar": str(args.jar),
            "classes": len(classes),
            "decryptors": [asdict(d) for d in decryptors],
            "flattened": [
                {"name": r.name, "score": r.flattening_score} for r in flattened
            ],
            "wrapper_calls": dict(wrapper_totals),
            "ahegao_noise_classes": ahegao_classes,
        }
        args.json.write_text(json.dumps(payload, indent=2), encoding="utf-8")
        print(f"\n[*] wrote {args.json}")

    print("\nNext: run the agent to recover plaintext at runtime:")
    print("  java -javaagent:skid-agent.jar=out=strings.txt -jar <sample.jar>")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
