package ch.zhaw.it.pm2.financealgorithm.utils.scorer;

import java.util.List;

/**
 * This class is used to calculate the average of multiple metric scorers.
 *
 * @param <T> The type of the metric object.
 */
public class AverageScorer<T> implements MetricScorer<T> {
    private final List<MetricScorer<T>> scorers;

    /**
     * Creates a new instance of the AverageScorer class.
     *
     * @param scorers The list of scorers to calculate the average of.
     */
    public AverageScorer(List<MetricScorer<T>> scorers) {
        this.scorers = List.copyOf(scorers);
    }

    /**
     * Calculates the average score for an object of type T by calculating the score of each metric scorer
     * and then calculating the average of these scores.
     *
     * @param company The object of type T from which the score is calculated.
     * @return The calculated average score as a double.
     * @throws IllegalStateException if the average cannot be calculated.
     */
    @Override
    public double calculate(T company) {
        return scorers
            .stream()
            .mapToDouble(metricScorer -> metricScorer.calculate(company))
            .average()
            .orElseThrow(() -> new IllegalStateException("Failed to calculate average"));
    }
}
