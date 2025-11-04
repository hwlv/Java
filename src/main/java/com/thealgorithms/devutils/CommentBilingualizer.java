package com.thealgorithms.devutils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * Utility class for bilingualizing Java comments and Javadoc.
 * Converts English comments to bilingual format (English + Simplified Chinese).
 *
 * @author The Algorithms Team
 */
public class CommentBilingualizer {

    private static final Map<String, String> GLOSSARY = new HashMap<>();
    private static final Pattern JAVADOC_PATTERN = Pattern.compile("/\\*\\*(.*?)\\*/", Pattern.DOTALL);
    private static final Pattern BLOCK_COMMENT_PATTERN = Pattern.compile("/\\*(.*?)\\*/", Pattern.DOTALL);
    private static final Pattern LINE_COMMENT_PATTERN = Pattern.compile("//(.*?)$", Pattern.MULTILINE);
    
    static {
        // Load glossary mappings
        loadGlossary();
    }

    private static void loadGlossary() {
        GLOSSARY.put("algorithm", "算法");
        GLOSSARY.put("sort", "排序");
        GLOSSARY.put("search", "搜索");
        GLOSSARY.put("data structure", "数据结构");
        GLOSSARY.put("array", "数组");
        GLOSSARY.put("list", "列表");
        GLOSSARY.put("tree", "树");
        GLOSSARY.put("graph", "图");
        GLOSSARY.put("node", "节点");
        GLOSSARY.put("edge", "边");
        GLOSSARY.put("vertex", "顶点");
        GLOSSARY.put("heap", "堆");
        GLOSSARY.put("stack", "栈");
        GLOSSARY.put("queue", "队列");
        GLOSSARY.put("hash table", "哈希表");
        GLOSSARY.put("linked list", "链表");
        GLOSSARY.put("binary tree", "二叉树");
        GLOSSARY.put("binary search tree", "二叉搜索树");
        GLOSSARY.put("graph traversal", "图遍历");
        GLOSSARY.put("depth-first search", "深度优先搜索");
        GLOSSARY.put("breadth-first search", "广度优先搜索");
        GLOSSARY.put("dynamic programming", "动态规划");
        GLOSSARY.put("greedy algorithm", "贪心算法");
        GLOSSARY.put("divide and conquer", "分治");
        GLOSSARY.put("recursion", "递归");
        GLOSSARY.put("iteration", "迭代");
        GLOSSARY.put("time complexity", "时间复杂度");
        GLOSSARY.put("space complexity", "空间复杂度");
        GLOSSARY.put("comparison", "比较");
        GLOSSARY.put("swap", "交换");
        GLOSSARY.put("merge", "合并");
        GLOSSARY.put("partition", "分区");
        GLOSSARY.put("pivot", "基准");
        GLOSSARY.put("median", "中位数");
        GLOSSARY.put("minimum", "最小值");
        GLOSSARY.put("maximum", "最大值");
        GLOSSARY.put("average", "平均值");
        GLOSSARY.put("element", "元素");
        GLOSSARY.put("index", "索引");
        GLOSSARY.put("key", "键");
        GLOSSARY.put("value", "值");
        GLOSSARY.put("pair", "键值对");
        GLOSSARY.put("map", "映射");
        GLOSSARY.put("set", "集合");
        GLOSSARY.put("subset", "子集");
        GLOSSARY.put("permutation", "排列");
        GLOSSARY.put("combination", "组合");
        GLOSSARY.put("factorial", "阶乘");
        GLOSSARY.put("fibonacci", "斐波那契");
        GLOSSARY.put("prime number", "质数");
        GLOSSARY.put("palindrome", "回文");
        GLOSSARY.put("anagram", "变位词");
        GLOSSARY.put("string", "字符串");
        GLOSSARY.put("character", "字符");
        GLOSSARY.put("substring", "子字符串");
        GLOSSARY.put("pattern", "模式");
        GLOSSARY.put("regular expression", "正则表达式");
        GLOSSARY.put("implement", "实现");
        GLOSSARY.put("find", "查找");
        GLOSSARY.put("insert", "插入");
        GLOSSARY.put("delete", "删除");
        GLOSSARY.put("update", "更新");
        GLOSSARY.put("remove", "移除");
        GLOSSARY.put("add", "添加");
        GLOSSARY.put("create", "创建");
        GLOSSARY.put("initialize", "初始化");
        GLOSSARY.put("compare", "比较");
        GLOSSARY.put("split", "分割");
        GLOSSARY.put("reverse", "反转");
        GLOSSARY.put("rotate", "旋转");
        GLOSSARY.put("validate", "验证");
        GLOSSARY.put("check", "检查");
        GLOSSARY.put("test", "测试");
        GLOSSARY.put("optimize", "优化");
        GLOSSARY.put("improve", "改进");
        GLOSSARY.put("calculate", "计算");
        GLOSSARY.put("compute", "计算");
        GLOSSARY.put("generate", "生成");
        GLOSSARY.put("return", "返回");
        GLOSSARY.put("get", "获取");
        GLOSSARY.put("set", "设置");
        GLOSSARY.put("method", "方法");
        GLOSSARY.put("function", "函数");
        GLOSSARY.put("class", "类");
        GLOSSARY.put("interface", "接口");
        GLOSSARY.put("variable", "变量");
        GLOSSARY.put("parameter", "参数");
        GLOSSARY.put("argument", "参数");
        GLOSSARY.put("field", "字段");
        GLOSSARY.put("property", "属性");
        GLOSSARY.put("object", "对象");
        GLOSSARY.put("instance", "实例");
        GLOSSARY.put("type", "类型");
        GLOSSARY.put("generic", "泛型");
        GLOSSARY.put("collection", "集合");
        GLOSSARY.put("framework", "框架");
        GLOSSARY.put("library", "库");
        GLOSSARY.put("utility", "工具");
        GLOSSARY.put("helper", "辅助");
        GLOSSARY.put("exception", "异常");
        GLOSSARY.put("error", "错误");
        GLOSSARY.put("bug", "缺陷");
        GLOSSARY.put("fix", "修复");
        GLOSSARY.put("feature", "特性");
        GLOSSARY.put("requirement", "需求");
        GLOSSARY.put("specification", "规范");
        GLOSSARY.put("documentation", "文档");
        GLOSSARY.put("comment", "注释");
        GLOSSARY.put("efficient", "高效的");
        GLOSSARY.put("optimal", "最优的");
        GLOSSARY.put("fast", "快速的");
        GLOSSARY.put("slow", "慢的");
        GLOSSARY.put("simple", "简单的");
        GLOSSARY.put("complex", "复杂的");
        GLOSSARY.put("easy", "容易的");
        GLOSSARY.put("difficult", "困难的");
        GLOSSARY.put("correct", "正确的");
        GLOSSARY.put("incorrect", "不正确的");
        GLOSSARY.put("valid", "有效的");
        GLOSSARY.put("invalid", "无效的");
        GLOSSARY.put("empty", "空的");
        GLOSSARY.put("full", "满的");
        GLOSSARY.put("sorted", "已排序的");
        GLOSSARY.put("unsorted", "未排序的");
        GLOSSARY.put("ascending", "升序的");
        GLOSSARY.put("descending", "降序的");
        GLOSSARY.put("positive", "正的");
        GLOSSARY.put("negative", "负的");
        GLOSSARY.put("even", "偶数的");
        GLOSSARY.put("odd", "奇数的");
        GLOSSARY.put("unique", "唯一的");
        GLOSSARY.put("duplicate", "重复的");
        GLOSSARY.put("null", "空值的");
        GLOSSARY.put("non-null", "非空的");
        GLOSSARY.put("test case", "测试用例");
        GLOSSARY.put("unit test", "单元测试");
        GLOSSARY.put("integration test", "集成测试");
        GLOSSARY.put("assertion", "断言");
        GLOSSARY.put("expected result", "期望结果");
        GLOSSARY.put("actual result", "实际结果");
        GLOSSARY.put("test coverage", "测试覆盖率");
        GLOSSARY.put("mock", "模拟");
        GLOSSARY.put("stub", "存根");
        GLOSSARY.put("fixture", "测试夹具");
        GLOSSARY.put("setup", "设置");
        GLOSSARY.put("teardown", "清理");
        
        // Common phrases
        GLOSSARY.put("worst case", "最坏情况");
        GLOSSARY.put("best case", "最好情况");
        GLOSSARY.put("average case", "平均情况");
        GLOSSARY.put("edge case", "边界情况");
        GLOSSARY.put("corner case", "特殊情况");
        GLOSSARY.put("base case", "基本情况");
        GLOSSARY.put("recursive case", "递归情况");
        GLOSSARY.put("input validation", "输入验证");
        GLOSSARY.put("error handling", "错误处理");
        GLOSSARY.put("null check", "空值检查");
        GLOSSARY.put("boundary condition", "边界条件");
        GLOSSARY.put("in-place", "原地");
        GLOSSARY.put("stable", "稳定的");
        GLOSSARY.put("unstable", "不稳定的");
        GLOSSARY.put("linear time", "线性时间");
        GLOSSARY.put("logarithmic time", "对数时间");
        GLOSSARY.put("quadratic time", "平方时间");
        GLOSSARY.put("constant space", "常数空间");
        GLOSSARY.put("linear space", "线性空间");
    }

