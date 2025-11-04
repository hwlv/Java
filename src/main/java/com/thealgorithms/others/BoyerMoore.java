package com.thealgorithms.others;
import java.util.Optional;

/**
 * Utility class implementing Boyer-Moore's Voting Algorithm to find the majority element
  * Utility 类 implementing Boyer-Moore's Voting Algorithm to find the majority element
 * in an array. The majority element is defined as the element that appears more than n/2 times
  * in an 数组. The majority element is defined as the element that appears more than n/2 times
 * in the array, where n is the length of the array.
  * in the 数组, where n is the length of the 数组.
 *
 * For more information on the algorithm, refer to:
  * For more information on the 算法, refer to:
 * https://en.wikipedia.org/wiki/Boyer%E2%80%93Moore_majority_vote_algorithm
 */
public final class BoyerMoore {
    private BoyerMoore() {
    }

    /**
     * Finds the majority element in the given array if it exists.
      * Finds the majority element in the given 数组 if it exists.
     *
     * @param array the input array
     * @return an Optional containing the majority element if it exists, otherwise an empty Optional
     */
    public static Optional<Integer> findMajorityElement(int[] array) {
        if (array == null || array.length == 0) {
            return Optional.empty();
        }

        int candidate = findCandidate(array);
        int count = countOccurrences(candidate, array);

        if (isMajority(count, array.length)) {
            return Optional.of(candidate);
        }
        return Optional.empty();
    }

    /**
     * Identifies the potential majority candidate using Boyer-Moore's Voting Algorithm.
      * 翻译：Identifies the potential majority candidate using Boyer-Moore's Voting Algorithm.
     *
     * @param array the input array
     * @return the candidate for the majority element
     */
    private static int findCandidate(final int[] array) {
        int count = 0;
        int candidate = -1;
        for (int value : array) {
            if (count == 0) {
                candidate = value;
            }
            count += (value == candidate) ? 1 : -1;
        }
        return candidate;
    }

    /**
     * Counts the occurrences of the candidate element in the array.
      * Counts the occurrences of the candidate element in the 数组.
     *
     * @param candidate the candidate element
     * @param array the input array
     * @return the number of times the candidate appears in the array
     */
    private static int countOccurrences(final int candidate, final int[] array) {
        int count = 0;
        for (int value : array) {
            if (value == candidate) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determines if the count of the candidate element is more than n/2, where n is the length of the array.
      * Determines if the count of the candidate element is more than n/2, where n is the length of the 数组.
     *
     * @param count the number of occurrences of the candidate
     * @param totalCount the total number of elements in the array
     * @return true if the candidate is the majority element, false otherwise
     */
    private static boolean isMajority(int count, int totalCount) {
        return 2 * count > totalCount;
    }
}
