#!/usr/bin/env python3
"""
Enhanced script to rename 'com' folder to 'dev' and update package names.
Includes backup option and dry-run mode.
"""

import os
import shutil
import sys
import argparse
from pathlib import Path

def parse_args():
    """Parse command line arguments."""
    parser = argparse.ArgumentParser(
        description="Rename 'com' folder to 'dev' and update package names"
    )
    parser.add_argument(
        '--dry-run',
        action='store_true',
        help="Show what would be done without making changes"
    )
    parser.add_argument(
        '--backup',
        action='store_true',
        help="Create a backup of the 'com' folder before renaming"
    )
    parser.add_argument(
        '--path',
        default='.',
        help="Path to the directory containing the 'com' folder (default: current directory)"
    )
    return parser.parse_args()

def create_backup(com_path):
    """Create a backup of the com folder."""
    backup_path = com_path.parent / f"com_backup_{Path.cwd().name}"
    
    if backup_path.exists():
        print(f"Warning: Backup already exists at {backup_path}")
        return None
    
    print(f"Creating backup at {backup_path}...")
    try:
        shutil.copytree(com_path, backup_path)
        print("Backup created successfully")
        return backup_path
    except Exception as e:
        print(f"Error creating backup: {e}")
        return None

def rename_folder_com_to_dev(com_path, dry_run=False):
    """Rename the 'com' folder to 'dev'."""
    
    dev_path = com_path.parent / "dev"
    
    # Check if com folder exists
    if not com_path.exists() or not com_path.is_dir():
        print(f"Error: 'com' folder not found at {com_path}")
        sys.exit(1)
    
    # Check if dev folder already exists
    if dev_path.exists():
        print(f"Warning: 'dev' folder already exists at {dev_path}")
        response = input("Do you want to remove it and continue? (y/n): ").strip().lower()
        if response not in ['y', 'yes']:
            print("Operation cancelled.")
            sys.exit(0)
        if not dry_run:
            print(f"Removing existing 'dev' folder...")
            shutil.rmtree(dev_path)
        else:
            print(f"[DRY RUN] Would remove existing 'dev' folder")
    
    # Rename com to dev
    print(f"Renaming '{com_path}' to '{dev_path}'...")
    if not dry_run:
        try:
            com_path.rename(dev_path)
            print(f"Successfully renamed 'com' to 'dev'")
        except Exception as e:
            print(f"Error renaming folder: {e}")
            sys.exit(1)
    else:
        print("[DRY RUN] Would rename 'com' to 'dev'")
    
    return dev_path if not dry_run else None

def update_java_packages(dev_path, dry_run=False):
    """Update all .java files in the dev folder."""
    
    if not dev_path:
        return 0
    
    java_files = list(dev_path.rglob("*.java"))
    
    if not java_files:
        print("No .java files found in the 'dev' folder")
        return 0
    
    print(f"Found {len(java_files)} Java file(s) to process...")
    
    modified_count = 0
    
    for java_file in java_files:
        try:
            # Read the file content
            with open(java_file, 'r', encoding='utf-8') as f:
                content = f.read()
            
            # Check if file contains com.tenacity
            if 'com.tenacity' not in content:
                continue
            
            # Replace com.tenacity with dev.tenacity
            new_content = content.replace('com.tenacity', 'dev.tenacity')
            
            if not dry_run:
                # Write the updated content back
                with open(java_file, 'w', encoding='utf-8') as f:
                    f.write(new_content)
                print(f"  Updated: {java_file.relative_to(dev_path)}")
            else:
                print(f"  [DRY RUN] Would update: {java_file.relative_to(dev_path)}")
            
            modified_count += 1
            
        except Exception as e:
            print(f"  Error processing {java_file}: {e}")
    
    return modified_count

def main():
    """Main function."""
    
    args = parse_args()
    base_path = Path(args.path).resolve()
    
    print("=" * 60)
    print("Renaming 'com' to 'dev' and updating package names")
    print("=" * 60)
    print(f"Working directory: {base_path}")
    
    if args.dry_run:
        print("*** DRY RUN MODE - No changes will be made ***\n")
    
    com_path = base_path / "com"
    dev_path = None
    
    # Step 1: Create backup if requested
    if args.backup and not args.dry_run:
        create_backup(com_path)
    
    # Step 2: Rename folder
    dev_path = rename_folder_com_to_dev(com_path, args.dry_run)
    
    # Step 3: Update Java files
    if dev_path or args.dry_run:
        print("\n" + "=" * 60)
        print("Updating package names in Java files...")
        print("=" * 60)
        
        modified_count = update_java_packages(dev_path or com_path, args.dry_run)
        
        # Summary
        print("\n" + "=" * 60)
        print("Summary")
        print("=" * 60)
        if args.dry_run:
            print(f"✓ [DRY RUN] Would rename 'com' folder to 'dev'")
            print(f"✓ [DRY RUN] Would update {modified_count} Java file(s)")
        else:
            print(f"✓ Renamed 'com' folder to 'dev'")
            print(f"✓ Updated {modified_count} Java file(s)")
            print("\nAll done!")
        
        if modified_count > 0 and not args.dry_run:
            print("\nNote: All occurrences of 'com.tenacity' have been replaced with 'dev.tenacity'")

if __name__ == "__main__":
    main()