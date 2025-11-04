#!/usr/bin/env python3
"""
Comment Bilingualizer Tool

Converts English Java comments and Javadoc to bilingual format (English + Simplified Chinese).
"""

import os
import re
import sys
from pathlib import Path
from typing import Dict, Tuple

# Glossary for translation
GLOSSARY: Dict[str, str] = {
    # Algorithmic Terms
    "algorithm": "算法",
    "sort": "排序",
    "search": "搜索",
    "data structure": "数据结构",
    "array": "数组",
    "list": "列表",
    "tree": "树",
    "graph": "图",
    "node": "节点",
    "edge": "边",
    "vertex": "顶点",
    "heap": "堆",
    "stack": "栈",
    "queue": "队列",
    "hash table": "哈希表",
    "linked list": "链表",
    "binary tree": "二叉树",
    "binary search tree": "二叉搜索树",
    "graph traversal": "图遍历",
    "depth-first search": "深度优先搜索",
    "breadth-first search": "广度优先搜索",
    "dynamic programming": "动态规划",
    "greedy algorithm": "贪心算法",
    "divide and conquer": "分治",
    "recursion": "递归",
    "iteration": "迭代",
    "time complexity": "时间复杂度",
    "space complexity": "空间复杂度",
    "Big O notation": "大O表示法",
    "comparison": "比较",
    "swap": "交换",
    "merge": "合并",
    "partition": "分区",
    "pivot": "基准",
    "median": "中位数",
    "minimum": "最小值",
    "maximum": "最大值",
    "average": "平均值",
    "element": "元素",
    "index": "索引",
    "key": "键",
    "value": "值",
    "pair": "键值对",
    "map": "映射",
    "set": "集合",
    "subset": "子集",
    "permutation": "排列",
    "combination": "组合",
    "factorial": "阶乘",
    "fibonacci": "斐波那契",
    "prime number": "质数",
    "palindrome": "回文",
    "anagram": "变位词",
    "string": "字符串",
    "character": "字符",
    "substring": "子字符串",
    "pattern": "模式",
    "regular expression": "正则表达式",
    
    # Common Verbs
    "implement": "实现",
    "find": "查找",
    "insert": "插入",
    "delete": "删除",
    "update": "更新",
    "remove": "移除",
    "add": "添加",
    "create": "创建",
    "initialize": "初始化",
    "compare": "比较",
    "split": "分割",
    "reverse": "反转",
    "rotate": "旋转",
    "validate": "验证",
    "check": "检查",
    "test": "测试",
    "optimize": "优化",
    "improve": "改进",
    "calculate": "计算",
    "compute": "计算",
    "generate": "生成",
    "return": "返回",
    "get": "获取",
    "set": "设置",
    
    # Common Nouns
    "method": "方法",
    "function": "函数",
    "class": "类",
    "interface": "接口",
    "variable": "变量",
    "parameter": "参数",
    "argument": "参数",
    "field": "字段",
    "property": "属性",
    "object": "对象",
    "instance": "实例",
    "type": "类型",
    "generic": "泛型",
    "collection": "集合",
    "framework": "框架",
    "library": "库",
    "utility": "工具",
    "helper": "辅助",
    "exception": "异常",
    "error": "错误",
    "bug": "缺陷",
    "fix": "修复",
    "feature": "特性",
    "requirement": "需求",
    "specification": "规范",
    "documentation": "文档",
    "comment": "注释",
    "Javadoc": "Javadoc文档",
    
    # Common Adjectives
    "efficient": "高效的",
    "optimal": "最优的",
    "fast": "快速的",
    "slow": "慢的",
    "simple": "简单的",
    "complex": "复杂的",
    "easy": "容易的",
    "difficult": "困难的",
    "correct": "正确的",
    "incorrect": "不正确的",
    "valid": "有效的",
    "invalid": "无效的",
    "empty": "空的",
    "full": "满的",
    "sorted": "已排序的",
    "unsorted": "未排序的",
    "ascending": "升序的",
    "descending": "降序的",
    "positive": "正的",
    "negative": "负的",
    "even": "偶数的",
    "odd": "奇数的",
    "unique": "唯一的",
    "duplicate": "重复的",
    "null": "空值的",
    "non-null": "非空的",
    
    # Common Phrases
    "worst case": "最坏情况",
    "best case": "最好情况",
    "average case": "平均情况",
    "edge case": "边界情况",
    "corner case": "特殊情况",
    "base case": "基本情况",
    "recursive case": "递归情况",
    "input validation": "输入验证",
    "error handling": "错误处理",
    "null check": "空值检查",
    "boundary condition": "边界条件",
    "in-place": "原地",
    "stable": "稳定的",
    "unstable": "不稳定的",
    "linear time": "线性时间",
    "logarithmic time": "对数时间",
    "quadratic time": "平方时间",
    "constant space": "常数空间",
    "linear space": "线性空间",
    
    # Testing Terms
    "test case": "测试用例",
    "unit test": "单元测试",
    "integration test": "集成测试",
    "assertion": "断言",
    "expected result": "期望结果",
    "actual result": "实际结果",
    "test coverage": "测试覆盖率",
    "mock": "模拟",
    "stub": "存根",
    "fixture": "测试夹具",
    "setup": "设置",
    "teardown": "清理",
}

