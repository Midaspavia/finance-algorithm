package ch.zhaw.it.pm2.financealgorithm.strategy;

import ch.zhaw.it.pm2.financealgorithm.dto.KPICollection;
import ch.zhaw.it.pm2.financealgorithm.dto.Recommendation;
import ch.zhaw.it.pm2.financealgorithm.dto.StrategyResult;
import ch.zhaw.it.pm2.financealgorithm.factory.StrategyFactory;
import ch.zhaw.it.pm2.financealgorithm.utils.scorer.AverageScorer;
import ch.zhaw.it.pm2.financealgorithm.utils.scorer.MetricScorer;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

/**
 * We define following Equivalence classes for #calculateResults
 * 1. Call to calculateResults with null instead of a company -> Exception
 * 2. Call calculateResults using the KPIs of a very good company -> Recommendation: Strong buy
 * 3. Call calculateResults using the KPIs of a decent company -> Recommendation: Buy
 * 4. Call calculateResults using the KPIs of a regular company -> Recommendation: Hold
 * 5. Call calculateResults using the KPIs of a bad company -> Recommendation: Sell
 * 6. Call calculateResults using the KPIs of a very bad company -> Recommendation: Strong sell
 * 7. Use 0.9 as a score everywhere -> Expect 9 for all calculated metrics and recommendation: Strong buy
 * 8. Use 0.7 as a score everywhere -> Expect 7 for all calculated metrics and recommendation: Buy
 * 9. Use 0.5 as a score everywhere -> Expect 5 for all calculated metrics and recommendation: Hold
 * 10. Use 0.3 as a score everywhere -> Expect 3 for all calculated metrics and recommendation: Sell
 * 11. Use 0.1 as a score everywhere -> Expect 1 for all calculated metrics and recommendation: Strong sell
 */
class MainStrategyTest {
    /**
     * Test that using the strategy with null instead of a KPI collection causes a NullPointerException
     */
    @Test
    void testPassingNullInsteadOfKPIs() {
        MainStrategy mainStrategy = new MainStrategy();

        assertThrows(NullPointerException.class, () -> mainStrategy.calculateResults(null));
    }

    /**
     * Test that using a perfect company will recommend strong buy
     */
    @Test
    void testCompanyWithPerfectScores() {
        KPICollection kpis = loadKPICollectionFixture("GOOD");
        MainStrategy mainStrategy = new MainStrategy();
        StrategyResult result = mainStrategy.calculateResults(kpis);

        assertEquals(Recommendation.STRONG_BUY, result.recommendation());
    }

    /**
     * Test that using a decent company will recommend buy
     */
    @Test
    void testCompanyWithStrongScores() {
        KPICollection kpis = loadKPICollectionFixture("NVDA");
        MainStrategy mainStrategy = new MainStrategy();
        StrategyResult result = mainStrategy.calculateResults(kpis);

        assertEquals(Recommendation.BUY, result.recommendation());
    }

    /**
     * Test that using a average company will recommend hold
     */
    @Test
    void testCompanyWithMediumScores() {
        KPICollection kpis = loadKPICollectionFixture("INTC");
        MainStrategy mainStrategy = new MainStrategy();
        StrategyResult result = mainStrategy.calculateResults(kpis);

        assertEquals(Recommendation.HOLD, result.recommendation());
    }

    /**
     * Test that using a bad company will recommend sell
     */
    @Test
    void testCompanyWithWeakScores() {
        KPICollection kpis = loadKPICollectionFixture("SSNLF");
        MainStrategy mainStrategy = new MainStrategy();
        StrategyResult result = mainStrategy.calculateResults(kpis);

        assertEquals(Recommendation.SELL, result.recommendation());
    }

    /**
     * Test that using a very bad company will recommend strong sell
     */
    @Test
    void testCompanyWithLowestScores() {
        KPICollection kpis = loadKPICollectionFixture("BAD");
        MainStrategy mainStrategy = new MainStrategy();
        StrategyResult result = mainStrategy.calculateResults(kpis);

        assertEquals(Recommendation.STRONG_SELL, result.recommendation());
    }

    /**
     * Test that returning 0.9 for all calculations will result in 9 for all calculated metrics and recommendation: Strong buy
     */
    @Test
    void testRecommendationScoreRangeStrongBuy() {
        MetricScorer<KPICollection> metricMock = Mockito.mock(AverageScorer.class);
        Mockito.doReturn(0.9).when(metricMock).calculate(any());
        MainStrategy strategy;

        try (MockedStatic<StrategyFactory> strategyFactory = Mockito.mockStatic(StrategyFactory.class)) {
            strategyFactory
                .when(() -> StrategyFactory.loadFromConfig(any()))
                .thenReturn(new StrategyFactory.StrategyContainer(metricMock, metricMock, metricMock, metricMock));

            strategy = new MainStrategy();
        }

        StrategyResult result = strategy.calculateResults(new KPICollection(null, null, null));

        assertEquals(new StrategyResult(Recommendation.STRONG_BUY, 9, 9, 9, 9), result);
    }

