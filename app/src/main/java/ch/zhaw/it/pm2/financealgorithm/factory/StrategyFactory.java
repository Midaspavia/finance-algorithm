package ch.zhaw.it.pm2.financealgorithm.factory;

import ch.zhaw.it.pm2.financealgorithm.dto.CompanyKPIs;
import ch.zhaw.it.pm2.financealgorithm.dto.CompanyRatios;
import ch.zhaw.it.pm2.financealgorithm.dto.GrowthKPIs;
import ch.zhaw.it.pm2.financealgorithm.dto.KPICollection;
import ch.zhaw.it.pm2.financealgorithm.config.ScorerConfig;
import ch.zhaw.it.pm2.financealgorithm.config.StrategyConfig;
import ch.zhaw.it.pm2.financealgorithm.utils.scorer.AccessorScorer;
import ch.zhaw.it.pm2.financealgorithm.utils.scorer.AverageScorer;
import ch.zhaw.it.pm2.financealgorithm.utils.scorer.MetricScorer;
import ch.zhaw.it.pm2.financealgorithm.utils.scorer.RangeScorer;
import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/**
 * This factory class is responsible for loading and configuring scoring strategies based on a JSON configuration.
 * It reads a configuration file, parses it, and dynamically creates scoring metrics for evaluating various aspects of
 * financial performance encapsulated by KPICollection.
 */
public class StrategyFactory {
    private static final Gson gson = new Gson();

    /**
     * Loads scoring strategies from a JSON configuration file.
     * @param configFile The path to the JSON configuration file.
     * @return A StrategyContainer containing configured scoring strategies.
     */
    public static StrategyContainer loadFromConfig(String configFile) {
        InputStream resourceStream = Objects.requireNonNull(StrategyFactory.class.getResourceAsStream(configFile));
        StrategyConfig scorerConfig = gson.fromJson(new InputStreamReader(resourceStream), StrategyConfig.class);

        return createStrategyContainerFromConfig(scorerConfig);
    }

    /**
     * Constructs a {@link StrategyContainer} from the provided {@link StrategyConfig}.
     * This method initializes each scoring component (profitability, stability, growth, valuation) using the respective configurations.
     *
     * @param strategy The {@link StrategyConfig} object containing configurations for different financial scoring strategies.
     * @return A {@link StrategyContainer} with configured scoring strategies for each aspect of financial performance.
     */
    private static StrategyContainer createStrategyContainerFromConfig(StrategyConfig strategy) {
        return new StrategyContainer(
            createAverageScorer(strategy.profitability()),
            createAverageScorer(strategy.stability()),
            createAverageScorer(strategy.growth()),
            createAverageScorer(strategy.valuation())
        );
    }

    /**
     * Creates an {@link AverageScorer} for the provided configuration of scorers.
     * This method aggregates multiple scorers into one average scorer based on the configurations provided.
     *
     * @param scorerConfig A list of {@link ScorerConfig} which defines individual metrics for the average scorer.
     * @return An {@link AverageScorer} which computes an average score from multiple individual scorers.
     */
    private static AverageScorer<KPICollection> createAverageScorer(List<ScorerConfig> scorerConfig) {
        return new AverageScorer<>(scorerConfig.stream().map(StrategyFactory::createAccessorScorer).toList());
    }

    /**
     * Creates a {@link MetricScorer} based on the specified {@link ScorerConfig}.
     * This scorer is generated dynamically depending on the 'object' specified in the configuration.
     *
     * @param config The {@link ScorerConfig} specifying the details of the scorer, including the target object and its range.
     * @return A {@link MetricScorer} that evaluates a specific attribute of a {@link KPICollection}.
     */
    private static MetricScorer<KPICollection> createAccessorScorer(ScorerConfig config) {
        return switch (config.object()) {
            case "companyKPIs" -> new AccessorScorer<>(KPICollection::companyKPIs, createCompanyKPIRangeScorer(config));
            case "companyRatios" ->
                new AccessorScorer<>(KPICollection::companyRatios, createCompanyRatioRangeScorer(config));
            case "growthKPIs" ->
                new AccessorScorer<>(KPICollection::growthKPIs, createCompanyGrowthRangeScorer(config));
            default -> throw new IllegalArgumentException("Unexpected accessor: " + config.object());
        };
    }

