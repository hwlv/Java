package com.thealgorithms.ciphers;

public final class MonoAlphabetic {

    private MonoAlphabetic() {
        throw new UnsupportedOperationException("Utility class");
    }

    // Encryption method / encryption 方法
    public static String encrypt(String data, String key) {
        if (!data.matches("[A-Z]+")) {
            throw new IllegalArgumentException("Input data contains invalid characters. Only uppercase A-Z are allowed.");
        }
        StringBuilder sb = new StringBuilder();

        // Encrypt each character / encrypt each 字符
        for (char c : data.toCharArray()) {
            int idx = charToPos(c); // Get the index of the character / 获取 the 索引 of the 字符
            sb.append(key.charAt(idx)); // Map to the corresponding character in the key / 映射 to the corresponding 字符 in the 键
        }
        return sb.toString();
    }

    // Decryption method / decryption 方法
    public static String decrypt(String data, String key) {
        StringBuilder sb = new StringBuilder();

        // Decrypt each character / decrypt each 字符
        for (char c : data.toCharArray()) {
            int idx = key.indexOf(c); // Find the index of the character in the key / 查找 the 索引 of the 字符 in the 键
            if (idx == -1) {
                throw new IllegalArgumentException("Input data contains invalid characters.");
            }
            sb.append(posToChar(idx)); // Convert the index back to the original character / convert the 索引 back to the original 字符
        }
        return sb.toString();
    }

    // Helper method: Convert a character to its position in the alphabet / 辅助 方法: convert a 字符 to its position in the alphabet
    private static int charToPos(char c) {
        return c - 'A'; // Subtract 'A' to get position (0 for A, 1 for B, etc.) / subtract 'a' to 获取 position (0 for a, 1 for b, etc.)
    }

    // Helper method: Convert a position in the alphabet to a character / 辅助 方法: convert a position in the alphabet to a 字符
    private static char posToChar(int pos) {
        return (char) (pos + 'A'); // Add 'A' to convert position back to character / 添加 'a' to convert position back to 字符
    }
}
