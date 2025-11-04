package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.MatrixSearchAlgorithm;

/**
 * The search is for any array which is sorted row and column-wise too. For ex :
  * The search is for any 数组 which is sorted row and column-wise too. For ex :
 * {{10, 20, 30, 40},
  * 翻译：{{10, 20, 30, 40},
 *  {15, 25, 35, 45},
  * 翻译：{15, 25, 35, 45},
 *  {18, 28, 38, 48},
  * 翻译：{18, 28, 38, 48},
 *  {21, 31, 41, 51}}
  * 翻译：{21, 31, 41, 51}}
 *
 * This array is sorted in both row and column manner.
  * This 数组 is sorted in both row and column manner.
 * In this two pointers are taken, the first points to the 0th row and the second one points to end
  * 翻译：In this two pointers are taken, the first points to the 0th row and the second one points to end
 * column, and then the element corresponding to the pointers placed in the array is compared with
  * column, and then the element corresponding to the pointers placed in the 数组 is 比较d with
 * the target that either its equal, greater or smaller than the target. If the element is equal to
  * 翻译：the target that either its equal, greater or smaller than the target. If the element is equal to
 * the target, the co-ordinates of that element is returned i.e. an array of the two pointers will
  * the target, the co-ordinates of that element is 返回ed i.e. an 数组 of the two pointers will
 * be returned, else if the target is greater than corresponding element then the pointer pointing
  * be 返回ed, else if the target is greater than corresponding element then the pointer pointing
 * to the 0th row will be incremented by 1, else if the target is lesser than the corresponding
  * 翻译：to the 0th row will be incremented by 1, else if the target is lesser than the corresponding
 * element then the pointer pointing to the end column will be decremented by 1. And if the element
  * 翻译：element then the pointer pointing to the end column will be decremented by 1. And if the element
 * doesn't exist in the array, an array
  * doesn't exist in the 数组, an 数组
 * {-1, -1} will be returned.
  * {-1, -1} will be 返回ed.
 */
public class RowColumnWiseSorted2dArrayBinarySearch implements MatrixSearchAlgorithm {

    @Override
    public <T extends Comparable<T>> int[] find(T[][] matrix, T key) {
        return search(matrix, key);
    }

    public static <T extends Comparable<T>> int[] search(T[][] matrix, T target) {
        int rowPointer = 0; // The pointer at 0th row // 翻译：The pointer at 0th row
        int colPointer = matrix[0].length - 1; // The pointer at end column // 翻译：The pointer at end column

        while (rowPointer < matrix.length && colPointer >= 0) {
            int comp = target.compareTo(matrix[rowPointer][colPointer]);

            if (comp == 0) {
                return new int[] {rowPointer, colPointer};
            } else if (comp > 0) {
                rowPointer++; // Incrementing the row pointer if the target is greater // 翻译：Incrementing the row pointer if the target is greater
            } else {
                colPointer--; // Decrementing the column pointer if the target is lesser // 翻译：Decrementing the column pointer if the target is lesser
            }
        }
        return new int[] {-1, -1}; // The not found condition // 翻译：The not found condition
    }
}
