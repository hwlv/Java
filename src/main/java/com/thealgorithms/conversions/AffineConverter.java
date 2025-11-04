package com.thealgorithms.conversions;

/**
 * A utility class to perform affine transformations of the form:
  * A utility 类 to perform affine 转换ations of the form:
 * y = slope * x + intercept.
  * 翻译：y = slope * x + intercept.
 *
 * This class supports inversion and composition of affine transformations.
  * This 类 supports in版本 and composition of affine 转换ations.
 * It is immutable, meaning each instance represents a fixed transformation.
  * It is immutable, meaning each instance represents a fixed 转换ation.
 */
public final class AffineConverter {
    private final double slope;
    private final double intercept;

    /**
     * Constructs an AffineConverter with the given slope and intercept.
      * 翻译：Constructs an AffineConverter with the given slope and intercept.
     *
     * @param inSlope The slope of the affine transformation.
     * @param inIntercept The intercept (constant term) of the affine transformation.
     * @throws IllegalArgumentException if either parameter is NaN.
     */
    public AffineConverter(final double inSlope, final double inIntercept) {
        if (Double.isNaN(inSlope) || Double.isNaN(inIntercept)) {
            throw new IllegalArgumentException("Slope and intercept must be valid numbers.");
        }
        slope = inSlope;
        intercept = inIntercept;
    }

    /**
     * Converts the given input value using the affine transformation:
      * Converts the given input value using the affine 转换ation:
     * result = slope * inValue + intercept.
      * 翻译：result = slope * inValue + intercept.
     *
     * @param inValue The input value to convert.
     * @return The transformed value.
     */
    public double convert(final double inValue) {
        return slope * inValue + intercept;
    }

    /**
     * Returns a new AffineConverter representing the inverse of the current transformation.
      * Returns a new AffineConverter representing the inverse of the current 转换ation.
     * The inverse of y = slope * x + intercept is x = (y - intercept) / slope.
      * 翻译：The inverse of y = slope * x + intercept is x = (y - intercept) / slope.
     *
     * @return A new AffineConverter representing the inverse transformation.
     * @throws AssertionError if the slope is zero, as the inverse would be undefined.
     */
    public AffineConverter invert() {
        assert slope != 0.0 : "Slope cannot be zero for inversion.";
        return new AffineConverter(1.0 / slope, -intercept / slope);
    }

    /**
     * Composes this affine transformation with another, returning a new AffineConverter.
      * Composes this affine 转换ation with another, 返回ing a new AffineConverter.
     * If this transformation is f(x) and the other is g(x), the result is f(g(x)).
      * If this 转换ation is f(x) and the other is g(x), the result is f(g(x)).
     *
     * @param other Another AffineConverter to compose with.
     * @return A new AffineConverter representing the composition of the two transformations.
     */
    public AffineConverter compose(final AffineConverter other) {
        double newSlope = slope * other.slope;
        double newIntercept = slope * other.intercept + intercept;
        return new AffineConverter(newSlope, newIntercept);
    }
}
