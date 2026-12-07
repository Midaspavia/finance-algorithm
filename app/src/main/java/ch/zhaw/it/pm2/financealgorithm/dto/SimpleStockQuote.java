package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Represents a simple stock quote, encapsulating the essential elements typically used for basic financial analysis or displays.
 * This record holds the stock symbol, current trading price, and the trading volume, providing a concise overview of a stock's current market position.
 *
 * @param symbol The stock symbol associated with the quote. This is the unique identifier used in markets to denote the specific stock.
 * @param price The current trading price of the stock. This value reflects the most recent trading price and is crucial for financial analysis and trading decisions.
 * @param volume The volume of shares traded during the current or last trading session. This metric helps in understanding the liquidity and activity level of the stock in the market.
 */
public record SimpleStockQuote (
    String symbol,
    double price,
    int volume
){}
