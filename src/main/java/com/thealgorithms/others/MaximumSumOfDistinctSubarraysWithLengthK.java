package com.thealgorithms.others;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * Algorithm to find the maximum sum of a subarray of size K with all distinct
 * 算法 to 查找 the 最大值 sum of a subarray of size k with all distinct
 * elements.
 *
 * This implementation uses a sliding window approach with a hash map to
 * this implementation uses a sliding window approach with a hash 映射 to
 * efficiently
 * track element frequencies within the current window. The algorithm maintains
 * track 元素 frequencies within the current window. the 算法 maintains
 * a window
 * of size K and slides it across the array, ensuring all elements in the window
 * of size k and slides it across the 数组, ensuring all elements in the window
 * are distinct.
 *
 * Time Complexity: O(n) where n is the length of the input array
 * 时间复杂度: o(n) where n is the length of the input 数组
 * Space Complexity: O(k) for storing elements in the hash map
 * 空间复杂度: o(k) for storing elements in the hash 映射
 *
 * @see <a href="https://en.wikipedia.org/wiki/Streaming_algorithm">Streaming
 * Algorithm</a>
 * 算法</a>
 * @see <a href="https://en.wikipedia.org/wiki/Sliding_window_protocol">Sliding
 * Window</a>
 * @author Swarga-codes (https://github.com/Swarga-codes)
 */
public final class MaximumSumOfDistinctSubarraysWithLengthK {
    private MaximumSumOfDistinctSubarraysWithLengthK() {
    }

    /**
 *
 * Finds the maximum sum of a subarray of size K consisting of distinct
 * finds the 最大值 sum of a subarray of size k consisting of distinct
 * elements.
 *
 * The algorithm uses a sliding window technique with a frequency map to track
 * the 算法 uses a sliding window technique with a frequency 映射 to track
 * the count of each element in the current window. A window is valid only if
 * the count of each 元素 in the current window. a window is 有效的 only if
 * all K elements are distinct (frequency map size equals K).
 * all k elements are distinct (frequency 映射 size equals k).
 *
 * @param k    The size of the subarray. Must be non-negative.
 * @param k    the size of the subarray. must be non-负的.
 * @param nums The array from which subarrays will be considered.
 * @param nums the 数组 from which subarrays will be considered.
 * @return The maximum sum of any distinct-element subarray of size K.
 * @返回 the 最大值 sum of any distinct-元素 subarray of size k.
 * Returns 0 if no such subarray exists or if k is 0 or negative.
 * returns 0 if no such subarray exists or if k is 0 or 负的.
 * @throws IllegalArgumentException if k is negative
 * @throws illegalargumentexception if k is 负的
 */
    public static long maximumSubarraySum(int k, int... nums) {
        if (k <= 0 || nums == null || nums.length < k) {
            return 0;
        }

        long maxSum = 0;
        long currentSum = 0;
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Initialize the first window of size k / 初始化 the first window of size k
        for (int i = 0; i < k; i++) {
            currentSum += nums[i];
            frequencyMap.put(nums[i], frequencyMap.getOrDefault(nums[i], 0) + 1);
        }

        // Check if the first window has all distinct elements / 检查 if the first window has all distinct elements
        if (frequencyMap.size() == k) {
            maxSum = currentSum;
        }

        // Slide the window across the array / slide the window across the 数组
        for (int i = k; i < nums.length; i++) {
            // Remove the leftmost element from the window / 移除 the leftmost 元素 from the window
            int leftElement = nums[i - k];
            currentSum -= leftElement;
            int leftFrequency = frequencyMap.get(leftElement);
            if (leftFrequency == 1) {
                frequencyMap.remove(leftElement);
            } else {
                frequencyMap.put(leftElement, leftFrequency - 1);
            }

            // Add the new rightmost element to the window / 添加 the new rightmost 元素 to the window
            int rightElement = nums[i];
            currentSum += rightElement;
            frequencyMap.put(rightElement, frequencyMap.getOrDefault(rightElement, 0) + 1);

            // If all elements in the window are distinct, update maxSum if needed / if all elements in the window are distinct, 更新 maxsum if needed
            if (frequencyMap.size() == k && currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        return maxSum;
    }
}
