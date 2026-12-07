package ch.zhaw.it.pm2.financealgorithm.config;

/**
 * The ScorerConfig class represents the configuration of a scorer.
 * @param object The kpi object used by scorer
 * @param min The minimum value for this kpi
 * @param max The maximum value for this kpi
 * @param value The specific kpi name referenced
 * @param direction If higher or lower values are considered better
 */
public record ScorerConfig(
    String object,
    Double min,
    Double max,
    String value,
    String direction
) {
}