    /**
     * Constructs a {@link RangeScorer} for {@link CompanyKPIs} based on the provided {@link ScorerConfig}.
     * It uses reflection to find and invoke the specified method on {@link CompanyKPIs}.
     *
     * @param config The {@link ScorerConfig} containing the method name, minimum and maximum value, and direction of scoring.
     * @return A {@link MetricScorer} that evaluates a specific financial KPI from {@link CompanyKPIs}.
     */
    private static MetricScorer<CompanyKPIs> createCompanyKPIRangeScorer(ScorerConfig config) {
        Function<CompanyKPIs, Double> function = parseFunction(CompanyKPIs.class, config.value());
        return new RangeScorer<>(
            config.min(),
            config.max(),
            RangeScorer.Direction.valueOf(config.direction()),
            function);
    }

    /**
     * Constructs a {@link RangeScorer} for {@link CompanyRatios} similar to {@link #createCompanyKPIRangeScorer(ScorerConfig)}.
     * @param config The configuration for creating the scorer.
     * @return A {@link MetricScorer} tailored for evaluating company ratios.
     */
    private static MetricScorer<CompanyRatios> createCompanyRatioRangeScorer(ScorerConfig config) {
        Function<CompanyRatios, Double> function = parseFunction(CompanyRatios.class, config.value());
        return new RangeScorer<>(
            config.min(),
            config.max(),
            RangeScorer.Direction.valueOf(config.direction()),
            function);
    }

    /**
     * Constructs a {@link RangeScorer} for {@link GrowthKPIs} using a methodology similar to {@link #createCompanyKPIRangeScorer(ScorerConfig)}.
     * @param config The configuration which includes the necessary details to create the scorer.
     * @return A {@link MetricScorer} for evaluating growth KPIs.
     */
    private static MetricScorer<GrowthKPIs> createCompanyGrowthRangeScorer(ScorerConfig config) {
        Function<GrowthKPIs, Double> function = parseFunction(GrowthKPIs.class, config.value());
        return new RangeScorer<>(
            config.min(),
            config.max(),
            RangeScorer.Direction.valueOf(config.direction()),
            function);
    }

    /**
     * Parses a function method from a class based on a string method name and ensures the return type is suitable for scoring.
     *
     * @param tClass The class type from which the method is to be accessed.
     * @param function The string name of the method.
     * @return A function that wraps the method invocation, converting its result to {@link Double}.
     */
    private static <T> Function<T, Double> parseFunction(Class<T> tClass, String function) {
        Method method;
        try {
            method = tClass.getMethod(function);
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Method %s does not exist on class %s".formatted(
                function,
                tClass.getName()), e);
        }

        Class<?> returnType = method.getReturnType();
        if (!returnType.equals(double.class) && !returnType.equals(Double.class)) {
            throw new IllegalStateException("Can't cast type returned from method %s on class %s to double".formatted(
                function,
                tClass.getName()));
        }

        return t -> {
            try {
                return (Double) method.invoke(t);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new IllegalStateException("Failed to execute method " + function, e);
            }
        };
    }

    /**
     * Encapsulates configured scoring strategies for evaluating different aspects of financial performance.
     * Each scorer in the container is dedicated to assessing one dimension of the KPICollection, like profitability or stability.
     *
     * @param profitability holds the scoring strategy to evaluate profitability
     * @param stability holds the scoring strategy to evaluate stability
     * @param growth holds the scoring strategy to evaluate growth
     * @param valuation holds the scoring strategy to evaluate valuation
     */
    public record StrategyContainer(
        MetricScorer<KPICollection> profitability,
        MetricScorer<KPICollection> stability,
        MetricScorer<KPICollection> growth,
        MetricScorer<KPICollection> valuation
    ) {
    }
}
