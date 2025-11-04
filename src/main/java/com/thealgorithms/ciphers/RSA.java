package com.thealgorithms.ciphers;

import java.math.BigInteger;
import java.security.SecureRandom;

/**
 *
 * RSA is an asymmetric cryptographic algorithm used for secure data encryption and decryption.
 * rsa is an asymmetric cryptographic 算法 used for secure data encryption and decryption.
 * It relies on a pair of keys: a public key (used for encryption) and a private key
 * it relies on a 键值对 of keys: a public 键 (used for encryption) and a private 键
 * (used for decryption). The algorithm is based on the difficulty of factoring large prime numbers.
 * (used for decryption). the 算法 is based on the difficulty of factoring large prime numbers.
 *
 * This implementation includes key generation, encryption, and decryption methods that can handle both
 * this implementation includes 键 generation, encryption, and decryption methods that can handle both
 * text-based messages and BigInteger inputs. For more details on RSA:
 * <a href="https://en.wikipedia.org/wiki/RSA_(cryptosystem)">RSA Cryptosystem - Wikipedia</a>.
 *
 * Example Usage:
 * <pre>
 * RSA rsa = new RSA(1024);
 * String encryptedMessage = rsa.encrypt("Hello RSA!");
 * 字符串 encryptedmessage = rsa.encrypt("hello rsa!");
 * String decryptedMessage = rsa.decrypt(encryptedMessage);
 * 字符串 decryptedmessage = rsa.decrypt(encryptedmessage);
 * System.out.println(decryptedMessage);  // Output: Hello RSA!
 * </pre>
 *
 * Note: The key size directly affects the security and performance of the RSA algorithm.
 * note: the 键 size directly affects the security and performance of the rsa 算法.
 * Larger keys are more secure but slower to compute.
 * larger keys are more secure but slower to 计算.
 *
 * @author Nguyen Duy Tiep
 * @version 23-Oct-17
 */
public class RSA {

    private BigInteger modulus;
    private BigInteger privateKey;
    private BigInteger publicKey;

    /**
 *
 *
 *
 * Constructor that generates RSA keys with the specified number of bits.
 *
 * @param bits The bit length of the keys to be generated. Common sizes include 512, 1024, 2048, etc.
 */
    public RSA(int bits) {
        generateKeys(bits);
    }

    /**
 *
 * Encrypts a text message using the RSA public key.
 * encrypts a text message using the rsa public 键.
 *
 * @param message The plaintext message to be encrypted.
 * @throws IllegalArgumentException If the message is empty.
 * @throws illegalargumentexception if the message is 空的.
 * @return The encrypted message represented as a String.
 * @返回 the encrypted message represented as a 字符串.
 */
    public synchronized String encrypt(String message) {
        if (message.isEmpty()) {
            throw new IllegalArgumentException("Message is empty");
        }
        return (new BigInteger(message.getBytes())).modPow(publicKey, modulus).toString();
    }

    /**
 *
 * Encrypts a BigInteger message using the RSA public key.
 * encrypts a biginteger message using the rsa public 键.
 *
 * @param message The plaintext message as a BigInteger.
 * @return The encrypted message as a BigInteger.
 * @返回 the encrypted message as a biginteger.
 */
    public synchronized BigInteger encrypt(BigInteger message) {
        return message.modPow(publicKey, modulus);
    }

    /**
 *
 * Decrypts an encrypted message (as String) using the RSA private key.
 * decrypts an encrypted message (as 字符串) using the rsa private 键.
 *
 * @param encryptedMessage The encrypted message to be decrypted, represented as a String.
 * @param encryptedmessage the encrypted message to be decrypted, represented as a 字符串.
 * @throws IllegalArgumentException If the message is empty.
 * @throws illegalargumentexception if the message is 空的.
 * @return The decrypted plaintext message as a String.
 * @返回 the decrypted plaintext message as a 字符串.
 */
    public synchronized String decrypt(String encryptedMessage) {
        if (encryptedMessage.isEmpty()) {
            throw new IllegalArgumentException("Message is empty");
        }
        return new String((new BigInteger(encryptedMessage)).modPow(privateKey, modulus).toByteArray());
    }

    /**
 *
 * Decrypts an encrypted BigInteger message using the RSA private key.
 * decrypts an encrypted biginteger message using the rsa private 键.
 *
 * @param encryptedMessage The encrypted message as a BigInteger.
 * @return The decrypted plaintext message as a BigInteger.
 * @返回 the decrypted plaintext message as a biginteger.
 */
    public synchronized BigInteger decrypt(BigInteger encryptedMessage) {
        return encryptedMessage.modPow(privateKey, modulus);
    }

    /**
 *
 * Generates a new RSA key pair (public and private keys) with the specified bit length.
 * generates a new rsa 键 键值对 (public and private keys) with the specified bit length.
 * Steps:
 * 1. Generate two large prime numbers p and q.
 * 1. 生成 two large prime numbers p and q.
 * 2. Compute the modulus n = p * q.
 * 2. 计算 the modulus n = p * q.
 * 3. Compute Euler's totient function: φ(n) = (p-1) * (q-1).
 * 3. 计算 euler's totient 函数: φ(n) = (p-1) * (q-1).
 * 4. Choose a public key e (starting from 3) that is coprime with φ(n).
 * 4. choose a public 键 e (starting from 3) that is coprime with φ(n).
 * 5. Compute the private key d as the modular inverse of e mod φ(n).
 * 5. 计算 the private 键 d as the modular inverse of e mod φ(n).
 * The public key is (e, n) and the private key is (d, n).
 * the public 键 is (e, n) and the private 键 is (d, n).
 *
 * @param bits The bit length of the keys to be generated.
 */
    public final synchronized void generateKeys(int bits) {
        SecureRandom random = new SecureRandom();
        BigInteger p = new BigInteger(bits / 2, 100, random);
        BigInteger q = new BigInteger(bits / 2, 100, random);
        modulus = p.multiply(q);

        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));

        publicKey = BigInteger.valueOf(3L);
        while (phi.gcd(publicKey).intValue() > 1) {
            publicKey = publicKey.add(BigInteger.TWO);
        }

        privateKey = publicKey.modInverse(phi);
    }
}
