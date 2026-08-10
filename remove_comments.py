#!/usr/bin/env python3
"""Remove ALL comments from Java file"""

import re
from pathlib import Path

def remove_all_comments(content):
    """Remove all // and /* */ comments"""
    # Remove single-line comments
    content = re.sub(r'//.*?$', '', content, flags=re.MULTILINE)

    # Remove multi-line comments
    content = re.sub(r'/\*.*?\*/', '', content, flags=re.DOTALL)

    return content

def cleanup_whitespace(content):
    """Clean up excessive whitespace"""
    lines = content.split('\n')
    cleaned = []
    consecutive_blanks = 0

    for line in lines:
        line = line.rstrip()

        if not line.strip():
            consecutive_blanks += 1
            if consecutive_blanks <= 1:
                cleaned.append('')
        else:
            consecutive_blanks = 0
            cleaned.append(line)

    # Remove leading/trailing blanks
    while cleaned and not cleaned[0].strip():
        cleaned.pop(0)
    while cleaned and not cleaned[-1].strip():
        cleaned.pop()

    return '\n'.join(cleaned)

input_file = Path(r"c:\Users\sunsuke\corpseflower\decomp\test_out_deobf\C86_final.java")
with open(input_file, 'r', encoding='utf-8') as f:
    content = f.read()

print(f"Removing comments...")
content = remove_all_comments(content)

print(f"Cleaning whitespace...")
content = cleanup_whitespace(content)

output_file = input_file.parent / "C86_clean_final.java"
with open(output_file, 'w', encoding='utf-8') as f:
    f.write(content)

print(f"\nDone!")
with open(input_file, 'r', encoding='utf-8', errors='ignore') as f:
    orig_size = len(f.read())
print(f"Before: {orig_size} bytes")
print(f"After: {len(content)} bytes")
print(f"Reduction: {orig_size - len(content)} bytes ({100*(1-len(content)/orig_size):.1f}%)")
print(f"Output: {output_file}")
