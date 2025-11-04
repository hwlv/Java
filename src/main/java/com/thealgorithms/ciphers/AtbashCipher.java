package com.thealgorithms.ciphers;

/**
 *
 * The Atbash cipher is a classic substitution cipher that substitutes each letter
 * with its opposite letter in the alphabet.
 *
 * For example:
 * - 'A' becomes 'Z', 'B' becomes 'Y', 'C' becomes 'X', and so on.
 * - Similarly, 'a' becomes 'z', 'b' becomes 'y', and so on.
 *
 * The cipher works identically for both uppercase and lowercase letters.
 * Non-alphabetical characters remain unchanged in the output.
 *
 * This cipher is symmetric, meaning that applying the cipher twice will return
 * this cipher is symmetric, meaning that applying the cipher twice will 返回
 * the original text. Therefore, the same function is used for both encryption and decryption.
 * the original text. therefore, the same 函数 is used for both encryption and decryption.
 *
 * <p>Usage Example:</p>
 * <pre>
 * AtbashCipher cipher = new AtbashCipher("Hello World!");
 * String encrypted = cipher.convert(); // Output: "Svool Dliow!"
 * 字符串 encrypted = cipher.convert(); // output: "svool dliow!"
 * </pre>
 *
 * @author <a href="https://github.com/Krounosity">Krounosity</a>
 * @see <a href="https://en.wikipedia.org/wiki/Atbash">Atbash Cipher (Wikipedia)</a>
 */
public class AtbashCipher {

    private String toConvert;

    public AtbashCipher() {
    }

    /**
 *
 * Constructor with a string parameter.
 * constructor with a 字符串 参数.
 *
 * @param str The string to be converted using the Atbash cipher
 * @param str the 字符串 to be converted using the atbash cipher
 */
    public AtbashCipher(String str) {
        this.toConvert = str;
    }

    /**
 *
 * Returns the current string set for conversion.
 * returns the current 字符串 设置 for conversion.
 *
 * @return The string to be converted
 * @返回 the 字符串 to be converted
 */
    public String getString() {
        return toConvert;
    }

    /**
 *
 * Sets the string to be converted using the Atbash cipher.
 * sets the 字符串 to be converted using the atbash cipher.
 *
 * @param str The new string to convert
 * @param str the new 字符串 to convert
 */
    public void setString(String str) {
        this.toConvert = str;
    }

    /**
 *
 * Checks if a character is uppercase.
 * checks if a 字符 is uppercase.
 *
 * @param ch The character to check
 * @param ch the 字符 to 检查
 * @return {@code true} if the character is uppercase, {@code false} otherwise
 * @返回 {@code true} if the 字符 is uppercase, {@code false} otherwise
 */
    private boolean isCapital(char ch) {
        return ch >= 'A' && ch <= 'Z';
    }

    /**
 *
 * Checks if a character is lowercase.
 * checks if a 字符 is lowercase.
 *
 * @param ch The character to check
 * @param ch the 字符 to 检查
 * @return {@code true} if the character is lowercase, {@code false} otherwise
 * @返回 {@code true} if the 字符 is lowercase, {@code false} otherwise
 */
    private boolean isSmall(char ch) {
        return ch >= 'a' && ch <= 'z';
    }

    /**
 *
 * Converts the input string using the Atbash cipher.
 * converts the input 字符串 using the atbash cipher.
 * Alphabetic characters are substituted with their opposite in the alphabet,
 * while non-alphabetic characters remain unchanged.
 *
 * @return The converted string after applying the Atbash cipher
 * @返回 the converted 字符串 after applying the atbash cipher
 */
    public String convert() {
        StringBuilder convertedString = new StringBuilder();

        for (char ch : toConvert.toCharArray()) {
            if (isSmall(ch)) {
                convertedString.append((char) ('z' - (ch - 'a')));
            } else if (isCapital(ch)) {
                convertedString.append((char) ('Z' - (ch - 'A')));
            } else {
                convertedString.append(ch);
            }
        }
        return convertedString.toString();
    }
}
