#!/usr/bin/env python3
"""
Comprehensive Java beautifier and deobfuscator.
Cleans up broken control flow, renames variables, and makes code more readable.
"""

import re
import sys
from pathlib import Path
from collections import defaultdict


class JavaBeautifier:
    """Beautifies and deobfuscates Java code."""

    def __init__(self):
        self.var_mappings = {}
        self.method_counter = 0
        self.loop_counter = 0

    def fix_broken_braces(self, content):
        """Fix broken/incomplete brace statements."""
        lines = content.split('\n')
        fixed = []

        for i, line in enumerate(lines):
            stripped = line.strip()

            # Skip empty lines
            if not stripped:
                fixed.append('')
                continue

            # Fix incomplete statements like ") {}" or "} while ("
            if stripped == 'while (' or stripped.startswith('} while ('):
                fixed.append('// [OBFUSCATED LOOP]')
                continue

            if stripped.endswith(') {}'):
                fixed.append('// [OBFUSCATED STATEMENT]')
                continue

            # Fix broken if statements
            if re.match(r'if \([^)]*$', stripped):  # Unclosed if
                fixed.append('// [BROKEN IF]')
                continue

            fixed.append(line)

        return '\n'.join(fixed)

    def remove_obfuscated_loops(self, content):
        """Remove useless obfuscated loops."""
        # Remove infinite while loops that serve no purpose
        content = re.sub(r'\s*while \(true\)\s*\{\s*\}', '', content)
        content = re.sub(r'\s*do\s*\{\s*\}(?:\s*while\s*\([^)]*\))?;?', '', content)

        # Remove incomplete do-while blocks
        content = re.sub(r'\s*do\s*\{\s*\}\s*else\s*\{', 'else {', content)

        return content

    def rename_variables_intelligently(self, content):
        """Rename obfuscated variables to meaningful names."""
        # Field variables
        field_renames = {
            'var_463': 'targetList',
            'var_464': 'targetSelector',
            'var_465': 'targetIndex',
            'var_466': 'attackDelay',
            'var_467': 'currentYaw',
            'var_468': 'currentPitch',
            'var_469': 'rotationAngles',
            'var_470': 'autoBlockHandler',
            'var_471': 'noiseTimer',
            'var_472': 'noiseYaw',
            'var_473': 'noisePitch',
            'var_474': 'smoothYaw',
            'var_475': 'smoothPitch',
            'var_476': 'targetNoiseYaw',
            'var_477': 'targetNoisePitch',
            'var_482': 'colorManager',
            'var_483': 'espMode',
            'var_484': 'espAnimation',
            'var_485': 'lastRenderTarget',
            'counter_462': 'CONSTANT_ONE',
            'value_478': 'YAW_NOISE_STRENGTH',
            'value_479': 'PITCH_NOISE_STRENGTH',
            'value_480': 'REACH_MULTIPLIER',
            'value_481': 'REACH_DIVISOR',
        }

        for obfuscated, readable in field_renames.items():
            content = re.sub(rf'\b{obfuscated}\b', readable, content)

        return content

    def remove_xor_math(self, content):
        """Remove pointless XOR operations."""
        # Remove lines that are just XOR without real computation
        lines = content.split('\n')
        fixed = []

        for line in lines:
            # Skip pure XOR obfuscation lines
            if re.match(r'\s*var\d+\s*(\^=|=.*\^ var\d+)', line):
                fixed.append('// [XOR OBFUSCATION REMOVED]')
                continue

            # Skip byte assignments with just XOR
            if re.match(r'\s*byte var\d+\s*=\s*\(byte\)\s*\(\d+\s*\^', line):
                fixed.append('// [BYTE XOR REMOVED]')
                continue

            fixed.append(line)

        return '\n'.join(fixed)

    def remove_switch_fallthrough(self, content):
        """Clean up switch statements with only break."""
        # Remove useless switch cases
        content = re.sub(r'switch\s*\([^)]*\)\s*\{[^}]*case\s*\d+:\s*break;?\s*\}', '{}', content)

        return content

    def format_method_signatures(self, content):
        """Clean up method signatures."""
        # Ensure proper spacing around method signatures
        content = re.sub(r'public\s+(\w+)\s+m(\d+)\(', r'private \1 method_\2(', content)
        content = re.sub(r'private\s+(\w+)\s+m(\d+)\(', r'private \1 method_\2(', content)

        return content

    def beautify(self, content):
        """Run full beautification pipeline."""
        print("Starting beautification...")

        print("  1. Fixing broken braces...")
        content = self.fix_broken_braces(content)

        print("  2. Removing obfuscated loops...")
        content = self.remove_obfuscated_loops(content)

        print("  3. Renaming variables...")
        content = self.rename_variables_intelligently(content)

        print("  4. Removing XOR obfuscation...")
        content = self.remove_xor_math(content)

        print("  5. Removing switch fallthrough...")
        content = self.remove_switch_fallthrough(content)

        print("  6. Formatting method signatures...")
        content = self.format_method_signatures(content)

        print("  7. Final cleanup...")
        # Remove multiple consecutive empty lines
        content = re.sub(r'\n\s*\n\s*\n+', '\n\n', content)

        return content


def main():
    import argparse

    parser = argparse.ArgumentParser(description='Beautify deobfuscated Java code')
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

    beautifier = JavaBeautifier()
    beautified = beautifier.beautify(content)

    output_path = Path(args.output) if args.output else input_path.parent / f'{input_path.stem}.beautified.java'

    print(f"Writing to {output_path}...")
    with open(output_path, 'w', encoding='utf-8') as f:
        f.write(beautified)

    print(f"\nBeautification complete!")
    print(f"Original: {len(content)} bytes")
    print(f"Beautified: {len(beautified)} bytes")
    print(f"Reduction: {len(content) - len(beautified)} bytes ({100*(1-len(beautified)/len(content)):.1f}%)")


if __name__ == '__main__':
    main()