# Sort glossary by key length (longest first) for better matching
SORTED_GLOSSARY = sorted(GLOSSARY.items(), key=lambda x: len(x[0]), reverse=True)

# Regex patterns
JAVADOC_PATTERN = re.compile(r'/\*\*(.*?)\*/', re.DOTALL)
BLOCK_COMMENT_PATTERN = re.compile(r'/\*(.*?)\*/', re.DOTALL)
LINE_COMMENT_PATTERN = re.compile(r'//(.*?)$', re.MULTILINE)
CHINESE_CHAR_PATTERN = re.compile(r'[\u4e00-\u9fff]')

def is_already_bilingual(text: str) -> bool:
    """Check if text already contains Chinese characters."""
    return bool(CHINESE_CHAR_PATTERN.search(text))

def has_meaningful_translation(original: str, translated: str) -> bool:
    """Check if the translation is meaningful (not just a few character changes)."""
    # Skip if translation is too short or doesn't contain Chinese
    if len(translated) < 2 or not CHINESE_CHAR_PATTERN.search(translated):
        return False
    
    # Skip if original is very short (likely not worth translating)
    if len(original.strip()) < 4:
        return False
    
    # Skip if original contains mostly non-alphabetic characters
    non_alpha = sum(1 for c in original if not c.isalpha() and not c.isspace())
    if non_alpha > len(original) * 0.5:
        return False
    
    # Only translate if at least 30% of the text was translated to Chinese
    chinese_chars = len(CHINESE_CHAR_PATTERN.findall(translated))
    if chinese_chars < len(original) * 0.3:
        return False
    
    return True

def translate_text(text: str) -> str:
    """Translate English text using the glossary."""
    if not text.strip():
        return text
    
    # Work on a copy to preserve original
    result = text
    
    # Process longer terms first to avoid partial matches
    for english_term, chinese_term in SORTED_GLOSSARY:
        # Use word boundaries and case-insensitive matching
        pattern = re.compile(r'\b' + re.escape(english_term) + r'\b', re.IGNORECASE)
        
        def replace_match(match):
            original_word = match.group(0)
            # Preserve original case
            if original_word.isupper():
                return chinese_term.upper()
            elif original_word.istitle():
                return chinese_term.capitalize()
            else:
                return chinese_term
        
        # Replace all occurrences
        result = pattern.sub(replace_match, result)
    
    return result

