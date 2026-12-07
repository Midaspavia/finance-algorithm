package ch.zhaw.it.pm2.financealgorithm.strategy;

import ch.zhaw.it.pm2.financealgorithm.dto.KPICollection;
import ch.zhaw.it.pm2.financealgorithm.dto.StrategyResult;

/**
 * This interface defines the strategy for the algorithm.
 */
public interface AlgorithmStrategy {
    /**
     * Calculate metrics and recommendations using the implementation specific strategy
     *
     * @param kpis A collection of KPIs used for the calculation
     * @return The calculated recommendation
     */
    StrategyResult calculateResults(KPICollection kpis);
}
