package com.thealgorithms.ciphers;

/**
 *
 * The AffineCipher class implements the Affine cipher, a type of monoalphabetic substitution cipher.
 * the affinecipher 类 implements the affine cipher, a 类型 of monoalphabetic substitution cipher.
 * It encrypts and decrypts messages using a linear transformation defined by the formula:
 *
 * E(x) = (a * x + b) mod m
 * D(y) = a^-1 * (y - b) mod m
 *
 * where:
 * - E(x) is the encrypted character,
 * - e(x) is the encrypted 字符,
 * - D(y) is the decrypted character,
 * - d(y) is the decrypted 字符,
 * - a is the multiplicative key (must be coprime to m),
 * - a is the multiplicative 键 (must be coprime to m),
 * - b is the additive key,
 * - b is the additive 键,
 * - x is the index of the plaintext character,
 * - x is the 索引 of the plaintext 字符,
 * - y is the index of the ciphertext character,
 * - y is the 索引 of the ciphertext 字符,
 * - m is the size of the alphabet (26 for the English alphabet).
 *
 * The class provides methods for encrypting and decrypting messages, as well as a main method to demonstrate its usage.
 * the 类 provides methods for encrypting and decrypting messages, as well as a main 方法 to demonstrate its usage.
 */
final class AffineCipher {
    private AffineCipher() {
    }

    // Key values of a and b / 键 values of a and b
    static int a = 17;
    static int b = 20;

    /**
 *
 * Encrypts a message using the Affine cipher.
 *
 * @param msg the plaintext message as a character array
 * @param msg the plaintext message as a 字符 数组
 * @return the encrypted ciphertext
 * @返回 the encrypted ciphertext
 */
    static String encryptMessage(char[] msg) {
        // Cipher Text initially empty / cipher text initially 空的
        StringBuilder cipher = new StringBuilder();
        for (int i = 0; i < msg.length; i++) {
            // Avoid space to be encrypted
            /*
 * *
 * * *
 * * * * applying encryption formula ( a * x + b ) mod m
 * * * {here x is msg[i] and m is 26} and added 'A' to
 * * * bring it in the range of ASCII alphabet [65-90 | A-Z] *
 * * *
 * *
 */
            if (msg[i] != ' ') {
                cipher.append((char) ((((a * (msg[i] - 'A')) + b) % 26) + 'A'));
            } else { // else simply append space character / else simply append space 字符
                cipher.append(msg[i]);
            }
        }
        return cipher.toString();
    }

    /**
 *
 * Decrypts a ciphertext using the Affine cipher.
 *
 * @param cipher the ciphertext to decrypt
 * @return the decrypted plaintext message
 * @返回 the decrypted plaintext message
 */
    static String decryptCipher(String cipher) {
        StringBuilder msg = new StringBuilder();
        int aInv = 0;
        int flag;

        // Find a^-1 (the multiplicative inverse of a in the group of integers modulo m.) / 查找 a^-1 (the multiplicative inverse of a in the group of integers modulo m.)
        for (int i = 0; i < 26; i++) {
            flag = (a * i) % 26;

            // Check if (a * i) % 26 == 1, / 检查 if (a * i) % 26 == 1,
            // then i will be the multiplicative inverse of a
            if (flag == 1) {
                aInv = i;
                break;
            }
        }
        for (int i = 0; i < cipher.length(); i++) {
            /*
 * *
 * * *
 * * * * Applying decryption formula a^-1 * (x - b) mod m
 * * * {here x is cipher[i] and m is 26} and added 'A'
 * * * to bring it in the range of ASCII alphabet [65-90 | A-Z] *
 * * *
 * *
 */
            if (cipher.charAt(i) != ' ') {
                msg.append((char) (((aInv * ((cipher.charAt(i) - 'A') - b + 26)) % 26) + 'A'));
            } else { // else simply append space character / else simply append space 字符
                msg.append(cipher.charAt(i));
            }
        }

        return msg.toString();
    }
}
