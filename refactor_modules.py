#!/usr/bin/env python3
"""
Script to search for ClickGUI render modules and rename them to camelCase
based on their module names extracted from the code.
"""

import os
import re
import shutil
from pathlib import Path


def to_camel_case(name):
    """Convert a name to camelCase."""
    # Handle multi-word names by splitting on spaces or special characters
    words = re.split(r'[\s\-_]+', name)
    if not words:
        return name

    # First word is lowercase, rest are capitalized
    return words[0].lower() + ''.join(word.capitalize() for word in words[1:])


def extract_module_name(file_path):
    """Extract module name from super() call in Java file."""
    try:
        with open(file_path, 'r', encoding='utf-8', errors='ignore') as f:
            content = f.read()

        # Look for pattern: super("ModuleName", C16.RENDER, ...)
        match = re.search(r'super\s*\(\s*"([^"]+)"\s*,\s*C16\.RENDER\s*,', content)
        if match:
            return match.group(1)
    except Exception as e:
        print(f"Error reading {file_path}: {e}")

    return None


def find_render_modules(root_dir):
    """Find all render modules in the codebase."""
    modules = {}

    # Walk through all Java files
    for root, dirs, files in os.walk(root_dir):
        for file in files:
            if file.endswith('.java'):
                file_path = os.path.join(root, file)
                module_name = extract_module_name(file_path)

                if module_name:
                    modules[file_path] = module_name

    return modules


def rename_files(modules, dry_run=True):
    """Rename files to their camelCase module names."""
    results = []

    for old_path, module_name in sorted(modules.items()):
        # Convert module name to camelCase
        camel_name = to_camel_case(module_name)

        # Get the directory and create new filename
        dir_path = os.path.dirname(old_path)
        new_filename = f"{camel_name}.java"
        new_path = os.path.join(dir_path, new_filename)

        # Skip if file already has the correct name
        if old_path == new_path:
            results.append({
                'status': 'SKIP',
                'old': old_path,
                'new': new_path,
                'reason': 'Already correct name'
            })
            continue

        # Skip if target already exists
        if os.path.exists(new_path):
            results.append({
                'status': 'SKIP',
                'old': old_path,
                'new': new_path,
                'reason': 'Target file already exists'
            })
            continue

        try:
            if dry_run:
                results.append({
                    'status': 'DRY_RUN',
                    'old': old_path,
                    'new': new_path,
                    'module': module_name,
                    'camelCase': camel_name
                })
            else:
                shutil.move(old_path, new_path)
                results.append({
                    'status': 'RENAMED',
                    'old': old_path,
                    'new': new_path,
                    'module': module_name,
                    'camelCase': camel_name
                })
        except Exception as e:
            results.append({
                'status': 'ERROR',
                'old': old_path,
                'new': new_path,
                'error': str(e)
            })

    return results


def main():
    """Main function."""
    import argparse

    parser = argparse.ArgumentParser(
        description='Rename ClickGUI render modules to camelCase based on their names'
    )
    parser.add_argument(
        'root_dir',
        nargs='?',
        default='.',
        help='Root directory to search (default: current directory)'
    )
    parser.add_argument(
        '--execute',
        action='store_true',
        help='Actually rename files (default is dry-run)'
    )
    parser.add_argument(
        '--output',
        help='Save results to a file'
    )

    args = parser.parse_args()

    print(f"Searching for render modules in: {args.root_dir}")
    print()

    # Find all render modules
    modules = find_render_modules(args.root_dir)
    print(f"Found {len(modules)} render modules")
    print()

    # Rename files
    mode = "EXECUTE" if args.execute else "DRY-RUN"
    print(f"Running in {mode} mode:")
    print("=" * 80)

    results = rename_files(modules, dry_run=not args.execute)

    # Display results
    renamed_count = 0
    error_count = 0
    skip_count = 0

    for result in results:
        status = result['status']

        if status == 'RENAMED':
            renamed_count += 1
            print(f"✓ RENAMED: {result['module']} -> {result['camelCase']}")
            print(f"  {os.path.basename(result['old'])} -> {os.path.basename(result['new'])}")
        elif status == 'DRY_RUN':
            renamed_count += 1
            print(f"→ DRY-RUN: {result['module']} -> {result['camelCase']}")
            print(f"  {os.path.basename(result['old'])} -> {os.path.basename(result['new'])}")
        elif status == 'SKIP':
            skip_count += 1
            print(f"⊘ SKIP: {os.path.basename(result['old'])}")
            print(f"  Reason: {result['reason']}")
        elif status == 'ERROR':
            error_count += 1
            print(f"✗ ERROR: {os.path.basename(result['old'])}")
            print(f"  {result['error']}")

        print()

    # Summary
    print("=" * 80)
    print(f"Summary: {renamed_count} renamed, {skip_count} skipped, {error_count} errors")

    if not args.execute:
        print("\nTo actually rename files, run with --execute flag")

    # Save to file if requested
    if args.output:
        with open(args.output, 'w') as f:
            f.write("RENDER MODULE REFACTORING RESULTS\n")
            f.write("=" * 80 + "\n\n")

            for result in results:
                status = result['status']
                if status in ['RENAMED', 'DRY_RUN']:
                    f.write(f"{result['module']:<25} -> {result['camelCase']:<25}\n")
                    f.write(f"  Old: {result['old']}\n")
                    f.write(f"  New: {result['new']}\n\n")

            f.write("=" * 80 + "\n")
            f.write(f"Total: {renamed_count} to rename, {skip_count} skipped, {error_count} errors\n")

        print(f"\nResults saved to: {args.output}")


if __name__ == '__main__':
    main()
