package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Aggregates various types of key performance indicators (KPIs) for a company into a single comprehensive record.
 * This integration allows for an expansive view of the company's financial health, operational efficiency, and growth metrics,
 * making it easier to analyze and compare different aspects of company performance.
 *
 * @param companyKPIs An instance of {@link CompanyKPIs} containing various financial KPIs calculated over a trailing twelve-month period,
 *                    providing insights into the company's financial health.
 * @param companyRatios An instance of {@link CompanyRatios} that encapsulates a wide range of financial ratios and metrics,
 *                      critical for analyzing the company's profitability, liquidity, efficiency, and valuation.
 * @param growthKPIs An instance of {@link GrowthKPIs} detailing growth-related KPIs over different time frames,
 *                   useful for evaluating trends in company performance and making temporal comparisons.
 */
public record KPICollection(
        CompanyKPIs companyKPIs,
        CompanyRatios companyRatios,
        GrowthKPIs growthKPIs
) {}
