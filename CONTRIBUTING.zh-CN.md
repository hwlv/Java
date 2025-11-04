> 英文原文请参阅 [CONTRIBUTING.md](CONTRIBUTING.md)。

## 如何贡献？

注意：*本仓库不收录 LeetCode 题目。那些题目只是基础算法的具体应用，可以在仓库中的其他算法实现里找到对应的原理。*

### 发现了 Bug？

- **请先确认问题是否已被报告。** 可在 GitHub 的[项目问题列表](https://github.com/TheAlgorithms/Java/issues)中搜索。
  - 如果问题已存在，并且你希望修复它，请[复刻（fork）](https://github.com/TheAlgorithms/Java/fork)仓库，并在拉取请求（Pull Request）中提交你的实现，维护者会进行评估。
  - 如果问题**尚未**被报告，请[新建 Issue](https://github.com/TheAlgorithms/Java/issues/new)。务必包含简洁明了的**标题**、问题的**描述**以及能够说明期望行为的**测试用例**。

注意：*请不要为了“认领”某个算法而新建 Issue。这会给维护者带来额外负担。直接提交你的实现，维护者会在评估后进行合并。*

### 想为文档做贡献？

1. [复刻仓库](https://github.com/TheAlgorithms/Java/fork)，在本地或在线完成修改。
2. 创建拉取请求。
3. 维护者会对请求进行审核。
4. 审核通过后，改动将被合并。

**简体中文本地化补充说明**

- **分支策略：**
  - 长期分支 `feat/zh-CN-i18n` 从 `master` 派生，用于集中管理已审核的翻译成果，并需定期同步上游。
  - 每次翻译任务从上述分支创建形如 `docs/zh-cn/<模块>-<主题>` 的短期分支，完稿后向 `feat/zh-CN-i18n` 发起 PR。
  - 稳定后一并向 `master` 合并，避免影响主干构建。
- **自动化脚本：** 使用 `scripts/i18n/sync_docs.py` 检查中文文档与英文原文的标题结构，并在需要时生成模板。
  ```bash
  # 校验 README 与中文翻译的结构
  python3 scripts/i18n/sync_docs.py README.md README.zh-CN.md

  # 为新文档生成翻译骨架
  python3 scripts/i18n/sync_docs.py path/to/source.md docs/README.zh-CN.md --template
  ```
  - `--force` 可在确认后覆盖既有中文文件，`--skip-check` 可跳过结构校验。
  - 校验失败时脚本会列出缺失或层级不一致的标题，请修复后重试。
- **双语 Javadoc / 注释规范：**
  - 保留英文原文，在下一行添加对应的中文翻译，缩进与排版保持一致。
  - 若英文段落包含列表或代码块，中文部分沿用相同格式。
  - 示例：
    ```java
    /**
     * Returns the greatest common divisor.
     * 计算并返回最大公约数。
     */
    ```
- **术语表：** 参考 [GLOSSARY.zh-CN.md](GLOSSARY.zh-CN.md) 统一译法，新增条目需在 PR 中说明理由并同步更新术语表。
- **译者自检清单：**
  - [ ] 改动基于 `feat/zh-CN-i18n` 分支，并已合并最新 `master`。
  - [ ] 使用自动化脚本完成结构校验或生成模板。
  - [ ] 核对术语表，确保专业词汇一致。
  - [ ] 英文注释完整保留，中文翻译紧随其后，排版符合规范。
  - [ ] 所有链接、命令与代码示例均已验证。
  - [ ] PR 描述包含翻译范围与待办事项。

### 想添加新功能？

- 请先[新建 Issue](https://github.com/TheAlgorithms/Java/issues/new)。
- 提供**标题**、**描述**以及能够展示期望行为的**测试用例**。

### 对源码还有疑问？

- 可以在 [GITTER 社区](https://gitter.im/TheAlgorithms/community?source=orgpage#)提问，或[新建 Issue](https://github.com/TheAlgorithms/Java/issues/new)。

:+1::tada: 了解流程之后，就轮到你来改进这个仓库啦，感谢你的贡献！ :+1::tada:

