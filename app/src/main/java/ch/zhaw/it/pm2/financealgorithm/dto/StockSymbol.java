package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Represents detailed identification information for a stock. This record is crucial for storing and accessing
 * essential data about a stock, including its symbol, the company's name, the currency in which the stock is traded,
 * and specifics about the exchange on which it is listed. It is particularly useful for financial analyses that require
 * integration with market data feeds and trading platforms.
 *
 * @param symbol The stock symbol or ticker code that uniquely identifies the stock in financial markets.
 * @param name The name of the company that the stock represents.
 * @param currency The currency in which the stock transactions are denominated, indicating the economic context of the stock's trading activity.
 * @param stockExchange The name of the stock exchange where the stock is listed and traded, providing context about the regulatory and trading environment.
 * @param exchangeShortName The abbreviated or short name of the exchange, often used in trading software and market reports.
 */
public record StockSymbol (
    String symbol,
    String name,
    String currency,
    String stockExchange,
    String exchangeShortName
){}
