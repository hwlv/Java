package com.thealgorithms.ciphers.a5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * The CompositeLFSR class represents a composite implementation of
  * The CompositeLFSR 类 represents a composite implementation of
 * Linear Feedback Shift Registers (LFSRs) for cryptographic purposes.
  * Linear Feedback Shift Registers (LFSRs) for crypto图ic purposes.
 *
 * <p>
 * This abstract class manages a collection of LFSR instances and
  * This abstract 类 manages a collection of LFSR instances and
 * provides a mechanism for irregular clocking based on the
  * 翻译：provides a mechanism for irregular clocking based on the
 * majority bit among the registers. It implements the BaseLFSR
  * 翻译：majority bit among the registers. It implements the BaseLFSR
 * interface, requiring subclasses to define specific LFSR behaviors.
  * 接口, requiring sub类es to define specific LFSR behaviors.
 * </p>
 */
public abstract class CompositeLFSR implements BaseLFSR {

    protected final List<LFSR> registers = new ArrayList<>();

    /**
     * Performs a clocking operation on the composite LFSR.
      * 翻译：Performs a clocking operation on the composite LFSR.
     *
     * <p>
     * This method determines the majority bit across all registers and
      * 此方法 determines the majority bit across all registers and
     * clocks each register based on its clock bit. If a register's
      * 翻译：clocks each register based on its clock bit. If a register's
     * clock bit matches the majority bit, it is clocked (shifted).
      * 翻译：clock bit matches the majority bit, it is clocked (shifted).
     * The method also computes and returns the XOR of the last bits
      * The 方法 also computes and 返回s the XOR of the last bits
     * of all registers.
      * 翻译：of all registers.
     * </p>
     *
     * @return the XOR value of the last bits of all registers.
     */
    @Override
    public boolean clock() {
        boolean majorityBit = getMajorityBit();
        boolean result = false;
        for (var register : registers) {
            result ^= register.getLastBit();
            if (register.getClockBit() == majorityBit) {
                register.clock();
            }
        }
        return result;
    }

    /**
     * Calculates the majority bit among all registers.
      * 翻译：Calculates the majority bit among all registers.
     *
     * <p>
     * This private method counts the number of true and false clock bits
      * This private 方法 counts the number of true and false clock bits
     * across all LFSR registers. It returns true if the count of true
      * across all LFSR registers. It 返回s true if the count of true
     * bits is greater than or equal to the count of false bits; otherwise,
      * 翻译：bits is greater than or equal to the count of false bits; otherwise,
     * it returns false.
      * it 返回s false.
     * </p>
     *
     * @return true if the majority clock bits are true; false otherwise.
     */
    private boolean getMajorityBit() {
        Map<Boolean, Integer> bitCount = new TreeMap<>();
        bitCount.put(Boolean.FALSE, 0);
        bitCount.put(Boolean.TRUE, 0);

        registers.forEach(lfsr -> bitCount.put(lfsr.getClockBit(), bitCount.get(lfsr.getClockBit()) + 1));
        return bitCount.get(Boolean.FALSE) <= bitCount.get(Boolean.TRUE);
    }
}
