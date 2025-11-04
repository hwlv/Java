package com.thealgorithms.others;

import java.util.BitSet;

/**
 * Generates a crc32 checksum for a given string or byte array
  * Generates a crc32 checksum for a given 字符串 or byte 数组
 */
public final class CRC32 {
    private CRC32() {
    }

    public static void main(String[] args) {
        System.out.println(Integer.toHexString(crc32("Hello World")));
    }

    public static int crc32(String str) {
        return crc32(str.getBytes());
    }

    public static int crc32(byte[] data) {
        BitSet bitSet = BitSet.valueOf(data);
        int crc32 = 0xFFFFFFFF; // initial value // 翻译：initial value
        for (int i = 0; i < data.length * 8; i++) {
            if (((crc32 >>> 31) & 1) != (bitSet.get(i) ? 1 : 0)) {
                crc32 = (crc32 << 1) ^ 0x04C11DB7; // xor with polynomial // 翻译：xor with polynomial
            } else {
                crc32 = (crc32 << 1);
            }
        }
        crc32 = Integer.reverse(crc32); // result reflect // 翻译：result reflect
        return crc32 ^ 0xFFFFFFFF; // final xor value // 翻译：final xor value
    }
}
