package ch.zhaw.it.pm2.financealgorithm.utils.scorer;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static ch.zhaw.it.pm2.financealgorithm.utils.scorer.RangeScorer.Direction.HIGHER_IS_BETTER;
import static ch.zhaw.it.pm2.financealgorithm.utils.scorer.RangeScorer.Direction.LOWER_IS_BETTER;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RangeScorerTest {
    public static Stream<Arguments> calculationTests() {
        return Stream.of(
            Arguments.of(0, 10, 5, HIGHER_IS_BETTER, 0.5),
            Arguments.of(0, 10, 9, HIGHER_IS_BETTER, 0.9),
            Arguments.of(0, 10, 9, LOWER_IS_BETTER, 0.1),
            Arguments.of(15, 30, 15, HIGHER_IS_BETTER, 0),
            Arguments.of(15, 30, 30, HIGHER_IS_BETTER, 1),
            Arguments.of(0, 1, 2, HIGHER_IS_BETTER, 1)
        );
    }

    @ParameterizedTest
    @MethodSource("calculationTests")
    void testCalculations(double min, double max, double value, RangeScorer.Direction direction, double expected) {
        RangeScorer<?> scorer = new RangeScorer<>(min, max, direction, companyKPIs -> value);

        assertEquals(expected, scorer.calculate(null), 0.001);
    }

}