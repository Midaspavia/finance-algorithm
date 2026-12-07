package ch.zhaw.it.pm2.financealgorithm.utils.scorer;

import java.util.Objects;
import java.util.function.Function;

/**
 * This class is used to calculate a metric value by accessing a sub-value of the metric object.
 *
 * @param <T> The type of the metric object.
 * @param <R> The type of the sub-value.
 */
public class AccessorScorer<T, R> implements MetricScorer<T> {
    private final Function<T, R> accessor;
    private final MetricScorer<R> delegate;

    /**
     * Creates a new instance of the AccessorScorer class.
     *
     * @param accessor The function to access the sub-value of the metric object.
     * @param delegate The scorer to calculate the metric value of the sub-value.
     */
    public AccessorScorer(Function<T, R> accessor, MetricScorer<R> delegate) {
        Objects.requireNonNull(accessor);
        Objects.requireNonNull(delegate);

        this.accessor = accessor;
        this.delegate = delegate;
    }

    /**
     * Calculates the score for an object of type T by first using the accessor to obtain a sub-value of type R,
     * and then delegating the scoring of this sub-value to the delegate scorer.
     *
     * @param metricObj The object of type T from which the score is calculated.
     * @return The calculated score as a double.
     * @throws NullPointerException if the accessor function returns a null value.
     */
    @Override
    public double calculate(T metricObj) {
        R subValue = Objects.requireNonNull(accessor.apply(metricObj));

        return delegate.calculate(subValue);
    }
}
