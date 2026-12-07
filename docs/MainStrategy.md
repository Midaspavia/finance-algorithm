# MainStrategy

MainStrategy uses KPIs to evaluate a company.
The KPIs are divided into categories and averaged within these categories.
Following is a list of configurations used.
Values exceeding the defined range are automatically clamped.

Note: The direction field indicates if higher values are considered better or worse.
If the field is empty, higher values are considered better.

## Profitability

| Metric Name               | Min value | Max value | Direction |
|---------------------------|-----------|-----------|-----------|
| roicTTM                   | 0         | 0.3       |           |
| roeTTM                    | 0         | 0.4       |           |
| returnOnTangibleAssetsTTM | 0         | 0.25      |           |
| operatingProfitMarginTTM  | 0         | 0.25      |           |
| pretaxProfitMarginTTM     | 0         | 0.22      |           |
| netProfitMarginTTM        | 0         | 0.18      |           |

## Stability

| Metric Name              | Min value | Max value | Direction       |
|--------------------------|-----------|-----------|-----------------|
| interestCoverageTTM      | 1         | 15        |                 |
| debtToEquityTTM          | 0         | 2         | LOWER_IS_BETTER |
| debtToAssetsTTM          | 0         | 1.5       | LOWER_IS_BETTER |
| currentRatioTTM          | 0.3       | 2         |                 |
| netDebtToEBITDATTM       | 2         | 6         | LOWER_IS_BETTER |
| payoutRatioTTM           | 0         | 0.9       | LOWER_IS_BETTER |
| cashFlowToDebtRatioTTM   | 2         | 6         | LOWER_IS_BETTER |
| operatingProfitMarginTTM | 0         | 0.25      |                 |
| pretaxProfitMarginTTM    | 0         | 0.22      |                 |
| netProfitMarginTTM       | 0         | 0.18      |                 |

## Growth

| Metric Name                     | Min value | Max value | Direction |
|---------------------------------|-----------|-----------|-----------|
| tenYRevenueGrowthPerShare       | 0         | 1.6       |           |
| fiveYRevenueGrowthPerShare      | 0         | 0.6       |           |
| threeYRevenueGrowthPerShare     | 0         | 0.3       |           |
| tenYOperatingCFGrowthPerShare   | 0         | 2.1       |           |
| fiveYOperatingCFGrowthPerShare  | 0         | 0.7       |           |
| threeYOperatingCFGrowthPerShare | 0         | 0.4       |           |
| tenYNetIncomeGrowthPerShare     | 0         | 2.1       |           |
| fiveYNetIncomeGrowthPerShare    | 0         | 0.7       |           |
| threeYNetIncomeGrowthPerShare   | 0         | 0.4       |           |
| freeCashFlowGrowth              | 0         | 0.12      |           |
| operatingCashFlowGrowth         | 0         | 0.12      |           |
| epsgrowth                       | 0         | 0.14      |           |
| netIncomeGrowth                 | 0         | 0.12      |           |
| ebitgrowth                      | 0         | 0.12      |           |
| revenueGrowth                   | 0         | 0.10      |           |

## Valuation

| Metric Name              | Min value | Max value | Direction       |
|--------------------------|-----------|-----------|-----------------|
| freeCashFlowYieldTTM     | 0         | 0.1       |                 |
| dividendYieldTTM         | 0         | 0.1       |                 |
| evToOperatingCashFlowTTM | 10        | 30        | LOWER_IS_BETTER |
| evToFreeCashFlowTTM      | 10        | 30        | LOWER_IS_BETTER |
| peRatioTTM               | 10        | 30        | LOWER_IS_BETTER |
