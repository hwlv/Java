#!/usr/bin/env python3
"""Utilities to help keep Chinese translations in sync with their English originals.

This tool primarily checks whether a translated Markdown document mirrors the
heading structure of its English source. It can also generate a starter
translation template that embeds the English text alongside placeholders for the
Chinese content.
"""

from __future__ import annotations

import argparse
from dataclasses import dataclass
from pathlib import Path
from typing import Iterable, List


@dataclass(frozen=True)
class Heading:
    level: int
    title: str
    line_number: int


def iter_headings(lines: Iterable[str]) -> List[Heading]:
    """Extract Markdown headings with their level and line number."""
    headings: List[Heading] = []
    in_fence = False
    fence_token: str | None = None

    for index, raw_line in enumerate(lines, start=1):
        stripped = raw_line.lstrip()
        if stripped.startswith("```") or stripped.startswith("~~~"):
            marker = stripped[:3]
            if not in_fence:
                in_fence = True
                fence_token = marker
            elif marker == fence_token:
                in_fence = False
                fence_token = None
            continue
        if in_fence:
            continue
        if not stripped.startswith("#"):
            continue
        level = len(stripped) - len(stripped.lstrip("#"))
        title = stripped[level:].strip()
        headings.append(Heading(level=level, title=title, line_number=index))
    return headings


def compare_structures(english: List[Heading], chinese: List[Heading]) -> List[str]:
    """Return a list of human-readable differences between two heading lists."""
    messages: List[str] = []

    for index, english_heading in enumerate(english):
        if index >= len(chinese):
            messages.append(
                "缺少章节: 中文文档缺少与英语第 {0} 行标题“{1}”对应的段落。".format(
                    english_heading.line_number, english_heading.title
                )
            )
            continue
        chinese_heading = chinese[index]
        if chinese_heading.level != english_heading.level:
            messages.append(
                "层级不匹配: 英文标题“{0}” (第 {1} 行, 级别 {2}) 对应的中文标题位于第 {3} 行, 级别 {4}。".format(
                    english_heading.title,
                    english_heading.line_number,
                    english_heading.level,
                    chinese_heading.line_number,
                    chinese_heading.level,
                )
            )

    if len(chinese) > len(english):
        for heading in chinese[len(english) :]:
            messages.append(
                "额外章节: 中文文档在第 {0} 行存在没有英文来源的标题“{1}”。".format(
                    heading.line_number, heading.title
                )
            )

    return messages


def create_template(english_path: Path, chinese_path: Path) -> None:
    """Generate a translation template with bilingual placeholders."""
    english_lines = english_path.read_text(encoding="utf-8").splitlines()
    output: List[str] = []

    for raw_line in english_lines:
        stripped = raw_line.strip()
        if not stripped:
            output.append("")
            continue

        if stripped.startswith("#"):
            sharp_count = len(stripped) - len(stripped.lstrip("#"))
            title = stripped[sharp_count:].strip()
            output.append(f"{'#' * sharp_count} {title}")
            output.append("")
            output.append(f"> EN: {title}")
            output.append("（在此写入中文段落。）")
        else:
            output.append(f"> EN: {stripped}")
            output.append("（在此写入中文段落。）")
        output.append("")

    chinese_path.write_text("\n".join(output).rstrip("\n") + "\n", encoding="utf-8")


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description="检查或初始化简体中文翻译文档的工具。"
    )
    parser.add_argument(
        "english",
        type=Path,
        help="英文原始 Markdown 文件路径。",
    )
    parser.add_argument(
        "chinese",
        type=Path,
        help="中文翻译 Markdown 文件路径。",
    )
    parser.add_argument(
        "--template",
        action="store_true",
        help="若指定，则在中文文件不存在时生成带有占位符的翻译模板。",
    )
    parser.add_argument(
        "--force",
        action="store_true",
        help="结合 --template 使用时，即使中文文件已存在也重新生成模板。",
    )
    parser.add_argument(
        "--skip-check",
        action="store_true",
        help="仅生成模板而不检查章节结构。",
    )
    return parser.parse_args()


def main() -> int:
    args = parse_args()
    english_path: Path = args.english
    chinese_path: Path = args.chinese

    if not english_path.exists():
        print(f"找不到英文源文件: {english_path}")
        return 1

    if args.template:
        if chinese_path.exists() and not args.force:
            print(
                f"中文文件 {chinese_path} 已存在。使用 --force 可在确认后覆盖现有文件。"
            )
        else:
            create_template(english_path, chinese_path)
            print(f"已生成模板: {chinese_path}")

    if args.skip_check:
        return 0

    if not chinese_path.exists():
        print(
            f"中文文件 {chinese_path} 不存在。可以结合 --template 选项先生成骨架文件。"
        )
        return 1

    english_headings = iter_headings(english_path.read_text(encoding="utf-8").splitlines())
    chinese_headings = iter_headings(chinese_path.read_text(encoding="utf-8").splitlines())

    differences = compare_structures(english_headings, chinese_headings)
    if differences:
        print("发现以下结构差异：")
        for message in differences:
            print(f"- {message}")
        return 1

    print("结构检查通过：中文翻译的标题层级与英文原文一致。")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
