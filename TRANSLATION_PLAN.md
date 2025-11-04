# 简体中文本地化计划

> 本计划围绕 [TheAlgorithms/Java](README.md) 仓库展开，帮助贡献者协同推进 zh-CN 文档与注释翻译。

## 总体目标

- 为核心文档（README、CONTRIBUTING 等）提供高质量的简体中文版本。
- 分阶段为 `src/main/java/com/thealgorithms` 下的算法与数据结构补充双语注释。
- 借助自动化脚本与术语表保持多语言内容结构一致、术语统一。

## 工作流概览

1. **基线分支：** 所有中文化成果集中在长期分支 `feat/zh-CN-i18n`，定期同步 `master`。
2. **任务分支：** 从长期分支衍生 `docs/zh-cn/<模块>-<主题>`，完成后向 `feat/zh-CN-i18n` 发起 PR。
3. **结构校验：** 使用 `python3 scripts/i18n/sync_docs.py <英文文档> <中文文档>` 检查标题层级；必要时通过 `--template` 生成骨架。
4. **术语统一：** 所有专有名词须符合 [GLOSSARY.zh-CN.md](GLOSSARY.zh-CN.md)。新增条目需同步更新术语表。
5. **双语注释：** 英文原文保留，中文译文紧随其后，遵循 [CONTRIBUTING.zh-CN.md](CONTRIBUTING.zh-CN.md) 中的格式规范。

## 模块翻译清单

| 模块 | 目录 | 翻译状态 | 复核状态 | 下一步 |
| --- | --- | --- | --- | --- |
| Audio Filters | `audiofilters` | ☐ 未开始 | ☐ 未复核 | 盘点音频术语，确认 FFT 等专有名词译法 |
| Backtracking | `backtracking` | ☐ 未开始 | ☐ 未复核 | 补充经典搜索问题的双语注释 |
| Bit Manipulation | `bitmanipulation` | ☐ 未开始 | ☐ 未复核 | 对位运算技巧添加示例与注释 |
| Ciphers | `ciphers` | ☐ 未开始 | ☐ 未复核 | 统一加密术语并补充算法说明 |
| Compression | `compression` | ☐ 未开始 | ☐ 未复核 | 描述压缩流程与常用编码策略 |
| Conversions | `conversions` | ☐ 未开始 | ☐ 未复核 | 为进制转换等工具类补足注释 |
| Data Structures | `datastructures` | ☐ 未开始 | ☐ 未复核 | 分子目录逐步补充（堆、图、树等） |
| Dev Utils | `devutils` | ☐ 未开始 | ☐ 未复核 | 说明调试与工具类的用途 |
| Divide and Conquer | `divideandconquer` | ☐ 未开始 | ☐ 未复核 | 针对分治步骤添加流程描述 |
| Dynamic Programming | `dynamicprogramming` | ☐ 未开始 | ☐ 未复核 | 结合子问题与状态转移解释代码 |
| Geometry | `geometry` | ☐ 未开始 | ☐ 未复核 | 阐述几何算法背景与图示术语 |
| Graph | `graph` | ☐ 未开始 | ☐ 未复核 | 统一顶点/边等词汇，补充注释 |
| Greedy Algorithms | `greedyalgorithms` | ☐ 未开始 | ☐ 未复核 | 注明贪心选择性质与证明思路 |
| IO | `io` | ☐ 未开始 | ☐ 未复核 | 说明输入输出辅助类的用途 |
| Line Clipping | `lineclipping` | ☐ 未开始 | ☐ 未复核 | 描述可视化算法与裁剪流程 |
| Maths | `maths` | ☐ 未开始 | ☐ 未复核 | 按子领域（数论、组合数学等）推进 |
| Matrix | `matrix` | ☐ 未开始 | ☐ 未复核 | 补充矩阵运算步骤及复杂度 |
| Miscellaneous | `misc` | ☐ 未开始 | ☐ 未复核 | 分类梳理，标注适用场景 |
| Others | `others` | ☐ 未开始 | ☐ 未复核 | 巡检不易归类的实现，添加说明 |
| Physics | `physics` | ☐ 未开始 | ☐ 未复核 | 解释物理常量、单位与仿真背景 |
| Puzzles and Games | `puzzlesandgames` | ☐ 未开始 | ☐ 未复核 | 补充题目规则与搜索思路 |
| Randomized | `randomized` | ☐ 未开始 | ☐ 未复核 | 引入概率分析与随机策略描述 |
| Recursion | `recursion` | ☐ 未开始 | ☐ 未复核 | 强调终止条件与递推关系 |
| Scheduling | `scheduling` | ☐ 未开始 | ☐ 未复核 | 标注输入/输出格式与应用场景 |
| Searches | `searches` | ☐ 未开始 | ☐ 未复核 | 统一搜索类型术语，补充复杂度 |
| Sliding Window | `slidingwindow` | ☐ 未开始 | ☐ 未复核 | 举例常见窗口模式与注意事项 |
| Sorts | `sorts` | ☐ 未开始 | ☐ 未复核 | 梳理排序特性、稳定性与复杂度 |
| Stacks | `stacks` | ☐ 未开始 | ☐ 未复核 | 阐述栈用途与典型应用 |
| Strings | `strings` | ☐ 未开始 | ☐ 未复核 | 说明字符串算法的匹配策略 |
| Tree | `tree` | ☐ 未开始 | ☐ 未复核 | 指出树结构特性与遍历方法 |

## 下一步建议

- 以模块为单位建立 Issue 或任务清单，指派译者并跟踪复核。
- 每次合并前运行 `mvn -B clean verify`（由 CI 验证）确保新增注释不影响构建。
- 定期更新本计划的状态列，明确完成度与后续优先级。