    /**
     * Test that returning 0.7 for all calculations will result in 7 for all calculated metrics and recommendation: Buy
     */
    @Test
    void testRecommendationScoreRangeBuy() {
        MetricScorer<KPICollection> metricMock = Mockito.mock(AverageScorer.class);
        Mockito.doReturn(0.7).when(metricMock).calculate(any());
        MainStrategy strategy;

        try (MockedStatic<StrategyFactory> strategyFactory = Mockito.mockStatic(StrategyFactory.class)) {
            strategyFactory
                .when(() -> StrategyFactory.loadFromConfig(any()))
                .thenReturn(new StrategyFactory.StrategyContainer(metricMock, metricMock, metricMock, metricMock));

            strategy = new MainStrategy();
        }

        StrategyResult result = strategy.calculateResults(new KPICollection(null, null, null));

        assertEquals(new StrategyResult(Recommendation.BUY, 7, 7, 7, 7), result);
    }

    /**
     * Test that returning 0.5 for all calculations will result in 5 for all calculated metrics and recommendation: Hold
     */
    @Test
    void testRecommendationScoreRangeHold() {
        MetricScorer<KPICollection> metricMock = Mockito.mock(AverageScorer.class);
        Mockito.doReturn(0.5).when(metricMock).calculate(any());
        MainStrategy strategy;

        try (MockedStatic<StrategyFactory> strategyFactory = Mockito.mockStatic(StrategyFactory.class)) {
            strategyFactory
                .when(() -> StrategyFactory.loadFromConfig(any()))
                .thenReturn(new StrategyFactory.StrategyContainer(metricMock, metricMock, metricMock, metricMock));

            strategy = new MainStrategy();
        }

        StrategyResult result = strategy.calculateResults(new KPICollection(null, null, null));

        assertEquals(new StrategyResult(Recommendation.HOLD, 5, 5, 5, 5), result);
    }

    /**
     * Test that returning 0.3 for all calculations will result in 3 for all calculated metrics and recommendation: Sell
     */
    @Test
    void testRecommendationScoreRangeSell() {
        MetricScorer<KPICollection> metricMock = Mockito.mock(AverageScorer.class);
        Mockito.doReturn(0.3).when(metricMock).calculate(any());
        MainStrategy strategy;

        try (MockedStatic<StrategyFactory> strategyFactory = Mockito.mockStatic(StrategyFactory.class)) {
            strategyFactory
                .when(() -> StrategyFactory.loadFromConfig(any()))
                .thenReturn(new StrategyFactory.StrategyContainer(metricMock, metricMock, metricMock, metricMock));

            strategy = new MainStrategy();
        }

        StrategyResult result = strategy.calculateResults(new KPICollection(null, null, null));

        assertEquals(new StrategyResult(Recommendation.SELL, 3, 3, 3, 3), result);
    }

    /**
     * Test that returning 0.1 for all calculations will result in 1 for all calculated metrics and recommendation: Strong sell
     */
    @Test
    void testRecommendationScoreRangeStrongSell() {
        MetricScorer<KPICollection> metricMock = Mockito.mock(AverageScorer.class);
        Mockito.doReturn(0.1).when(metricMock).calculate(any());
        MainStrategy strategy;

        try (MockedStatic<StrategyFactory> strategyFactory = Mockito.mockStatic(StrategyFactory.class)) {
            strategyFactory
                .when(() -> StrategyFactory.loadFromConfig(any()))
                .thenReturn(new StrategyFactory.StrategyContainer(metricMock, metricMock, metricMock, metricMock));

            strategy = new MainStrategy();
        }

        StrategyResult result = strategy.calculateResults(new KPICollection(null, null, null));

        assertEquals(new StrategyResult(Recommendation.STRONG_SELL, 1, 1, 1, 1), result);
    }

    private KPICollection loadKPICollectionFixture(String symbol) {
        String resourceName = "/fixtures/stocks_%s.json".formatted(symbol);
        Gson gson = new Gson();
        try (InputStream inputStream = getClass().getResourceAsStream(resourceName)) {
            Objects.requireNonNull(inputStream);

            return gson.fromJson(new InputStreamReader(inputStream), KPICollection.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}