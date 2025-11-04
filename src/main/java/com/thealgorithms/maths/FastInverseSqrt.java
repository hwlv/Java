package com.thealgorithms.maths;

/**
 * @author <a href="https://github.com/siddhant2002">Siddhant Swarup Mallick</a>
 * Program description - To find out the inverse square root of the given number
  * 翻译：Program description - To find out the inverse square root of the given number
 * <a href="https://en.wikipedia.org/wiki/Fast_inverse_square_root">Wikipedia</a>
 */
public final class FastInverseSqrt {
    private FastInverseSqrt() {
    }
    /**
     * Returns the inverse square root of the given number upto 6 - 8 decimal places.
      * 翻译：Returns the inverse square root of the given number upto 6 - 8 decimal places.
     * calculates the inverse square root of the given number and returns true if calculated answer
      * 计算s the inverse square root of the given number and 返回s true if 计算d answer
     * matches with given answer else returns false
      * matches with given answer else 返回s false
     *
     * OUTPUT :
      * 翻译：OUTPUT :
     * Input - number = 4522
      * 翻译：Input - number = 4522
     * Output: it calculates the inverse squareroot of a number and returns true with it matches the
      * Output: it 计算s the inverse squareroot of a number and 返回s true with it matches the
     * given answer else returns false. 1st approach Time Complexity : O(1) Auxiliary Space Complexity :
      * given answer else 返回s false. 1st approach Time Complexity : O(1) Auxiliary Space Complexity :
     * O(1) Input - number = 4522 Output: it calculates the inverse squareroot of a number and returns
      * O(1) Input - number = 4522 Output: it 计算s the inverse squareroot of a number and 返回s
     * true with it matches the given answer else returns false. 2nd approach Time Complexity : O(1)
      * true with it matches the given answer else 返回s false. 2nd approach Time Complexity : O(1)
     * Auxiliary Space Complexity : O(1)
      * 翻译：Auxiliary Space Complexity : O(1)
     */
    public static boolean inverseSqrt(float number) {
        float x = number;
        float xhalf = 0.5f * x;
        int i = Float.floatToIntBits(x);
        i = 0x5f3759df - (i >> 1);
        x = Float.intBitsToFloat(i);
        x = x * (1.5f - xhalf * x * x);
        return x == ((float) 1 / (float) Math.sqrt(number));
    }

    /**
     * Returns the inverse square root of the given number upto 14 - 16 decimal places.
      * 翻译：Returns the inverse square root of the given number upto 14 - 16 decimal places.
     * calculates the inverse square root of the given number and returns true if calculated answer
      * 计算s the inverse square root of the given number and 返回s true if 计算d answer
     * matches with given answer else returns false
      * matches with given answer else 返回s false
     */
    public static boolean inverseSqrt(double number) {
        double x = number;
        double xhalf = 0.5d * x;
        long i = Double.doubleToLongBits(x);
        i = 0x5fe6ec85e7de30daL - (i >> 1);
        x = Double.longBitsToDouble(i);
        for (int it = 0; it < 4; it++) {
            x = x * (1.5d - xhalf * x * x);
        }
        x *= number;
        return x == 1 / Math.sqrt(number);
    }
}