def process_javadoc(javadoc: str) -> str:
    """Process a Javadoc comment to make it bilingual."""
    if is_already_bilingual(javadoc):
        return javadoc
    
    # Extract content inside /** ... */
    content = javadoc[2:-2].strip()
    lines = content.split('\n')
    
    result = ["/**"]
    
    for line in lines:
        stripped = line.strip()
        if stripped.startswith('*'):
            stripped = stripped[1:].strip()
        
        if stripped:
            # Add original English line
            result.append(f" * {stripped}")
            
            # Add Chinese translation only if meaningful translation exists
            translated = translate_text(stripped)
            if translated != stripped and has_meaningful_translation(stripped, translated):
                result.append(f" * {translated}")
        else:
            result.append(" *")
    
    result.append(" */")
    return '\n'.join(result)

def process_block_comment(block_comment: str) -> str:
    """Process a block comment to make it bilingual."""
    if is_already_bilingual(block_comment):
        return block_comment
    
    # Skip if it's a Javadoc
    if block_comment.startswith("/**"):
        return block_comment
    
    # Extract content inside /* ... */
    content = block_comment[1:-1].strip()
    lines = content.split('\n')
    
    result = ["/*"]
    
    for line in lines:
        stripped = line.strip()
        if stripped:
            # Add original English line
            result.append(f" * {stripped}")
            
            # Add Chinese translation only if meaningful translation exists
            translated = translate_text(stripped)
            if translated != stripped and has_meaningful_translation(stripped, translated):
                result.append(f" * {translated}")
        else:
            result.append(" *")
    
    result.append(" */")
    return '\n'.join(result)

def process_line_comment(line_comment: str) -> str:
    """Process a line comment to make it bilingual."""
    if is_already_bilingual(line_comment):
        return line_comment
    
    content = line_comment[2:].strip()
    translated = translate_text(content)
    
    if translated != content and has_meaningful_translation(content, translated):
        return f"// {content} / {translated}"
    
    return line_comment

def process_java_file(file_path: Path) -> None:
    """Process a Java file to make all comments bilingual."""
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            content = f.read()
    except UnicodeDecodeError:
        # Try with different encoding
        with open(file_path, 'r', encoding='latin-1') as f:
            content = f.read()
    
    original_content = content
    
    # Process Javadoc comments
    def replace_javadoc(match):
        return process_javadoc(match.group(0))
    
    content = JAVADOC_PATTERN.sub(replace_javadoc, content)
    
    # Process block comments (non-Javadoc)
    def replace_block_comment(match):
        comment = match.group(0)
        if not comment.startswith("/**"):
            return process_block_comment(comment)
        return comment
    
    content = BLOCK_COMMENT_PATTERN.sub(replace_block_comment, content)
    
    # Process line comments
    def replace_line_comment(match):
        return process_line_comment(match.group(0))
    
    content = LINE_COMMENT_PATTERN.sub(replace_line_comment, content)
    
    # Write back if changed
    if content != original_content:
        with open(file_path, 'w', encoding='utf-8') as f:
            f.write(content)
        print(f"Updated: {file_path}")
    else:
        print(f"No changes needed: {file_path}")

def process_directory(directory_path: Path) -> None:
    """Process all Java files in directory recursively."""
    if not directory_path.exists() or not directory_path.is_dir():
        print(f"Error: Invalid directory {directory_path}")
        return
    
    for file_path in directory_path.rglob("*.java"):
        print(f"Processing: {file_path}")
        process_java_file(file_path)

def main():
    """Main function."""
    project_root = Path.cwd()
    
    # Define source directories
    main_source = project_root / "src" / "main" / "java" / "com" / "thealgorithms"
    test_source = project_root / "src" / "test" / "java" / "com" / "thealgorithms"
    
    print("Starting comment bilingualization...")
    
    if main_source.exists():
        print(f"Processing main source files in: {main_source}")
        process_directory(main_source)
    else:
        print(f"Warning: Main source directory not found: {main_source}")
    
    if test_source.exists():
        print(f"Processing test source files in: {test_source}")
        process_directory(test_source)
    else:
        print(f"Warning: Test source directory not found: {test_source}")
    
    print("Comment bilingualization completed!")

if __name__ == "__main__":
    main()