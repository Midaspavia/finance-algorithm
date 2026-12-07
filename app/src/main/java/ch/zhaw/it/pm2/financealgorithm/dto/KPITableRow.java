package ch.zhaw.it.pm2.financealgorithm.dto;

/**
 * Class representing a single row within the JavaFX table
 */
public class KPITableRow {
    /**
     * The name of the KPI represented by this row
     */
    private final String kpi;
    /**
     * The value of the KPI represented by this row
     */
    private final String value;

    /**
     * Instantiate a new KPITableRow
     *
     * @param kpi   The name of the kpi
     * @param value The value of the kpi
     */
    public KPITableRow(String kpi, String value) {
        this.kpi = kpi;
        this.value = value;
    }

    /**
     * Retrieve the name of the KPI
     *
     * @return The KPIs name
     */
    public String getKpi() {
        return kpi;
    }

    /**
     * Retrieve the value of the KPI
     *
     * @return The KPIs value
     */
    public String getValue() {
        return value;
    }
}