    /**
 *
 * Translates English text to Simplified Chinese using the glossary.
 *
 * @param englishText the English text to translate
 * @return the translated text
 */
    private static String translateText(String englishText) {
        String translated = englishText;
        
        // Sort keys by length to handle longer phrases first
        GLOSSARY.entrySet().stream()
            .sorted((e1, e2) -> Integer.compare(e2.getKey().length(), e1.getKey().length()))
            .forEach(entry -> {
                String englishTerm = entry.getKey();
                String chineseTerm = entry.getValue();
                
                // Use word boundaries to avoid partial matches
                Pattern pattern = Pattern.compile("\\b" + Pattern.quote(englishTerm) + "\\b", Pattern.CASE_INSENSITIVE);
                Matcher matcher = pattern.matcher(translated);
                StringBuffer sb = new StringBuffer();
                
                while (matcher.find()) {
                    matcher.appendReplacement(sb, chineseTerm);
                }
                matcher.appendTail(sb);
                translated = sb.toString();
            });
        
        return translated;
    }

    /**
 *
 * Checks if a comment is already bilingual (contains Chinese characters).
 *
 * @param comment the comment text
 * @return true if the comment is already bilingual
 */
    private static boolean isAlreadyBilingual(String comment) {
        // Check for Chinese characters (Unicode range for CJK Unified Ideographs)
        return comment.matches(".*[\\u4e00-\\u9fff].*");
    }

