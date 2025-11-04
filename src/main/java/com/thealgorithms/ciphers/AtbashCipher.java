package com.thealgorithms.ciphers;

/**
 * The Atbash cipher is a classic substitution cipher that substitutes each letter
  * The Atbash cipher is a 类ic substitution cipher that substitutes each letter
 * with its opposite letter in the alphabet.
  * 翻译：with its opposite letter in the alphabet.
 *
 * For example:
  * 翻译：For example:
 * - 'A' becomes 'Z', 'B' becomes 'Y', 'C' becomes 'X', and so on.
  * 翻译：- 'A' becomes 'Z', 'B' becomes 'Y', 'C' becomes 'X', and so on.
 * - Similarly, 'a' becomes 'z', 'b' becomes 'y', and so on.
  * 翻译：- Similarly, 'a' becomes 'z', 'b' becomes 'y', and so on.
 *
 * The cipher works identically for both uppercase and lowercase letters.
  * 翻译：The cipher works identically for both uppercase and lowercase letters.
 * Non-alphabetical characters remain unchanged in the output.
  * 翻译：Non-alphabetical characters remain unchanged in the output.
 *
 * This cipher is symmetric, meaning that applying the cipher twice will return
  * This cipher is symmetric, meaning that applying the cipher twice will 返回
 * the original text. Therefore, the same function is used for both encryption and decryption.
  * the original text. Therefore, the same 函数 is used for both encryption and decryption.
 *
 * <p>Usage Example:</p>
 * <pre>
 * AtbashCipher cipher = new AtbashCipher("Hello World!");
  * 翻译：AtbashCipher cipher = new AtbashCipher("Hello World!");
 * String encrypted = cipher.convert(); // Output: "Svool Dliow!"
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
     * Constructor with a string parameter.
      * Constructor with a 字符串 参数eter.
     *
     * @param str The string to be converted using the Atbash cipher
     */
    public AtbashCipher(String str) {
        this.toConvert = str;
    }

    /**
     * Returns the current string set for conversion.
      * Returns the current 字符串 set for con版本.
     *
     * @return The string to be converted
     */
    public String getString() {
        return toConvert;
    }

    /**
     * Sets the string to be converted using the Atbash cipher.
      * Sets the 字符串 to be converted using the Atbash cipher.
     *
     * @param str The new string to convert
     */
    public void setString(String str) {
        this.toConvert = str;
    }

    /**
     * Checks if a character is uppercase.
      * 翻译：Checks if a character is uppercase.
     *
     * @param ch The character to check
     * @return {@code true} if the character is uppercase, {@code false} otherwise
     */
    private boolean isCapital(char ch) {
        return ch >= 'A' && ch <= 'Z';
    }

    /**
     * Checks if a character is lowercase.
      * 翻译：Checks if a character is lowercase.
     *
     * @param ch The character to check
     * @return {@code true} if the character is lowercase, {@code false} otherwise
     */
    private boolean isSmall(char ch) {
        return ch >= 'a' && ch <= 'z';
    }

    /**
     * Converts the input string using the Atbash cipher.
      * Converts the input 字符串 using the Atbash cipher.
     * Alphabetic characters are substituted with their opposite in the alphabet,
      * 翻译：Alphabetic characters are substituted with their opposite in the alphabet,
     * while non-alphabetic characters remain unchanged.
      * 翻译：while non-alphabetic characters remain unchanged.
     *
     * @return The converted string after applying the Atbash cipher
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
