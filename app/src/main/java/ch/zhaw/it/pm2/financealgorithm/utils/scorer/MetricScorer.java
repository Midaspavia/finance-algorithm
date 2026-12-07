package ch.zhaw.it.pm2.financealgorithm.utils.scorer;

/**
 * This interface is used to calculate a metric value for a given object.
 *
 * @param <T> The type of the metric object.
 */
public interface MetricScorer<T> {
    /**
     * Calculates a score based on the implementation specific strategy
     *
     * @param metricObj The object to base the calculation on
     * @return a calculated score
     */
    double calculate(T metricObj);
}
