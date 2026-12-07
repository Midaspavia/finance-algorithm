package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * This record encapsulates a wide range of financial ratios and metrics for a company, calculated on a trailing
 * twelve-month (TTM) basis. These ratios are essential for financial analysis, helping to evaluate the company's
 * profitability, liquidity, efficiency, and valuation.
 *
 * @param dividendYielTTM Dividend yield over the last twelve months.
 * @param dividendYielPercentageTTM Dividend yield percentage over the last twelve months.
 * @param peRatioTTM Price-to-earnings ratio over the last twelve months.
 * @param pegRatioTTM Price/earnings to growth ratio over the last twelve months.
 * @param payoutRatioTTM Payout ratio over the last twelve months.
 * @param currentRatioTTM Current ratio over the last twelve months.
 * @param quickRatioTTM Quick ratio over the last twelve months.
 * @param cashRatioTTM Cash ratio over the last twelve months.
 * @param daysOfSalesOutstandingTTM Days of sales outstanding over the last twelve months.
 * @param daysOfInventoryOutstandingTTM Days of inventory outstanding over the last twelve months.
 * @param operatingCycleTTM Operating cycle over the last twelve months.
 * @param daysOfPayablesOutstandingTTM Days of payables outstanding over the last twelve months.
 * @param cashConversionCycleTTM Cash conversion cycle over the last twelve months.
 * @param grossProfitMarginTTM Gross profit margin over the last twelve months.
 * @param operatingProfitMarginTTM Operating profit margin over the last twelve months.
 * @param pretaxProfitMarginTTM Pre-tax profit margin over the last twelve months.
 * @param netProfitMarginTTM Net profit margin over the last twelve months.
 * @param effectiveTaxRateTTM Effective tax rate over the last twelve months.
 * @param returnOnAssetsTTM Return on assets over the last twelve months.
 * @param returnOnEquityTTM Return on equity over the last twelve months.
 * @param returnOnCapitalEmployedTTM Return on capital employed over the last twelve months.
 * @param netIncomePerEBTTTM Net income per EBT over the last twelve months.
 * @param ebtPerEbitTTM EBT per EBIT over the last twelve months.
 * @param ebitPerRevenueTTM EBIT per revenue over the last twelve months.
 * @param debtRatioTTM Debt ratio over the last twelve months.
 * @param debtEquityRatioTTM Debt-to-equity ratio over the last twelve months.
 * @param longTermDebtToCapitalizationTTM Long-term debt to capitalization ratio over the last twelve months.
 * @param totalDebtToCapitalizationTTM Total debt to capitalization ratio over the last twelve months.
 * @param interestCoverageTTM Interest coverage ratio over the last twelve months.
 * @param cashFlowToDebtRatioTTM Cash flow to debt ratio over the last twelve months.
 * @param companyEquityMultiplierTTM Company equity multiplier over the last twelve months.
 * @param receivablesTurnoverTTM Receivables turnover over the last twelve months.
 * @param payablesTurnoverTTM Payables turnover over the last twelve months.
 * @param inventoryTurnoverTTM Inventory turnover over the last twelve months.
 * @param fixedAssetTurnoverTTM Fixed asset turnover over the last twelve months.
 * @param assetTurnoverTTM Asset turnover over the last twelve months.
 * @param operatingCashFlowPerShareTTM Operating cash flow per share over the last twelve months.
 * @param freeCashFlowPerShareTTM Free cash flow per share over the last twelve months.
 * @param cashPerShareTTM Cash per share over the last twelve months.
 * @param operatingCashFlowSalesRatioTTM Operating cash flow to sales ratio over the last twelve months.
 * @param freeCashFlowOperatingCashFlowRatioTTM Free cash flow to operating cash flow ratio over the last twelve months.
 * @param cashFlowCoverageRatiosTTM Cash flow coverage ratios over the last twelve months.
 * @param shortTermCoverageRatiosTTM Short-term coverage ratios over the last twelve months.
 * @param capitalExpenditureCoverageRatioTTM Capital expenditure coverage ratio over the last twelve months.
 * @param dividendPaidAndCapexCoverageRatioTTM Dividend paid and CAPEX coverage ratio over the last twelve months.
 * @param priceBookValueRatioTTM Price to book value ratio over the last twelve months.
 * @param priceToBookRatioTTM Price to book ratio over the last twelve months.
 * @param priceToSalesRatioTTM Price to sales ratio over the last twelve months.
 * @param priceEarningsRatioTTM Price earnings ratio over the last twelve months.
 * @param priceToFreeCashFlowsRatioTTM Price to free cash flows ratio over the last twelve months.
 * @param priceToOperatingCashFlowsRatioTTM Price to operating cash flows ratio over the last twelve months.
 * @param priceCashFlowRatioTTM Price cash flow ratio over the last twelve months.
 * @param priceEarningsToGrowthRatioTTM Price earnings to growth ratio over the last twelve months.
 * @param priceSalesRatioTTM Price sales ratio over the last twelve months.
 * @param enterpriseValueMultipleTTM Enterprise value multiple over the last twelve months.
 * @param priceFairValueTTM Price fair value over the last twelve months.
 * @param dividendPerShareTTM Dividend per share over the last twelve months.
 */

