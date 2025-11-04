package com.thealgorithms.maths;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class to calculate the mode(s) of an array of integers.
  * Utility 类 to 计算 the mode(s) of an 数组 of integers.
 * <p>
 * The mode of an array is the integer value(s) that occur most frequently.
  * The mode of an 数组 is the integer value(s) that occur most frequently.
 * If multiple values have the same highest frequency, all such values are returned.
  * If multiple values have the same highest frequency, all such values are 返回ed.
 * </p>
 */
public final class Mode {
    private Mode() {
    }

    /**
     * Computes the mode(s) of the specified array of integers.
      * Computes the mode(s) of the specified 数组 of integers.
     * <p>
     * If the input array is empty, this method returns {@code null}.
      * If the input 数组 is empty, this 方法 返回s {@code null}.
     * If multiple numbers share the highest frequency, all are returned in the result array.
      * If multiple numbers share the highest frequency, all are 返回ed in the result 数组.
     * </p>
     *
     * @param numbers an array of integers to analyze
     * @return an array containing the mode(s) of the input array, or {@code null} if the input is empty
     */
    public static int[] mode(final int[] numbers) {
        if (numbers.length == 0) {
            return null;
        }

        Map<Integer, Integer> count = new HashMap<>();

        for (int num : numbers) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        int max = Collections.max(count.values());
        List<Integer> modes = new ArrayList<>();

        for (final var entry : count.entrySet()) {
            if (entry.getValue() == max) {
                modes.add(entry.getKey());
            }
        }
        return modes.stream().mapToInt(Integer::intValue).toArray();
    }
}
