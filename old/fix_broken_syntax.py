#!/usr/bin/env python3
"""Fix remaining broken syntax"""

import re
from pathlib import Path

input_file = Path(r"c:\Users\sunsuke\corpseflower\decomp\test_out_deobf\C86_clean_final.java")
with open(input_file, 'r', encoding='utf-8', errors='ignore') as f:
    lines = f.readlines()

cleaned = []
i = 0
while i < len(lines):
    line = lines[i]
    stripped = line.strip()

    if not stripped:
        cleaned.append(line)
        i += 1
        continue

    if stripped in ['else', 'else {', '} else', '} else {']:
        if not any(l.strip() for l in lines[i+1:i+3]):
            i += 1
            continue

    if stripped.startswith('}') and stripped.endswith('{') and stripped == '} {':
        i += 1
        continue

    if re.match(r'^\s*else\s*$', line) and i + 1 < len(lines):
        next_line = lines[i + 1].strip()
        if next_line in ['', '}', '} }']:
            i += 1
            continue

    if stripped == 'byte' or stripped == 'int':
        if i + 1 < len(lines):
            next_line = lines[i + 1].strip()
            if not next_line or next_line == '}':
                i += 1
                continue

    if '  );' in line and not any(x in line for x in ['if', 'while', 'for', 'switch']):
        i += 1
        continue

    cleaned.append(line)
    i += 1

output_file = input_file.parent / "C86_FINAL.java"
with open(output_file, 'w', encoding='utf-8') as f:
    f.writelines(cleaned)

print(f"Original lines: {len(lines)}")
print(f"Cleaned lines: {len(cleaned)}")
print(f"Removed: {len(lines) - len(cleaned)} lines")
print(f"Output: {output_file}")

orig_size = sum(len(l.encode('utf-8')) for l in lines)
new_size = sum(len(l.encode('utf-8')) for l in cleaned)
print(f"Size: {orig_size} → {new_size} bytes ({100*(1-new_size/orig_size):.1f}% reduction)")
