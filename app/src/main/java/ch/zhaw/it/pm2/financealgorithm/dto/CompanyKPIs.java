package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Represents financial Key Performance Indicators (KPIs) for a company, calculated over a trailing twelve-month (TTM) period.
 * Each KPI provides insights into various aspects of a company's financial health and operational performance.
 *
 * @param revenuePerShareTTM Revenue per share over the last twelve months.
 * @param netIncomePerShareTTM Net income per share over the last twelve months.
 * @param operatingCashFlowPerShareTTM Operating cash flow per share over the last twelve months.
 * @param freeCashFlowPerShareTTM Free cash flow per share over the last twelve months.
 * @param cashPerShareTTM Cash per share over the last twelve months.
 * @param bookValuePerShareTTM Book value per share over the last twelve months.
 * @param tangibleBookValuePerShareTTM Tangible book value per share over the last twelve months.
 * @param shareholdersEquityPerShareTTM Shareholders' equity per share over the last twelve months.
 * @param marketCapTTM Market capitalization over the last twelve months.
 * @param enterpriseValueTTM Enterprise value over the last twelve months.
 * @param peRatioTTM Price-to-earnings ratio over the last twelve months.
 * @param priceToSalesRatioTTM Price-to-sales ratio over the last twelve months.
 * @param pocfratioTTM Price-to-operating cash flow ratio over the last twelve months.
 * @param pfcfRatioTTM Price-to-free cash flow ratio over the last twelve months.
 * @param pbRatioTTM Price-to-book ratio over the last twelve months.
 * @param ptbRatioTTM Price-to-tangible book ratio over the last twelve months.
 * @param evToSalesTTM Enterprise value to sales ratio over the last twelve months.
 * @param enterpriseValueOverEBITDATTM Enterprise value over EBITDA over the last twelve months.
 * @param evToOperatingCashFlowTTM Enterprise value to operating cash flow ratio over the last twelve months.
 * @param evToFreeCashFlowTTM Enterprise value to free cash flow ratio over the last twelve months.
 * @param earningsYieldTTM Earnings yield over the last twelve months.
 * @param freeCashFlowYieldTTM Free cash flow yield over the last twelve months.
 * @param debtToEquityTTM Debt-to-equity ratio over the last twelve months.
 * @param debtToAssetsTTM Debt-to-assets ratio over the last twelve months.
 * @param netDebtToEBITDATTM Net debt to EBITDA ratio over the last twelve months.
 * @param currentRatioTTM Current ratio over the last twelve months.
 * @param interestCoverageTTM Interest coverage ratio over the last twelve months.
 * @param dividendYieldTTM Dividend yield over the last twelve months.
 * @param payoutRatioTTM Payout ratio over the last twelve months.
 * @param roicTTM Return on invested capital over the last twelve months.
 * @param returnOnTangibleAssetsTTM Return on tangible assets over the last twelve months.
 * @param roeTTM Return on equity over the last twelve months.
 * @param dividendPerShareTTM Dividend per share over the last twelve months.
 * @param debtToMarketCapTTM Debt to market cap ratio over the last twelve months.
 */
public record CompanyKPIs (
    double revenuePerShareTTM,
    double netIncomePerShareTTM,
    double operatingCashFlowPerShareTTM,
    double freeCashFlowPerShareTTM,
    double cashPerShareTTM,
    double bookValuePerShareTTM,
    double tangibleBookValuePerShareTTM,
    double shareholdersEquityPerShareTTM,
    double marketCapTTM,
    double enterpriseValueTTM,
    double peRatioTTM,
    double priceToSalesRatioTTM,
    double pocfratioTTM,
    double pfcfRatioTTM,
    double pbRatioTTM,
    double ptbRatioTTM,
    double evToSalesTTM,
    double enterpriseValueOverEBITDATTM,
    double evToOperatingCashFlowTTM,
    double evToFreeCashFlowTTM,
    double earningsYieldTTM,
    double freeCashFlowYieldTTM,
    double debtToEquityTTM,
    double debtToAssetsTTM,
    double netDebtToEBITDATTM,
    double currentRatioTTM,
    double interestCoverageTTM,
    double dividendYieldTTM,
    double payoutRatioTTM,
    double roicTTM,
    double returnOnTangibleAssetsTTM,
    double roeTTM,
    double dividendPerShareTTM,
    double debtToMarketCapTTM
) {}
