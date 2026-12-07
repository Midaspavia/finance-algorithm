package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * This record encapsulates growth-related key performance indicators (KPIs) for a company, detailing metrics over various
 * time frames such as three, five, and ten years. These indicators are useful for analyzing trends in company performance
 * and for making comparisons over time.
 *
 * @param symbol The stock symbol for the company.
 * @param date The date of the reported financial data.
 * @param calendarYear The calendar year of the reported data.
 * @param revenueGrowth Year-over-year revenue growth percentage.
 * @param grossProfitGrowth Year-over-year gross profit growth percentage.
 * @param ebitgrowth Year-over-year EBIT growth percentage.
 * @param operatingIncomeGrowth Year-over-year operating income growth percentage.
 * @param netIncomeGrowth Year-over-year net income growth percentage.
 * @param epsgrowth Year-over-year growth in earnings per share.
 * @param epsdilutedGrowth Year-over-year growth in diluted earnings per share.
 * @param weightedAverageSharesGrowth Year-over-year growth in weighted average shares.
 * @param weightedAverageSharesDilutedGrowth Year-over-year growth in weighted average diluted shares.
 * @param dividendsperShareGrowth Year-over-year dividends per share growth.
 * @param operatingCashFlowGrowth Year-over-year operating cash flow growth.
 * @param freeCashFlowGrowth Year-over-year free cash flow growth.
 * @param tenYRevenueGrowthPerShare Ten-year compound annual growth rate (CAGR) in revenue per share.
 * @param fiveYRevenueGrowthPerShare Five-year compound annual growth rate (CAGR) in revenue per share.
 * @param threeYRevenueGrowthPerShare Three-year compound annual growth rate (CAGR) in revenue per share.
 * @param tenYOperatingCFGrowthPerShare Ten-year CAGR in operating cash flow per share.
 * @param fiveYOperatingCFGrowthPerShare Five-year CAGR in operating cash flow per share.
 * @param threeYOperatingCFGrowthPerShare Three-year CAGR in operating cash flow per share.
 * @param tenYNetIncomeGrowthPerShare Ten-year CAGR in net income per share.
 * @param fiveYNetIncomeGrowthPerShare Five-year CAGR in net income per share.
 * @param threeYNetIncomeGrowthPerShare Three-year CAGR in net income per share.
 * @param tenYShareholdersEquityGrowthPerShare Ten-year CAGR in shareholders' equity per share.
 * @param fiveYShareholdersEquityGrowthPerShare Five-year CAGR in shareholders' equity per share.
 * @param threeYShareholdersEquityGrowthPerShare Three-year CAGR in shareholders' equity per share.
 * @param tenYDividendperShareGrowthPerShare Ten-year CAGR in dividends per share.
 * @param fiveYDividendperShareGrowthPerShare Five-year CAGR in dividends per share.
 * @param threeYDividendperShareGrowthPerShare Three-year CAGR in dividends per share.
 */
public record GrowthKPIs (
    String symbol,
    String date,
    String calendarYear,
    double revenueGrowth,
    double grossProfitGrowth,
    double ebitgrowth,
    double operatingIncomeGrowth,
    double netIncomeGrowth,
    double epsgrowth,
    double epsdilutedGrowth,
    double weightedAverageSharesGrowth,
    double weightedAverageSharesDilutedGrowth,
    double dividendsperShareGrowth,
    double operatingCashFlowGrowth,
    double freeCashFlowGrowth,
    double tenYRevenueGrowthPerShare,
    double fiveYRevenueGrowthPerShare,
    double threeYRevenueGrowthPerShare,
    double tenYOperatingCFGrowthPerShare,
    double fiveYOperatingCFGrowthPerShare,
    double threeYOperatingCFGrowthPerShare,
    double tenYNetIncomeGrowthPerShare,
    double fiveYNetIncomeGrowthPerShare,
    double threeYNetIncomeGrowthPerShare,
    double tenYShareholdersEquityGrowthPerShare,
    double fiveYShareholdersEquityGrowthPerShare,
    double threeYShareholdersEquityGrowthPerShare,
    double tenYDividendperShareGrowthPerShare,
    double fiveYDividendperShareGrowthPerShare,
    double threeYDividendperShareGrowthPerShare
) {}