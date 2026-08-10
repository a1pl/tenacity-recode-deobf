#!/usr/bin/env python3
"""
Aggressive Java deobfuscation - removes comments, cleans up control flow, minifies
"""

import re
import sys
from pathlib import Path


class AggressiveDeobfuscator:
    """More aggressive deobfuscation."""

    def __init__(self):
        pass

    def remove_comments(self, content):
        """Remove all comments (// and /* */)."""
        # Remove single-line comments
        content = re.sub(r'//.*?$', '', content, flags=re.MULTILINE)

        # Remove multi-line comments
        content = re.sub(r'/\*.*?\*/', '', content, flags=re.DOTALL)

        return content

    def clean_empty_lines(self, content):
        """Remove excessive empty lines."""
        # Replace multiple empty lines with single empty line
        content = re.sub(r'\n\s*\n\s*\n+', '\n\n', content)
        return content

    def remove_dead_code(self, content):
        """Remove obvious dead code."""
        # Remove throw statements that are unreachable
        content = re.sub(r'\s*throw new \w+\("double"\);?\s*', '\n', content)

        # Remove empty catch blocks with just throws
        content = re.sub(
            r'} catch \(\w+ \w+\)\s*\{\s*\}',
            '} catch (Exception e) {}',
            content
        )

        return content

    def simplify_control_flow(self, content):
        """Aggressive control flow simplification."""
        # Remove unreachable labels
        content = re.sub(r'label\d+:\s*\n', '', content)
        content = re.sub(r'label\d+:\s*{', '{', content)

        # Remove break labelXXX statements
        content = re.sub(r'\s*break label\d+;?\s*\n', '\n', content)

        # Simplify dummy do-while loops
        content = re.sub(
            r'do\s*\{\s*\}\s*while\s*\([^)]*\);?',
            '',
            content
        )

        # Remove unnecessary braces in empty blocks
        content = re.sub(r'\{\s*\n\s*\}', '{}', content)

        return content

    def remove_xor_obfuscation_lines(self, content):
        """Remove lines that are pure XOR obfuscation."""
        lines = content.split('\n')
        filtered = []

        for line in lines:
            # Skip lines that are just XOR operations on loop variables
            if re.match(r'\s*var\d+\s*=\s*\d+\s*\^\s*var\d+;?\s*$', line):
                continue
            # Skip lines that are just byte assignments with XOR
            if re.match(r'\s*byte var\d+\s*=\s*\(byte\)\s*\(\d+\s*\^\s*var\d+\);?\s*$', line):
                continue
            filtered.append(line)

        return '\n'.join(filtered)

    def remove_wrapped_assignment_lines(self, content):
        """Remove meaningless wrapper assignments."""
        # Remove lines like: int var10000 = 1234 ^ var351;
        content = re.sub(r'\s*int var10000\s*=\s*\d+\s*\^\s*\w+;?\s*\n', '', content)
        content = re.sub(r'\s*byte var\d+\s*=\s*\(byte\)\s*\(\d+\s*\^\s*\w+\);?\s*\n', '', content)

        return content

    def compress_variable_declarations(self, content):
        """Compress multiple variable declarations."""
        # This is careful - only compress obvious temporary vars
        lines = content.split('\n')
        result = []

        for i, line in enumerate(lines):
            result.append(line)

        return '\n'.join(result)

    def deobfuscate(self, content):
        """Run aggressive deobfuscation pipeline."""
        print("Starting aggressive deobfuscation...")

        print("  1. Removing comments...")
        content = self.remove_comments(content)

        print("  2. Removing dead code...")
        content = self.remove_dead_code(content)

        print("  3. Simplifying control flow...")
        content = self.simplify_control_flow(content)

        print("  4. Removing XOR obfuscation lines...")
        content = self.remove_xor_obfuscation_lines(content)

        print("  5. Removing wrapper assignments...")
        content = self.remove_wrapped_assignment_lines(content)

        print("  6. Cleaning empty lines...")
        content = self.clean_empty_lines(content)

        print("Deobfuscation complete!")
        return content


def main():
    """Main function."""
    import argparse

    parser = argparse.ArgumentParser(
        description='Aggressively deobfuscate Java files'
    )
    parser.add_argument('input_file', help='Input Java file')
    parser.add_argument(
        '-o', '--output',
        help='Output file (default: input_file.clean.java)'
    )

    args = parser.parse_args()

    input_path = Path(args.input_file)
    if not input_path.exists():
        print(f"Error: File not found: {input_path}")
        sys.exit(1)

    print(f"Reading {input_path}...")
    with open(input_path, 'r', encoding='utf-8', errors='ignore') as f:
        content = f.read()

    deobfuscator = AggressiveDeobfuscator()
    deobfuscated = deobfuscator.deobfuscate(content)

    if args.output:
        output_path = Path(args.output)
    else:
        output_path = input_path.parent / f'{input_path.stem}.clean.java'

    print(f"Writing to {output_path}...")
    with open(output_path, 'w', encoding='utf-8') as f:
        f.write(deobfuscated)

    print(f"\nSuccess! Cleaned file saved to: {output_path}")
    print(f"\nStatistics:")
    print(f"  Original size: {len(content)} bytes")
    print(f"  Cleaned size: {len(deobfuscated)} bytes")
    print(f"  Size reduction: {len(content) - len(deobfuscated)} bytes ({100 * (1 - len(deobfuscated) / len(content)):.1f}%)")


if __name__ == '__main__':
    main()
