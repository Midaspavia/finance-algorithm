package ch.zhaw.it.pm2.financealgorithm.utils.text;

import ch.zhaw.it.pm2.financealgorithm.dto.StockSymbol;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TextUtilTest {

    @Test
    public void testGetCompanyTitle_Normal() {
        StockSymbol symbol = new StockSymbol("AAPL", "Apple Inc.", "USD", "NASDAQ", "NASDAQ");
        String expected = "Apple Inc. | NASDAQ | AAPL | USD";
        assertEquals(expected, TextUtil.getCompanyTitle(symbol));
    }

    @Test
    public void testGetCompanyTitle_Null() {
        assertThrows(NullPointerException.class, () -> {
            TextUtil.getCompanyTitle(null);
        });
    }

    @Test
    public void testFormatToPercentage() {
        assertEquals("0.00%", TextUtil.formatToPercentage(0));
        assertEquals("100.00%", TextUtil.formatToPercentage(1));
        assertEquals("-50.00%", TextUtil.formatToPercentage(-0.5));
        assertEquals("33.33%", TextUtil.formatToPercentage(0.3333));
    }

    @Test
    public void testRoundToDecimalPlaces() {
        assertEquals(".00", TextUtil.roundToDecimalPlaces(0.004));
        assertEquals("1.00", TextUtil.roundToDecimalPlaces(1));
        assertEquals("99.99", TextUtil.roundToDecimalPlaces(99.994));
        assertEquals("-25.35", TextUtil.roundToDecimalPlaces(-25.354));
    }

    @Test
    public void testFormatLargeNumber() {
        assertEquals("1'000", TextUtil.formatLargeNumber(1000));
        assertEquals("10'000", TextUtil.formatLargeNumber(10000));
        assertEquals("1'000'000", TextUtil.formatLargeNumber(1000000));
        assertEquals("999'999'999", TextUtil.formatLargeNumber(999999999));
        assertEquals("-1'000", TextUtil.formatLargeNumber(-1000));
    }
}
