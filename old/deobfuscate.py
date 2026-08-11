#!/usr/bin/env python3
"""
Partial Java deobfuscation script for Tenacity client modules.
Removes anti-tamper code, renames variables, and simplifies control flow.
"""

import re
import sys
from pathlib import Path
from collections import defaultdict


class JavaDeobfuscator:
    """Deobfuscates obfuscated Java code."""

    def __init__(self):
        self.var_map = {}  # Map of obfuscated names to deobfuscated names
        self.var_types = defaultdict(str)  # Inferred types
        self.var_usage_count = defaultdict(int)

    def analyze_variables(self, content):
        """Analyze variable names and their usage patterns."""
        # Find variable declarations
        var_pattern = r'(\w+)\s+(f\d+|var\d+)\s*='
        for match in re.finditer(var_pattern, content):
            var_type, var_name = match.groups()
            self.var_types[var_name] = var_type
            self.var_usage_count[var_name] += 1

        # Find method parameter types
        param_pattern = r'(\w+)\s+(f\d+|var\d+)\s*[,\)]'
        for match in re.finditer(param_pattern, content):
            var_type, var_name = match.groups()
            if var_name not in self.var_types:
                self.var_types[var_name] = var_type

    def rename_variables(self, content):
        """Rename obfuscated variables to meaningful names."""
        # Pattern for field variables (f###)
        field_pattern = r'\bf(\d+)\b'

        for match in re.finditer(field_pattern, content):
            old_name = f'f{match.group(1)}'
            var_num = int(match.group(1))

            # Create meaningful names based on type
            var_type = self.var_types.get(old_name, '')

            if old_name not in self.var_map:
                if 'C' in var_type:  # Custom class
                    new_name = f'{var_type.lower()}_{var_num}'
                elif 'List' in var_type:
                    new_name = f'list_{var_num}'
                elif 'Map' in var_type:
                    new_name = f'map_{var_num}'
                elif 'boolean' in var_type:
                    new_name = f'flag_{var_num}'
                elif 'int' in var_type:
                    new_name = f'counter_{var_num}'
                elif 'float' in var_type or 'double' in var_type:
                    new_name = f'value_{var_num}'
                else:
                    new_name = f'var_{var_num}'

                self.var_map[old_name] = new_name

        # Apply variable renames
        for old, new in self.var_map.items():
            content = re.sub(rf'\b{old}\b', new, content)

        return content

    def remove_anti_tamper(self, content):
        """Remove anti-tamper code and obfuscated control flow."""
        lines = content.split('\n')
        filtered_lines = []
        skip_block = False
        brace_count = 0

        for line in lines:
            # Skip anti-tamper library calls
            if 'mpmpknulvboktiny' in line:
                # Skip entire statement
                if not skip_block:
                    filtered_lines.append(f'// REMOVED: {line.strip()}')
                skip_block = True
                brace_count = line.count('{') - line.count('}')
                continue

            if skip_block:
                brace_count += line.count('{') - line.count('}')
                if brace_count <= 0:
                    skip_block = False
                continue

            # Remove dummy do-while loops with obfuscated conditions
            if 'do {' in line and 'while (mpmpknulvboktiny' in line:
                continue
            if re.match(r'\s*}\s*while\s*\(.*mpmpknulvboktiny', line):
                continue

            # Remove unnecessary XOR operations on control variables
            if '^ var' in line and re.search(r'=\s*\d+\s*\^', line):
                # This is likely an XOR obfuscation, keep but comment
                filtered_lines.append(f'// DEOBF: {line.strip()}')
                continue

            # Remove throw statements from obfuscated blocks
            if 'throw new' in line and 'double' in line:
                filtered_lines.append('// REMOVED: ' + line.strip())
                continue

            filtered_lines.append(line)

        return '\n'.join(filtered_lines)

    def decrypt_strings(self, content):
        """Attempt to decrypt XOR-encrypted strings."""
        # Pattern: byte array XOR operations
        # Look for common patterns from the codebase

        # Find string operations that look encrypted
        encrypted_patterns = [
            (r'new String\(.*?getBytes\(\).*?\)', 'ENCRYPTED_STRING'),
            (r'\.substring\(\w+,\s*\w+\)', 'SUBSTRING_OP'),
        ]

        for pattern, label in encrypted_patterns:
            for match in re.finditer(pattern, content):
                # These are likely encrypted, mark them
                pass

        return content

    def simplify_control_flow(self, content):
        """Simplify obfuscated control flow."""
        lines = content.split('\n')

        # Remove unnecessary label declarations
        content = re.sub(r'label\d+:\s*\n', '', content)

        # Remove break label statements that are unnecessary
        content = re.sub(r'\s+break label\d+;\s*\n', '\n', content)

        # Simplify switch statements with only default case
        content = re.sub(
            r'switch\s*\([^)]*\)\s*\{\s*default:\s*',
            '// Simplified switch: ',
            content
        )

        return content

    def deobfuscate(self, content):
        """Run full deobfuscation pipeline."""
        print("Starting deobfuscation...")

        # Step 1: Analyze variables
        print("  1. Analyzing variables...")
        self.analyze_variables(content)

        # Step 2: Remove anti-tamper code
        print("  2. Removing anti-tamper code...")
        content = self.remove_anti_tamper(content)

        # Step 3: Rename variables
        print("  3. Renaming obfuscated variables...")
        content = self.rename_variables(content)

        # Step 4: Decrypt strings
        print("  4. Attempting string decryption...")
        content = self.decrypt_strings(content)

        # Step 5: Simplify control flow
        print("  5. Simplifying control flow...")
        content = self.simplify_control_flow(content)

        print("Deobfuscation complete!")
        return content


def main():
    """Main function."""
    import argparse

    parser = argparse.ArgumentParser(
        description='Deobfuscate Java files from Tenacity client'
    )
    parser.add_argument('input_file', help='Input Java file to deobfuscate')
    parser.add_argument(
        '-o', '--output',
        help='Output file (default: input_file.deobf.java)'
    )
    parser.add_argument(
        '--aggressive',
        action='store_true',
        help='More aggressive deobfuscation (may break code)'
    )

    args = parser.parse_args()

    # Read input file
    input_path = Path(args.input_file)
    if not input_path.exists():
        print(f"Error: File not found: {input_path}")
        sys.exit(1)

    print(f"Reading {input_path}...")
    with open(input_path, 'r', encoding='utf-8', errors='ignore') as f:
        content = f.read()

    # Deobfuscate
    deobfuscator = JavaDeobfuscator()
    deobfuscated = deobfuscator.deobfuscate(content)

    # Determine output path
    if args.output:
        output_path = Path(args.output)
    else:
        output_path = input_path.parent / f'{input_path.stem}.deobf.java'

    # Write output
    print(f"Writing to {output_path}...")
    with open(output_path, 'w', encoding='utf-8') as f:
        f.write(deobfuscated)

    print(f"\nSuccess! Deobfuscated file saved to: {output_path}")

    # Print statistics
    print(f"\nStatistics:")
    print(f"  Variables renamed: {len(deobfuscator.var_map)}")
    print(f"  Original size: {len(content)} bytes")
    print(f"  Deobfuscated size: {len(deobfuscated)} bytes")
    print(f"  Size reduction: {len(content) - len(deobfuscated)} bytes")


if __name__ == '__main__':
    main()
