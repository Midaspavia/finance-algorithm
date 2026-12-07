package ch.zhaw.it.pm2.financealgorithm.utils.scorer;

import java.util.Objects;
import java.util.function.Function;

/**
 * This class is used to calculate a metric value by normalizing a range of values.
 *
 * @param <T> The type of the metric object.
 */
public class RangeScorer<T> implements MetricScorer<T> {
    private static final double MIN_OUTPUT = 0;
    private static final double MAX_OUTPUT = 1;

    private final double minValue;
    private final double maxValue;
    private final Direction direction;
    private final Function<T, Double> accessor;

    /**
     * Constructs a RangeScorer with specified minimum and maximum values, and an accessor function.
     * The direction is assumed to be 'HIGHER_IS_BETTER' by default.
     *
     * @param minValue The minimum value of the range.
     * @param maxValue The maximum value of the range.
     * @param accessor A function to extract the numeric value from the object.
     * @throws IllegalArgumentException If the minValue and maxValue are the same, as this would result in a zero range width.
     */
    public RangeScorer(double minValue, double maxValue, Function<T, Double> accessor) {
        this(minValue, maxValue, Direction.HIGHER_IS_BETTER, accessor);
    }

    /**
     * Constructs a RangeScorer with specified minimum and maximum values, direction for scoring, and an accessor function.
     *
     * @param minValue The minimum value of the range.
     * @param maxValue The maximum value of the range.
     * @param direction The scoring direction, indicating whether higher or lower values are considered better.
     * @param accessor A function to extract the numeric value from the object.
     * @throws IllegalArgumentException If the minValue and maxValue are the same, indicating a zero range width.
     */
    public RangeScorer(double minValue, double maxValue, Direction direction, Function<T, Double> accessor) {
        if (minValue == maxValue) throw new IllegalArgumentException("Input range cannot have a difference of zero");
        Objects.requireNonNull(direction);
        Objects.requireNonNull(accessor);

        this.minValue = minValue;
        this.maxValue = maxValue;
        this.direction = direction;
        this.accessor = accessor;
    }

    /**
     * Calculates the score for an object of type T by normalizing the value of the metric object
     * and then scaling it to the output range.
     *
     * @param company The object of type T from which the score is calculated.
     * @return The calculated score as a double.
     * @throws NullPointerException if the accessor function returns a null value.
     */
    @Override
    public double calculate(T company) {
        double value = Objects.requireNonNull(accessor.apply(company));

        double normalizedValue = (value - minValue) / (maxValue - minValue);
        double result = Math.clamp(MIN_OUTPUT + normalizedValue * (MAX_OUTPUT - MIN_OUTPUT), MIN_OUTPUT, MAX_OUTPUT);

        return switch (direction) {
            case LOWER_IS_BETTER -> MAX_OUTPUT - result;
            case HIGHER_IS_BETTER -> result;
        };
    }

    /**
     * Enumeration defining the possible directions for scoring:
     * - HIGHER_IS_BETTER: Higher values result in higher scores.
     * - LOWER_IS_BETTER: Lower values result in higher scores.
     */
    public enum Direction {
        /**
         * Indicates that for the KPI, higher values should be treated as better
         */
        HIGHER_IS_BETTER,
        /**
         * Indicates that for the KPI, lower values should be treated as better
         */
        LOWER_IS_BETTER
    }
}