public record CompanyRatios(
    Double dividendYielTTM,
    Double dividendYielPercentageTTM,
    Double peRatioTTM,
    Double pegRatioTTM,
    Double payoutRatioTTM,
    Double currentRatioTTM,
    Double quickRatioTTM,
    Double cashRatioTTM,
    Double daysOfSalesOutstandingTTM,
    Double daysOfInventoryOutstandingTTM,
    Double operatingCycleTTM,
    Double daysOfPayablesOutstandingTTM,
    Double cashConversionCycleTTM,
    Double grossProfitMarginTTM,
    Double operatingProfitMarginTTM,
    Double pretaxProfitMarginTTM,
    Double netProfitMarginTTM,
    Double effectiveTaxRateTTM,
    Double returnOnAssetsTTM,
    Double returnOnEquityTTM,
    Double returnOnCapitalEmployedTTM,
    Double netIncomePerEBTTTM,
    Double ebtPerEbitTTM,
    Double ebitPerRevenueTTM,
    Double debtRatioTTM,
    Double debtEquityRatioTTM,
    Double longTermDebtToCapitalizationTTM,
    Double totalDebtToCapitalizationTTM,
    Double interestCoverageTTM,
    Double cashFlowToDebtRatioTTM,
    Double companyEquityMultiplierTTM,
    Double receivablesTurnoverTTM,
    Double payablesTurnoverTTM,
    Double inventoryTurnoverTTM,
    Double fixedAssetTurnoverTTM,
    Double assetTurnoverTTM,
    Double operatingCashFlowPerShareTTM,
    Double freeCashFlowPerShareTTM,
    Double cashPerShareTTM,
    Double operatingCashFlowSalesRatioTTM,
    Double freeCashFlowOperatingCashFlowRatioTTM,
    Double cashFlowCoverageRatiosTTM,
    Double shortTermCoverageRatiosTTM,
    Double capitalExpenditureCoverageRatioTTM,
    Double dividendPaidAndCapexCoverageRatioTTM,
    Double priceBookValueRatioTTM,
    Double priceToBookRatioTTM,
    Double priceToSalesRatioTTM,
    Double priceEarningsRatioTTM,
    Double priceToFreeCashFlowsRatioTTM,
    Double priceToOperatingCashFlowsRatioTTM,
    Double priceCashFlowRatioTTM,
    Double priceEarningsToGrowthRatioTTM,
    Double priceSalesRatioTTM,
    Double enterpriseValueMultipleTTM,
    Double priceFairValueTTM,
    Double dividendPerShareTTM
) {
}
