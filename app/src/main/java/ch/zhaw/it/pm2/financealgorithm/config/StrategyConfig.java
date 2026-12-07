package ch.zhaw.it.pm2.financealgorithm.config;

import java.util.List;

/**
 * The StrategyConfig class represents the configuration of a strategy.
 *
 * @param profitability {@link ScorerConfig} for how profitability should be calculated
 * @param stability {@link ScorerConfig} for how stability should be calculated
 * @param growth {@link ScorerConfig} for how growth should be calculated
 * @param valuation {@link ScorerConfig} for how valuation should be calculated
 */
public record StrategyConfig(
    List<ScorerConfig> profitability,
    List<ScorerConfig> stability,
    List<ScorerConfig> growth,
    List<ScorerConfig> valuation
) {
}
