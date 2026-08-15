#!/usr/bin/env python3
"""
Runtime Skidfuscator deobfuscation - Python side.

Launches SkidDebugger (a JDI-based Java process - see agent/src/SkidDebugger.java)
against a target jar, streams the target's own console output live, and
collects every string/predicate the JVM decrypts as it actually runs the
program. No bytecode is modified; SkidDebugger just hooks method entry/exit
on the JVM's real stack frames.

This RUNS the target program. Only point it at something you have the right
to run - for anything you didn't write yourself, use an isolated VM.

Usage:
    python skid_debug.py <target.jar> [mainClass] [--json out.json] [-- program-args...]

("--" must come last: everything after it goes to the target's own main(),
untouched by this script's own --json/--agent flags.)
"""

from __future__ import annotations

import argparse
import json
import subprocess
import sys
import threading
from collections import defaultdict
from dataclasses import dataclass, field
from pathlib import Path


@dataclass
class Report:
    # (owner, method, desc) -> list of {"value":..., "caller":..., "callerBci":...}
    strings: dict[tuple[str, str, str], list[dict]] = field(default_factory=lambda: defaultdict(list))
    # (owner, method, desc) -> caller location -> set of observed int values
    predicates: dict[tuple[str, str, str], dict[str, set[int]]] = field(
        default_factory=lambda: defaultdict(lambda: defaultdict(set))
    )
    exit_code: int | None = None


def find_agent_jar() -> Path:
    here = Path(__file__).resolve().parent
    candidate = here.parent / "agent" / "skid-agent.jar"
    if candidate.exists():
        return candidate
    print(f"[!] skid-agent.jar not found at {candidate} - build it first (agent\\build.ps1)", file=sys.stderr)
    sys.exit(1)


def stream_stderr(proc: subprocess.Popen) -> None:
    """Target's own stdout/stderr arrive on our stderr, prefixed by SkidDebugger. Echo live."""
    for line in proc.stderr:
        sys.stderr.write(line)
        sys.stderr.flush()


def run(jar: Path, main_class: str | None, classpath: str | None, jre_home: str | None,
        vmopts: list[str], prog_args: list[str], agent_jar: Path) -> Report:
    cmd = ["java", "-cp", str(agent_jar), "SkidDebugger", "--jar", str(jar)]
    if main_class:
        cmd += ["--main", main_class]
    if classpath:
        cmd += ["--cp", classpath]
    if jre_home:
        cmd += ["--home", jre_home]
    for opt in vmopts:
        cmd += ["--vmopt", opt]
    if prog_args:
        cmd.append("--")
        cmd.extend(prog_args)

    print(f"[*] launching under SkidDebugger: {' '.join(cmd)}", file=sys.stderr)
    proc = subprocess.Popen(cmd, stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True, bufsize=1)

    err_thread = threading.Thread(target=stream_stderr, args=(proc,), daemon=True)
    err_thread.start()

    report = Report()
    for line in proc.stdout:
        line = line.strip()
        if not line:
            continue
        try:
            event = json.loads(line)
        except json.JSONDecodeError:
            print(f"[!] non-JSON line from SkidDebugger: {line}", file=sys.stderr)
            continue
        handle_event(event, report)

    proc.wait()
    err_thread.join(timeout=2)
    return report


def handle_event(event: dict, report: Report) -> None:
    etype = event.get("type")
    if etype == "string":
        key = (event["owner"], event["method"], event["desc"])
        report.strings[key].append({
            "value": event["value"],
            "caller": event["caller"],
            "callerBci": event["callerBci"],
        })
    elif etype == "predicate":
        key = (event["owner"], event["method"], event["desc"])
        caller = f'{event["caller"]}@{event["callerBci"]}'
        report.predicates[key][caller].add(event["value"])
    elif etype == "exit":
        report.exit_code = event.get("code")


def print_report(report: Report) -> None:
    print("\n=== Runtime string recovery ===")
    if not report.strings:
        print("  (none observed - no decryptor-shaped method was called, or the code path never ran)")
    for (owner, name, desc), hits in report.strings.items():
        print(f"  {owner}.{name}{desc}")
        seen = set()
        for h in hits:
            if h["value"] in seen:
                continue
            seen.add(h["value"])
            print(f'      "{h["value"]}"   <- {h["caller"]}@{h["callerBci"]}')

    print("\n=== Runtime predicate recovery ===")
    if not report.predicates:
        print("  (none observed - no confirmed bitwise-hash helper was called)")
    for (owner, name, desc), by_caller in report.predicates.items():
        print(f"  {owner}.{name}{desc}")
        for caller, values in by_caller.items():
            vals = ", ".join(str(v) for v in sorted(values))
            note = "" if len(values) == 1 else "  [!] multiple distinct values at this call site"
            print(f"      {caller} -> {vals}{note}")

    if report.exit_code is not None:
        print(f"\n[*] target exited with code {report.exit_code}")


def main() -> int:
    # Split our own flags from the target's program args ourselves: argparse's
    # REMAINDER greedily swallows *everything* after the first positional it
    # doesn't recognize, including flags meant for us (e.g. --json), if it's
    # asked to coexist with other optionals. Splitting on a literal "--" first
    # sidesteps that entirely - only tokens after it ever reach the target.
    argv = sys.argv[1:]
    if "--" in argv:
        idx = argv.index("--")
        own_argv, prog_args = argv[:idx], argv[idx + 1:]
    else:
        own_argv, prog_args = argv, []

    ap = argparse.ArgumentParser(description="Runtime Skidfuscator deobfuscation via JDI")
    ap.add_argument("jar", type=Path, help="deobfuscation target - also what gets statically prescanned")
    ap.add_argument("main_class", nargs="?", default=None, help="override Main-Class from the manifest")
    ap.add_argument("--json", type=Path, help="write the full report as JSON")
    ap.add_argument("--agent", type=Path, help="path to skid-agent.jar (default: ../agent/skid-agent.jar)")
    ap.add_argument("--cp", dest="classpath", help="full launch classpath, if more than just the jar (e.g. a game client's dependency jars); supports dir\\* wildcards")
    ap.add_argument("--home", dest="jre_home", help="alternate JAVA_HOME to launch the target under")
    ap.add_argument("--vmopt", action="append", default=[], help="extra JVM option, repeatable (-Djava.library.path=..., -noverify, ...)")
    args = ap.parse_args(own_argv)

    if not args.jar.exists():
        print(f"[!] no such file: {args.jar}", file=sys.stderr)
        return 1

    agent_jar = args.agent or find_agent_jar()
    report = run(args.jar, args.main_class, args.classpath, args.jre_home, args.vmopt, prog_args, agent_jar)
    print_report(report)

    if args.json:
        payload = {
            "strings": {f"{o}.{n}{d}": v for (o, n, d), v in report.strings.items()},
            "predicates": {
                f"{o}.{n}{d}": {caller: sorted(vals) for caller, vals in by_caller.items()}
                for (o, n, d), by_caller in report.predicates.items()
            },
            "exit_code": report.exit_code,
        }
        args.json.write_text(json.dumps(payload, indent=2), encoding="utf-8")
        print(f"\n[*] wrote {args.json}")

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
