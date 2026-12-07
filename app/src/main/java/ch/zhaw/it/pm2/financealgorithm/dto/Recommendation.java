package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Enumerates various levels of stock investment recommendations. Each constant represents a distinct level of recommendation,
 * accompanied by a descriptive string that can be used for display or reporting purposes.
 */
public enum Recommendation {
    /**
     * Indicates a strong recommendation to buy a stock
     */
    STRONG_BUY("Strong Buy"),
    /**
     * Indicates a recommendation to buy a stock
     */
    BUY("Buy"),
    /**
     * Indicates a recommendation to hold a stock
     */
    HOLD("Hold"),
    /**
     * Indicates a recommendation to sell a stock
     */
    SELL("Sell"),
    /**
     * Indicates a strong recommendation to sell a stock
     */
    STRONG_SELL("Strong Sell");

    private final String description;

    /**
     * Constructor for initializing the enum constants with a description.
     *
     * @param description The descriptive text for the recommendation level.
     */
    private Recommendation(String description) {
        this.description = description;
    }

    /**
     * Returns the description of the recommendation.
     *
     * @return The description string associated with the recommendation.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Returns the description of the recommendation when the enum constant is converted to a string.
     *
     * @return The description string of the recommendation.
     */
    @Override
    public String toString() {
        return this.description;
    }
}
