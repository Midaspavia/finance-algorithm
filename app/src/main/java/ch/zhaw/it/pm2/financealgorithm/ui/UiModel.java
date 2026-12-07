package ch.zhaw.it.pm2.financealgorithm.ui;

import ch.zhaw.it.pm2.financealgorithm.crawler.CompanyInformationCrawler;
import ch.zhaw.it.pm2.financealgorithm.crawler.QuoteDataCrawler;
import ch.zhaw.it.pm2.financealgorithm.dto.*;
import ch.zhaw.it.pm2.financealgorithm.strategy.AlgorithmStrategy;

import java.util.List;
import java.util.Optional;

/**
 * The UiModel class acts as a facade to the data retrieval and strategy calculation functionalities,
 * providing a simplified interface to the user interface layer. It aggregates services for fetching
 * financial data and computing strategy results based on financial algorithms.
 */
public class UiModel {
    private final AlgorithmStrategy strategy;
    private final CompanyInformationCrawler companyInformationCrawler;
    private final QuoteDataCrawler quoteDataCrawler;

    /**
     * Constructs a UiModel with specified strategy and crawlers for company information and stock quotes.
     *
     * @param strategy the strategy algorithm used for computing results based on financial data
     * @param companyInformationCrawler the crawler to fetch company information
     * @param quoteDataCrawler the crawler to fetch stock quote data
     */
    public UiModel(AlgorithmStrategy strategy, CompanyInformationCrawler companyInformationCrawler, QuoteDataCrawler quoteDataCrawler) {
        this.strategy = strategy;
        this.companyInformationCrawler = companyInformationCrawler;
        this.quoteDataCrawler = quoteDataCrawler;
    }

    /**
     * Searches for companies matching the given symbol.
     *
     * @param symbol the stock symbol to search for
     * @return an Optional containing a list of StockSymbol if found, otherwise an empty Optional
     */
    public Optional<List<StockSymbol>> getCompanySearch(String symbol) {
        return companyInformationCrawler.searchCompany(symbol);
    }

    /**
     * Searches for companies matching the given symbol.
     *
     * @param symbol the stock symbol to search for
     * @return an Optional containing a list of StockSymbol if found, otherwise an empty Optional
     */
    public Optional<CompanyKPIs> getCompanyKPIs(String symbol) {
        return companyInformationCrawler.getCompanyKPIs(symbol);
    }

    /**
     * Retrieves growth-related Key Performance Indicators (KPIs) for a company identified by the given symbol.
     *
     * @param symbol the stock symbol of the company
     * @return an Optional containing GrowthKPIs if available, otherwise an empty Optional
     */
    public Optional<GrowthKPIs> getGrowthKPIs(String symbol) {
        return companyInformationCrawler.getGrowthKPIs(symbol);
    }

    /**
     * Fetches a short summary quote for a stock identified by the given symbol.
     *
     * @param symbol the stock symbol
     * @return an Optional containing SimpleStockQuote if available, otherwise an empty Optional
     */
    public Optional<SimpleStockQuote> getQuoteShort(String symbol) {
        return quoteDataCrawler.getQuoteShort(symbol);
    }

    /**
     * Retrieves financial ratios for a company identified by the given symbol.
     *
     * @param symbol the stock symbol of the company
     * @return an Optional containing CompanyRatios if available, otherwise an empty Optional
     */
    public Optional<CompanyRatios> getRatios(String symbol) {
        return companyInformationCrawler.getRatios(symbol);
    }

    /**
     * Calculates the results of applying the configured strategy to the given set of KPIs.
     *
     * @param kpis the collection of key performance indicators to apply the strategy to
     * @return a StrategyResult representing the outcome of the strategy application
     */
    public StrategyResult getStrategyResult(KPICollection kpis) {
        return strategy.calculateResults(kpis);
    }
}
