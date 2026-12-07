package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Represents the outcome of an investment strategy analysis. This record holds a recommendation based on
 * overall analysis and quantified scores on key financial performance metrics such as profitability, stability,
 * growth, and valuation. These scores and the recommendation help in making informed investment decisions.
 *
 * @param recommendation The overall recommendation derived from the analysis, indicating the suggested investment action.
 * @param profitability A numerical score representing the profitability analysis, typically based on metrics such as
 *                      return on assets, return on equity, or net margins.
 * @param stability A numerical score representing the stability analysis, often derived from factors like
 *                  earnings variability, debt levels, and other risk indicators.
 * @param growth A numerical score reflecting the company's growth prospects, evaluated from historical growth rates
 *               in revenue, earnings, etc., and future growth potential.
 * @param valuation A numerical score representing the valuation analysis, which may consider ratios like
 *                  price-to-earnings, price-to-book, enterprise value ratios, etc.
 */
public record StrategyResult (
    Recommendation recommendation,
    int profitability,
    int stability,
    int growth,
    int valuation
){}
