# CONTRIBUTING.zh-CN.md
# 贡献指南 (中文版)

This is the Chinese version of the contributing guidelines. For the English version, please see [CONTRIBUTING.md](CONTRIBUTING.md).
这是贡献指南的中文版本。英文版本请参见 [CONTRIBUTING.md](CONTRIBUTING.md)。

## Table of Contents / 目录

- [Getting Started / 开始](#getting-started-开始)
- [Development Setup / 开发环境设置](#development-setup-开发环境设置)
- [Coding Standards / 编码规范](#coding-standards-编码规范)
- [Bilingual Comments / 双语注释](#bilingual-comments-双语注释)
- [Testing / 测试](#testing-测试)
- [Documentation / 文档](#documentation-文档)
- [Submission Process / 提交流程](#submission-process-提交流程)

## Getting Started / 开始

Welcome to The Algorithms repository! We welcome contributions from developers of all skill levels.
欢迎来到 The Algorithms 代码库！我们欢迎所有技能水平的开发者的贡献。

### Prerequisites / 前置条件

- Java 21 or higher / Java 21 或更高版本
- Maven 3.6 or higher / Maven 3.6 或更高版本
- Git / Git 版本控制

## Development Setup / 开发环境设置

1. Fork the repository / 克隆仓库
2. Create a feature branch / 创建功能分支
3. Make your changes / 进行更改
4. Test your changes / 测试您的更改
5. Submit a pull request / 提交拉取请求

## Coding Standards / 编码规范

### General Guidelines / 一般指南

- Follow Java naming conventions / 遵循 Java 命名约定
- Use meaningful variable and method names / 使用有意义的变量和方法名
- Keep methods small and focused / 保持方法小而专注
- Add appropriate Javadoc comments / 添加适当的 Javadoc 注释

### Code Formatting / 代码格式化

The project uses Checkstyle for code formatting. Run the following command to check formatting:
项目使用 Checkstyle 进行代码格式化。运行以下命令检查格式：

```bash
mvn checkstyle:check
```

## Bilingual Comments / 双语注释

This repository supports bilingual (English + Simplified Chinese) comments to improve accessibility for Chinese-speaking developers.
本代码库支持双语（英文+简体中文）注释，以提高中文开发者的可访问性。

### Comment Convention / 注释约定

All Javadoc and inline comments should follow this format:
所有 Javadoc 和内联注释应遵循此格式：

```java
/**
 * This method implements the Generic Quick Sort
 * 此方法实现了通用快速排序
 *
 * @param array The array to be sorted
 *              待排序的数组
 * @return sorted array
 *         已排序的数组
 */
public <T extends Comparable<T>> T[] sort(T[] array) {
    // implementation here
    // 实现代码
}
```

### Automated Tools / 自动化工具

The project provides scripts to help maintain bilingual comments:
项目提供脚本来帮助维护双语注释：

#### Directory Synchronization / 目录同步

```bash
./scripts/sync-zh-folders.sh
```

This script creates Chinese-named directories with underscore prefix (e.g., `_排序`) alongside English directories for better discoverability.
此脚本创建带下划线前缀的中文名称目录（例如 `_排序`），与英文目录并存，以提高可发现性。

#### Comment Bilingualization / 注释双语化

```bash
python3 scripts/bilingualize-comments.py
```

This script automatically adds Chinese translations to existing English comments in an idempotent manner.
此脚本以幂等方式自动为现有英文注释添加中文翻译。

### Translation Guidelines / 翻译指南

1. **Consistency**: Use consistent terminology throughout the codebase
   **一致性**: 在整个代码库中使用一致的术语

2. **Reference the Glossary**: Consult [GLOSSARY.zh-CN.md](GLOSSARY.zh-CN.md) for standard translations
   **参考术语表**: 请查阅 [GLOSSARY.zh-CN.md](GLOSSARY.zh-CN.md) 获取标准翻译

3. **Technical Accuracy**: Prioritize technical accuracy over literal translation
   **技术准确性**: 优先考虑技术准确性而非字面翻译

4. **Clarity**: Use clear, concise language that developers can easily understand
   **清晰性**: 使用开发者容易理解的清晰、简洁的语言

### Idempotency / 幂等性

The bilingualization scripts are designed to be idempotent - running them multiple times will not create duplicate translations.
双语化脚本设计为幂等的 - 多次运行不会创建重复的翻译。

## Testing / 测试

### Running Tests / 运行测试

```bash
mvn test
```

### Test Coverage / 测试覆盖率

```bash
mvn jacoco:report
```

### Code Quality / 代码质量

The project uses several quality assurance tools:
项目使用几个质量保证工具：

- Checkstyle: Code style checking / 代码风格检查
- PMD: Code quality analysis / 代码质量分析
- SpotBugs: Bug detection / 错误检测

Run all quality checks:
运行所有质量检查：

```bash
mvn clean verify
```

## Documentation / 文档

### Javadoc Requirements / Javadoc 要求

- All public classes and methods must have Javadoc comments
- 所有公共类和方法必须有 Javadoc 注释
- Use bilingual format as described above
- 使用上述双语格式
- Include @param, @return, @throws tags where applicable
- 在适用的地方包含 @param、@return、@throws 标签

### README Files / README 文件

Each module should have a README.md file explaining:
每个模块应有一个 README.md 文件解释：

- Purpose of the module / 模块的目的
- Key algorithms implemented / 实现的关键算法
- Usage examples / 使用示例
- Time and space complexity / 时间和空间复杂度

## Submission Process / 提交流程

### Before Submitting / 提交前

1. **Run all tests**: Ensure all tests pass
   **运行所有测试**: 确保所有测试通过
   ```bash
   mvn clean verify
   ```

2. **Check code quality**: Ensure no Checkstyle, PMD, or SpotBugs violations
   **检查代码质量**: 确保 Checkstyle、PMD 或 SpotBugs 没有违规
   ```bash
   mvn checkstyle:check pmd:check spotbugs:check
   ```

3. **Update documentation**: Update relevant documentation including bilingual comments
   **更新文档**: 更新相关文档，包括双语注释

4. **Test bilingualization**: Run the bilingualization scripts if you've added new comments
   **测试双语化**: 如果添加了新注释，请运行双语化脚本
   ```bash
   python3 scripts/bilingualize-comments.py
   ```

### Pull Request Guidelines / 拉取请求指南

1. **Clear title**: Use a descriptive title for your pull request
   **清晰的标题**: 为拉取请求使用描述性标题

2. **Detailed description**: Explain what you changed and why
   **详细描述**: 解释您更改了什么以及为什么更改

3. **Link issues**: Reference any related issues
   **链接问题**: 引用任何相关问题

4. **Screenshots**: Include screenshots if applicable
   **截图**: 如果适用，包含截图

### Code Review Process / 代码审查流程

1. **Automated checks**: CI/CD pipeline will run automated tests
   **自动检查**: CI/CD 管道将运行自动测试
2. **Peer review**: Maintainers will review your code for:
   **同行审查**: 维护者将审查您的代码：
   - Algorithm correctness / 算法正确性
   - Code quality / 代码质量
   - Documentation completeness / 文档完整性
   - Bilingual comment quality / 双语注释质量

## Getting Help / 获取帮助

- **GitHub Issues**: Report bugs or request features
  **GitHub Issues**: 报告错误或请求功能
- **Discussions**: Ask questions or share ideas
  **Discussions**: 提问或分享想法
- **Email**: Contact maintainers directly
  **Email**: 直接联系维护者

## Recognition / 认可

Contributors are recognized in:
贡献者在以下地方获得认可：

- README.md contributors section / README.md 贡献者部分
- Git commit history / Git 提交历史
- Release notes / 发布说明

Thank you for contributing to The Algorithms!
感谢您对 The Algorithms 的贡献！