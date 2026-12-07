package ch.zhaw.it.pm2.financealgorithm.strategy;

import ch.zhaw.it.pm2.financealgorithm.dto.KPICollection;
import ch.zhaw.it.pm2.financealgorithm.dto.Recommendation;
import ch.zhaw.it.pm2.financealgorithm.dto.StrategyResult;
import ch.zhaw.it.pm2.financealgorithm.factory.StrategyFactory;

import java.util.Arrays;


/**
 * This class represents the main strategy for the finance algorithm.
 * It calculates the profitability, stability, growth, and valuation scores based on the given KPIs.
 * The scores are then used to calculate a recommendation.
 */
public class MainStrategy implements AlgorithmStrategy {
    private static final int SCALE_RESULT_FACTOR = 10;

    /**
     * Threshold for {@link Recommendation#STRONG_BUY} recommendation. Lower will be treated as {@link Recommendation#BUY}
     */
    public static final double RECOMMENDATION_MIN_STRONG_BUY = 0.8;
    /**
     * Threshold for {@link Recommendation#BUY} recommendation. Lower will be treated as {@link Recommendation#HOLD}
     */
    public static final double RECOMMENDATION_MIN_BUY = 0.6;
    /**
     * Threshold for {@link Recommendation#HOLD} recommendation. Lower will be treated as {@link Recommendation#SELL}
     */
    public static final double RECOMMENDATION_MIN_HOLD = 0.4;
    /**
     * Threshold for {@link Recommendation#SELL} recommendation. Lower will be treated as {@link Recommendation#STRONG_SELL}
     */
    public static final double RECOMMENDATION_MIN_SELL = 0.2;

    private final StrategyFactory.StrategyContainer strategyContainer;

    /**
     * Initializes the main strategy by loading the strategies from the configuration file.
     */
    public MainStrategy() {
        strategyContainer = StrategyFactory.loadFromConfig("/mainstrategy-config.json");
    }

    /**
     * Calculates the average of the given values.
     *
     * @param values The values to calculate the average from.
     * @return The average of the given values.
     */
    public static double average(double... values) {
        return Arrays.stream(values).average().orElseThrow();
    }

    /**
     * Calculates the results for the given KPIs.
     *
     * @param kpis The KPIs to calculate the results from.
     * @return The calculated results.
     */
    public StrategyResult calculateResults(KPICollection kpis) {
        double profitabilityScore = calculateProfitability(kpis);
        double stabilityScore = calculateStability(kpis);
        double growthScore = calculateGrowth(kpis);
        double valuationScore = calculateValuation(kpis);
        Recommendation recommendation = calculateRecommendation(
            profitabilityScore,
            stabilityScore,
            growthScore,
            valuationScore);

        return new StrategyResult(
            recommendation,
            (int) Math.round(profitabilityScore * SCALE_RESULT_FACTOR),
            (int) Math.round(stabilityScore * SCALE_RESULT_FACTOR),
            (int) Math.round(growthScore * SCALE_RESULT_FACTOR),
            (int) Math.round(valuationScore * SCALE_RESULT_FACTOR));
    }

    private double calculateProfitability(KPICollection kpis) {
        return strategyContainer.profitability().calculate(kpis);
    }

    private double calculateStability(KPICollection kpis) {
        return strategyContainer.stability().calculate(kpis);
    }

    private double calculateGrowth(KPICollection kpis) {
        return strategyContainer.growth().calculate(kpis);
    }

    private double calculateValuation(KPICollection kpis) {
        return strategyContainer.valuation().calculate(kpis);
    }


    /**
     * Determines the stock recommendation based on the overall score derived from averaging individual category scores.
     *
     * @param profitabilityScore Score for profitability.
     * @param stabilityScore Score for stability.
     * @param growthScore Score for growth.
     * @param valuationScore Score for valuation.
     * @return The stock recommendation.
     */
    private Recommendation calculateRecommendation(double profitabilityScore, double stabilityScore, double growthScore, double valuationScore) {
        double overallScore = average(profitabilityScore, stabilityScore, growthScore, valuationScore);

        if (overallScore > RECOMMENDATION_MIN_STRONG_BUY) {
            return Recommendation.STRONG_BUY;
        } else if (overallScore > RECOMMENDATION_MIN_BUY) {
            return Recommendation.BUY;
        } else if (overallScore > RECOMMENDATION_MIN_HOLD) {
            return Recommendation.HOLD;
        } else if (overallScore > RECOMMENDATION_MIN_SELL) {
            return Recommendation.SELL;
        } else {
            return Recommendation.STRONG_SELL;
        }
    }
}
