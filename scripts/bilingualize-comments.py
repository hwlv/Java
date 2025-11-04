#!/usr/bin/env python3
# -*- coding: utf-8 -*-

"""
bilingualize-comments.py - Script to add Chinese translations to Java comments
Usage: python3 scripts/bilingualize-comments.py
"""

import os
import re
import sys
from pathlib import Path
from typing import Dict, List, Tuple, Optional

# Color codes for terminal output
class Colors:
    RED = '\033[0;31m'
    GREEN = '\033[0;32m'
    YELLOW = '\033[1;33m'
    BLUE = '\033[0;34m'
    NC = '\033[0m'  # No Color

def log_info(message: str):
    print(f"{Colors.GREEN}[INFO]{Colors.NC} {message}")

def log_warn(message: str):
    print(f"{Colors.YELLOW}[WARN]{Colors.NC} {message}")

def log_error(message: str):
    print(f"{Colors.RED}[ERROR]{Colors.NC} {message}")

def log_debug(message: str):
    print(f"{Colors.BLUE}[DEBUG]{Colors.NC} {message}")

# Translation dictionary for common terms
TRANSLATION_DICT: Dict[str, str] = {
    # General terms
    "This method implements": "此方法实现了",
    "This method": "此方法",
    "method": "方法",
    "class": "类",
    "interface": "接口",
    "function": "函数",
    "algorithm": "算法",
    "array": "数组",
    "list": "列表",
    "string": "字符串",
    
    # Sorting related
    "Generic Quick Sort": "通用快速排序",
    "Quick Sort": "快速排序",
    "Bubble Sort": "冒泡排序",
    "Merge Sort": "归并排序",
    "Selection Sort": "选择排序",
    "Insertion Sort": "插入排序",
    "Heap Sort": "堆排序",
    "Radix Sort": "基数排序",
    "Sort Algorithm": "排序算法",
    "sorting": "排序",
    "sorts": "排序",
    
    # Array operations
    "The array to be sorted": "待排序的数组",
    "Sorts the array in increasing order": "按递增顺序对数组进行排序",
    "Sorts the array in decreasing order": "按递减顺序对数组进行排序",
    "Swaps two elements in an array": "交换数组中的两个元素",
    "The first index of an array": "数组的第一个索引",
    "The last index of an array": "数组的最后一个索引",
    "the partition index of the array": "数组的分区索引",
    
    # Process descriptions
    "The sorting process": "排序过程",
    "This method finds the partition index for an array": "此方法为数组查找分区索引",
    "Finds the partition index of an array": "查找数组的分区索引",
    "Randomize the array to avoid the basically ordered sequences": "随机化数组以避免基本有序的序列",
    
    # Utility descriptions
    "Utility class for sorting": "排序工具类",
    "Checks if first element is less than second element": "检查第一个元素是否小于第二个元素",
    
    # Testing
    "Test class for": "测试类，用于",
    "Unit tests for": "单元测试，用于",
    
    # Common phrases
    "Author": "作者",
    "See also": "另请参阅",
    "param": "参数",
    "return": "返回",
    "returns": "返回",
    "throws": "抛出",
    "exception": "异常",
    "since": "起始版本",
    "version": "版本",
    "deprecated": "已弃用",
    
    # Data structures
    "node": "节点",
    "edge": "边",
    "vertex": "顶点",
    "tree": "树",
    "graph": "图",
    "stack": "栈",
    "queue": "队列",
    "heap": "堆",
    "linked list": "链表",
    "binary tree": "二叉树",
    "binary search tree": "二叉搜索树",
    
    # Algorithm paradigms
    "dynamic programming": "动态规划",
    "divide and conquer": "分治法",
    "greedy algorithm": "贪心算法",
    "backtracking": "回溯",
    "recursion": "递归",
    "iteration": "迭代",
    
    # Complexity
    "time complexity": "时间复杂度",
    "space complexity": "空间复杂度",
    "Big O notation": "大O表示法",
    
    # Mathematical terms
    "prime number": "质数",
    "factorial": "阶乘",
    "fibonacci": "斐波那契",
    "greatest common divisor": "最大公约数",
    "least common multiple": "最小公倍数",
    
    # Common verbs
    "initialize": "初始化",
    "validate": "验证",
    "calculate": "计算",
    "process": "处理",
    "generate": "生成",
    "transform": "转换",
    "compare": "比较",
    "swap": "交换",
    "insert": "插入",
    "delete": "删除",
    "update": "更新",
    "retrieve": "检索",
}

def contains_chinese(text: str) -> bool:
    """Check if text contains Chinese characters."""
    return bool(re.search(r'[\u4e00-\u9fff]', text))

def translate_to_chinese(english_text: str) -> str:
    """Translate English text to Chinese using dictionary lookup."""
    # Clean the text
    text = english_text.strip()
    
    # Check if already contains Chinese
    if contains_chinese(text):
        return text
    
    # Try exact matches first
    if text in TRANSLATION_DICT:
        return TRANSLATION_DICT[text]
    
    # Try partial matches
    for english, chinese in TRANSLATION_DICT.items():
        if english.lower() in text.lower():
            text = text.replace(english, chinese)
    
    # If no translation found, provide a generic one
    if not contains_chinese(text):
        return f"翻译：{text}"
    
    return text