    /**
 *
 * Processes a Javadoc comment to make it bilingual.
 *
 * @param javadoc the Javadoc comment content
 * @return the bilingual Javadoc
 */
    private static String processJavadoc(String javadoc) {
        if (isAlreadyBilingual(javadoc)) {
            return javadoc;
        }

        // Extract the content inside /**
 * ...
 */
        String content = javadoc.substring(2, javadoc.length() - 2).trim();
        
        // Split into lines and process
        String[] lines = content.split("\\n");
        StringBuilder result = new StringBuilder();
        result.append("/**
 * \n");
 *
 * for (String line : lines) {
 * String trimmed = line.trim();
 * if (trimmed.startsWith("*")) {
 * trimmed = trimmed.substring(1).trim();
 * }
 *
 * if (!trimmed.isEmpty()) {
 * // Add original English line
 * result.append(" * ").append(trimmed).append("\n");
 *
 * // Add Chinese translation
 * String translated = translateText(trimmed);
 * if (!translated.equals(trimmed)) {
 * result.append(" * ").append(translated).append("\n");
 * }
 * } else {
 * result.append(" *\n");
 * }
 * }
 *
 * result.append("
 */");
        return result.toString();
    }

    /**
 *
 * Processes a block comment to make it bilingual.
 *
 * @param blockComment the block comment content
 * @return the bilingual block comment
 */
    private static String processBlockComment(String blockComment) {
        if (isAlreadyBilingual(blockComment)) {
            return blockComment;
        }

        // Extract the content inside /*
 * * ... *
 */
        String content = blockComment.substring(1, blockComment.length() - 1).trim();
        
        // Split into lines and process
        String[] lines = content.split("\\n");
        StringBuilder result = new StringBuilder();
        result.append("/*
 * *\n");
 *
 * for (String line : lines) {
 * String trimmed = line.trim();
 * if (!trimmed.isEmpty()) {
 * // Add original English line
 * result.append(" * ").append(trimmed).append("\n");
 *
 * // Add Chinese translation
 * String translated = translateText(trimmed);
 * if (!translated.equals(trimmed)) {
 * result.append(" * ").append(translated).append("\n");
 * }
 * } else {
 * result.append(" *\n");
 * }
 * }
 *
 * result.append(" *
 */");
        return result.toString();
    }

    /**
 *
 * Processes a line comment to make it bilingual.
 *
 * @param lineComment the line comment content
 * @return the bilingual line comment
 */
    private static String processLineComment(String lineComment) {
        if (isAlreadyBilingual(lineComment)) {
            return lineComment;
        }

        String content = lineComment.substring(2).trim();
        String translated = translateText(content);
        
        if (!translated.equals(content)) {
            return "// " + content + " / " + translated;
        }
        
        return lineComment;
    }

    /**
 *
 * Processes a Java file to make all comments bilingual.
 *
 * @param filePath the path to the Java file
 * @throws IOException if an I/O error occurs
 */
    public static void processFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        String content = Files.readString(path, StandardCharsets.UTF_8);
        
        // Process Javadoc comments
        Matcher javadocMatcher = JAVADOC_PATTERN.matcher(content);
        StringBuffer result = new StringBuffer();
        
        while (javadocMatcher.find()) {
            String javadoc = javadocMatcher.group(0);
            String bilingualJavadoc = processJavadoc(javadoc);
            javadocMatcher.appendReplacement(result, Matcher.quoteReplacement(bilingualJavadoc));
        }
        javadocMatcher.appendTail(result);
        
        content = result.toString();
        
        // Process block comments (non-Javadoc)
        Matcher blockMatcher = BLOCK_COMMENT_PATTERN.matcher(content);
        result = new StringBuffer();
        
        while (blockMatcher.find()) {
            String blockComment = blockMatcher.group(0);
            // Skip if it's a Javadoc (already processed)
            if (!blockComment.startsWith("/**
 * ")) {
 * String bilingualBlock = processBlockComment(blockComment);
 * blockMatcher.appendReplacement(result, Matcher.quoteReplacement(bilingualBlock));
 * } else {
 * blockMatcher.appendReplacement(result, Matcher.quoteReplacement(blockComment));
 * }
 * }
 * blockMatcher.appendTail(result);
 *
 * content = result.toString();
 *
 * // Process line comments
 * Matcher lineMatcher = LINE_COMMENT_PATTERN.matcher(content);
 * result = new StringBuffer();
 *
 * while (lineMatcher.find()) {
 * String lineComment = lineMatcher.group(0);
 * String bilingualLine = processLineComment(lineComment);
 * lineMatcher.appendReplacement(result, Matcher.quoteReplacement(bilingualLine));
 * }
 * lineMatcher.appendTail(result);
 *
 * // Write the processed content back to the file
 * Files.writeString(path, result.toString(), StandardCharsets.UTF_8);
 * }
 *
 * /**
 * Processes all Java files in the specified directory recursively.
 *
 * @param directoryPath the directory path to process
 * @throws IOException if an I/O error occurs
 */
    public static void processDirectory(String directoryPath) throws IOException {
        File directory = new File(directoryPath);
        
        if (!directory.exists() || !directory.isDirectory()) {
            throw new IllegalArgumentException("Invalid directory: " + directoryPath);
        }
        
        processDirectoryRecursive(directory);
    }

    private static void processDirectoryRecursive(File directory) throws IOException {
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        
        for (File file : files) {
            if (file.isDirectory()) {
                processDirectoryRecursive(file);
            } else if (file.getName().endsWith(".java")) {
                System.out.println("Processing: " + file.getAbsolutePath());
                processFile(file.getAbsolutePath());
            }
        }
    }

    /**
 *
 * Main method to run the bilingualizer.
 *
 * @param args command line arguments
 */
    public static void main(String[] args) {
        try {
            String projectRoot = System.getProperty("user.dir");
            String mainSourcePath = projectRoot + "/src/main/java/com/thealgorithms";
            String testSourcePath = projectRoot + "/src/test/java/com/thealgorithms";
            
            System.out.println("Starting comment bilingualization...");
            System.out.println("Processing main source files...");
            processDirectory(mainSourcePath);
            
            System.out.println("Processing test source files...");
            processDirectory(testSourcePath);
            
            System.out.println("Comment bilingualization completed successfully!");
        } catch (Exception e) {
            System.err.println("Error during bilingualization: " + e.getMessage());
            e.printStackTrace();
        }
    }
}