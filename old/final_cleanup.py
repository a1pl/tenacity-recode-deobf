#!/usr/bin/env python3
"""
Final cleanup - remove empty blocks, dead code, and excessive whitespace
"""

import re
import sys
from pathlib import Path


class FinalCleanup:
    """Final pass cleanup."""

    def __init__(self):
        pass

    def remove_empty_blocks(self, content):
        """Remove empty braces and blocks with only whitespace."""
        # Remove empty blocks: { } or {\n}
        content = re.sub(r'\{\s*\}', '', content)

        # Remove blocks with only comments or whitespace
        content = re.sub(r'\{\s*//[^\n]*\n\s*\}', '', content)

        return content

    def remove_excessive_whitespace(self, content):
        """Remove excessive blank lines and trailing whitespace."""
        lines = content.split('\n')
        cleaned = []
        consecutive_blanks = 0

        for line in lines:
            # Remove trailing whitespace
            line = line.rstrip()

            # Count consecutive blank lines
            if not line.strip():
                consecutive_blanks += 1
                # Only keep max 1 blank line between code
                if consecutive_blanks <= 1:
                    cleaned.append('')
            else:
                consecutive_blanks = 0
                cleaned.append(line)

        # Remove leading blank lines
        while cleaned and not cleaned[0].strip():
            cleaned.pop(0)

        # Remove trailing blank lines
        while cleaned and not cleaned[-1].strip():
            cleaned.pop()

        return '\n'.join(cleaned)

    def remove_orphaned_braces(self, content):
        """Remove orphaned closing braces and unmatched braces."""
        lines = content.split('\n')
        cleaned = []
        brace_stack = []

        for i, line in enumerate(lines):
            stripped = line.strip()

            # Track brace matching
            if '{' in stripped:
                brace_stack.append(i)
            if '}' in stripped:
                if brace_stack:
                    brace_stack.pop()
                else:
                    # Orphaned closing brace
                    continue

            cleaned.append(line)

        return '\n'.join(cleaned)

    def remove_dead_code_patterns(self, content):
        """Remove common dead code patterns."""
        # Remove empty catch blocks
        content = re.sub(r'catch\s*\([^)]*\)\s*\{\s*\}', '', content)

        # Remove lines that are just variable assignments with no impact
        # var103 = 1664845983; (standalone number assignment)
        content = re.sub(r'\s*\w+\s*=\s*\d+\s*;?\s*(?=\n)', '\n', content)

        # Remove var declarations that are immediately unused
        # This is safer - only removes if followed by a close brace or method end
        lines = content.split('\n')
        filtered = []

        for i, line in enumerate(lines):
            stripped = line.strip()

            # Skip lines that are just numeric XOR assignments
            if re.match(r'\w+\s*=\s*\d+\s*\^', stripped):
                continue

            # Skip lines that are method calls with no effect (like m347)
            if re.match(r'm347\([^)]*\);', stripped):
                continue

            # Skip throw statements in dead code
            if re.match(r'throw new \w+\(', stripped) and i < len(lines) - 1:
                next_line = lines[i + 1].strip() if i + 1 < len(lines) else ''
                if next_line in ['', '}', '//']:
                    continue

            filtered.append(line)

        return '\n'.join(filtered)

    def cleanup(self, content):
        """Run full cleanup pipeline."""
        print("Starting final cleanup...")

        print("  1. Removing empty blocks...")
        content = self.remove_empty_blocks(content)

        print("  2. Removing dead code patterns...")
        content = self.remove_dead_code_patterns(content)

        print("  3. Removing orphaned braces...")
        content = self.remove_orphaned_braces(content)

        print("  4. Removing excessive whitespace...")
        content = self.remove_excessive_whitespace(content)

        print("Final cleanup complete!")
        return content


def main():
    import argparse

    parser = argparse.ArgumentParser(description='Final cleanup pass')
    parser.add_argument('input_file', help='Input Java file')
    parser.add_argument('-o', '--output', help='Output file')

    args = parser.parse_args()

    input_path = Path(args.input_file)
    if not input_path.exists():
        print(f"Error: {input_path} not found")
        sys.exit(1)

    print(f"Reading {input_path}...")
    with open(input_path, 'r', encoding='utf-8', errors='ignore') as f:
        content = f.read()

    cleanup = FinalCleanup()
    cleaned = cleanup.cleanup(content)

    output_path = Path(args.output) if args.output else input_path.parent / f'{input_path.stem}.final.java'

    print(f"Writing to {output_path}...")
    with open(output_path, 'w', encoding='utf-8') as f:
        f.write(cleaned)

    print(f"\nCleanup complete!")
    print(f"Original: {len(content)} bytes")
    print(f"Final: {len(cleaned)} bytes")
    print(f"Reduction: {len(content) - len(cleaned)} bytes ({100*(1-len(cleaned)/len(content)):.1f}%)")


if __name__ == '__main__':
    main()