def process_java_file(file_path: Path) -> bool:
    """Process a single Java file to add Chinese translations."""
    log_debug(f"Processing file: {file_path}")
    
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            lines = f.readlines()
    except UnicodeDecodeError:
        log_error(f"Cannot read {file_path} as UTF-8")
        return False
    
    # Check if file already contains Chinese
    file_content = ''.join(lines)
    if contains_chinese(file_content):
        log_debug(f"Skipping {file_path} (already contains Chinese)")
        return False
    
    new_lines = []
    in_javadoc = False
    in_block_comment = False
    changes_made = False
    
    for i, line in enumerate(lines):
        stripped_line = line.strip()
        
        # Check for Javadoc start
        if re.match(r'^\s*/\*\*$', line):
            in_javadoc = True
            new_lines.append(line)
            continue
        
        # Check for block comment start
        if re.match(r'^\s*/\*', line) and not line.endswith('*/\n'):
            in_block_comment = True
            new_lines.append(line)
            continue
        
        # Check for comment end
        if line.endswith('*/\n'):
            if in_javadoc:
                in_javadoc = False
            elif in_block_comment:
                in_block_comment = False
            new_lines.append(line)
            continue
        
        # Process lines inside comments
        if in_javadoc or in_block_comment:
            # Extract comment content
            comment_match = re.match(r'^\s*\*\s*(.*)$', line)
            if comment_match:
                comment_content = comment_match.group(1).strip()
                
                # Skip empty lines, @tags, or lines with special characters
                if (not comment_content or 
                    comment_content.startswith('@') or 
                    comment_content.startswith('<') or
                    comment_content.endswith('>') or
                    '//' in comment_content):
                    new_lines.append(line)
                    continue
                
                # Translate the content
                chinese_translation = translate_to_chinese(comment_content)
                
                # Output original line
                new_lines.append(line)
                
                # Add Chinese translation with same indentation
                leading_whitespace = re.match(r'^(\s*)', line).group(1)
                new_lines.append(f"{leading_whitespace} * {chinese_translation}\n")
                changes_made = True
            else:
                new_lines.append(line)
        else:
            # Process inline comments
            if '//' in line and not line.strip().startswith('//'):
                parts = line.split('//')
                if len(parts) >= 2:
                    code_part = '//'.join(parts[:-1])
                    comment_part = parts[-1].strip()
                    
                    if comment_part and not contains_chinese(comment_part):
                        chinese_translation = translate_to_chinese(comment_part)
                        new_lines.append(f"{code_part}// {comment_part} // {chinese_translation}\n")
                        changes_made = True
                    else:
                        new_lines.append(line)
                else:
                    new_lines.append(line)
            else:
                new_lines.append(line)
    
    # Write back if changes were made
    if changes_made:
        try:
            with open(file_path, 'w', encoding='utf-8') as f:
                f.writelines(new_lines)
            log_info(f"Updated: {file_path}")
            return True
        except Exception as e:
            log_error(f"Error writing {file_path}: {e}")
            return False
    
    return False

def find_all_java_files(project_root: Path) -> List[Path]:
    """Find all Java files in src/main and src/test directories."""
    java_files = []
    
    src_dirs = [
        project_root / "src" / "main",
        project_root / "src" / "test"
    ]
    
    for src_dir in src_dirs:
        if src_dir.exists():
            for java_file in src_dir.rglob("*.java"):
                java_files.append(java_file)
    
    return sorted(java_files)

def validate_utf8_config(project_root: Path) -> bool:
    """Validate UTF-8 configuration in pom.xml."""
    pom_file = project_root / "pom.xml"
    
    log_info("Validating UTF-8 configuration in pom.xml...")
    
    if not pom_file.exists():
        log_error("pom.xml not found")
        return False
    
    try:
        with open(pom_file, 'r', encoding='utf-8') as f:
            pom_content = f.read()
        
        if 'UTF-8' in pom_content:
            log_info("UTF-8 configuration found in pom.xml")
            return True
        else:
            log_warn("UTF-8 encoding not found in pom.xml. Please ensure proper UTF-8 configuration.")
            return False
    except Exception as e:
        log_error(f"Error reading pom.xml: {e}")
        return False

def main():
    """Main execution function."""
    script_dir = Path(__file__).parent
    project_root = script_dir.parent
    
    log_info("Starting bilingual comment processing...")
    
    # Validate UTF-8 configuration
    validate_utf8_config(project_root)
    
    # Find all Java files
    java_files = find_all_java_files(project_root)
    log_info(f"Found {len(java_files)} Java files to process")
    
    # Process files
    processed = 0
    updated = 0
    
    for java_file in java_files:
        processed += 1
        
        if processed % 10 == 0:
            log_info(f"Progress: {processed}/{len(java_files)} files processed")
        
        if process_java_file(java_file):
            updated += 1
    
    log_info("Processing completed!")
    log_info(f"Total files processed: {processed}")
    log_info(f"Files updated: {updated}")

if __name__ == "__main__":
    main()