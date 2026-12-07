package ch.zhaw.it.pm2.financealgorithm.ui;

import ch.zhaw.it.pm2.financealgorithm.crawler.CompanyInformationCrawler;
import ch.zhaw.it.pm2.financealgorithm.crawler.QuoteDataCrawler;
import ch.zhaw.it.pm2.financealgorithm.dto.*;
import ch.zhaw.it.pm2.financealgorithm.strategy.MainStrategy;
import ch.zhaw.it.pm2.financealgorithm.utils.text.TextUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Optional;

/**
 * The UiPresenter class is responsible for handling user interactions and updating the user interface
 * in response to changes in the underlying model. It interacts with {@link UiModel} to fetch and present
 * data, and uses JavaFX components to display information.
 */
public class UiPresenter {
    private UiModel uiModel;
    @FXML
    private TextField searchField;
    @FXML
    private TextField recommendationTextField;
    @FXML
    private TextField recommendationProfitablilityTextField;
    @FXML
    private TextField recommendationStabilityTextField;
    @FXML
    private TextField recommendationGrowthTextField;
    @FXML
    private TextField recommendationValuationTextField;
    @FXML
    private Text currentCompany;
    @FXML
    private TableView<KPITableRow> companyInformationTable;
    @FXML
    private TableColumn<KPITableRow, String> informationKPIColumn;
    @FXML
    private TableColumn<KPITableRow, String> informationValueColumn;
    @FXML
    private TableView<KPITableRow> profitabilityTable;
    @FXML
    private TableColumn<KPITableRow, String> profitabilityKPIColumn;
    @FXML
    private TableColumn<KPITableRow, String> profitabilityValueColumn;
    @FXML
    private TableView<KPITableRow> financialStabilityTable;
    @FXML
    private TableColumn<KPITableRow, String> financialStabilityKPIColumn;
    @FXML
    private TableColumn<KPITableRow, String> financialStabilityValueColumn;
    @FXML
    private TableView<KPITableRow> growthTable;
    @FXML
    private TableColumn<KPITableRow, String> growthKPIColumn;
    @FXML
    private TableColumn<KPITableRow, String> growthValueColumn;
    @FXML
    private TableView<KPITableRow> valuationTable;
    @FXML
    private TableColumn<KPITableRow, String> valuationKPIColumn;
    @FXML
    private TableColumn<KPITableRow, String> valuationValueColumn;
    private final ObservableList<KPITableRow> companyInformationKPIs = FXCollections.observableArrayList();
    private final ObservableList<KPITableRow> profitabilityKPIs = FXCollections.observableArrayList();
    private final ObservableList<KPITableRow> financialStabilityKPIs = FXCollections.observableArrayList();
    private final ObservableList<KPITableRow> growthKPIs = FXCollections.observableArrayList();
    private final ObservableList<KPITableRow> valuationKPIs = FXCollections.observableArrayList();
    private final PropertyValueFactory<KPITableRow, String> kpiPropertyValueFactory = new PropertyValueFactory<>("kpi");
    private final PropertyValueFactory<KPITableRow, String> valuePropertyValueFactory = new PropertyValueFactory<>("value");

    /**
     * Constructor for UiPresenter. Initializes the model with necessary crawlers and strategy and sets up formatting utilities.
     */
    public UiPresenter() {
        this.uiModel = new UiModel(new MainStrategy(), new CompanyInformationCrawler(), new QuoteDataCrawler());
    }

    /**
     * Initializes JavaFX components, particularly setting up the table views with proper data handling for displaying KPIs.
     */
    @FXML
    public void initialize() {
        initializeTables();
    }

    /**
     * Initializes JavaFX components, particularly setting up the table views with proper data handling for displaying KPIs.
     *
     * @param actionEvent The fxml event to be handled
     */
    @FXML
    public void handleSubmit(ActionEvent actionEvent) {
        String searchString = searchField.getText().trim();
        Optional<List<StockSymbol>> stockSymbolsOptional = uiModel.getCompanySearch(searchString);
        if (stockSymbolsOptional.isEmpty()) {
            displayAlert(Alert.AlertType.ERROR, "Error finding Company", "Error finding Company", "There was an error while searching the company");
            return;
        }
        List<StockSymbol> stockSymbols = stockSymbolsOptional.get();
        if (stockSymbols.isEmpty()) {
            displayAlert(Alert.AlertType.WARNING, "Error finding Company", "Error finding Company", "No Company found with Search Term: " + searchString);
            return;
        }
        fetchStockData(stockSymbols.getFirst());
    }

    /**
     * Fetches and displays detailed stock data for a given stock symbol.
     *
     * @param stockSymbol the stock symbol of the company to fetch data for
     */
    private void fetchStockData(StockSymbol stockSymbol) {
        String tickerSymbol = stockSymbol.symbol();
        Optional<CompanyKPIs> companyKPIs = uiModel.getCompanyKPIs(tickerSymbol);
        Optional<GrowthKPIs> growthKPIs = uiModel.getGrowthKPIs(tickerSymbol);
        Optional<CompanyRatios> companyRatios = uiModel.getRatios(tickerSymbol);
        Optional<SimpleStockQuote> stockQuote = uiModel.getQuoteShort(tickerSymbol);

        if (companyKPIs.isPresent() && growthKPIs.isPresent() && companyRatios.isPresent() && stockQuote.isPresent()) {
            KPICollection kpiCollection = new KPICollection(companyKPIs.get(), companyRatios.get(), growthKPIs.get());
            StrategyResult strategyResult = uiModel.getStrategyResult(kpiCollection);
            setStockInformationData(kpiCollection, strategyResult, stockQuote.get(), stockSymbol);
        } else {
            displayAlert(Alert.AlertType.ERROR, "Error retrieving Company Data", "Error retrieving Company Data", "Error retrieving Company Data from " + tickerSymbol);
        }
    }

    /**
     * Sets the data for various fields and tables based on the fetched KPIs and stock quote.
     *
     * @param kpiCollection the collection of KPIs for the selected company
     * @param strategyResult the result of applying the strategy on the KPIs
     * @param stockQuote the stock quote data for the selected company
     * @param stockSymbol the stock symbol of the selected company
     */
    private void setStockInformationData(KPICollection kpiCollection, StrategyResult strategyResult, SimpleStockQuote stockQuote, StockSymbol stockSymbol) {
        currentCompany.setText(TextUtil.getCompanyTitle(stockSymbol));
        setRecommendationResults(strategyResult);
        clearTableData();
        setTableData(kpiCollection, stockQuote);
    }

    /**
     * Sets the recommendation results in the user interface based on the given strategy result.
     * This method updates text fields related to different aspects of the stock recommendation,
     * such as profitability, growth, stability, and valuation, displaying numerical ratings for each.
     *
     * @param strategyResult the strategy result object containing recommendations and ratings
     */
    private void setRecommendationResults(StrategyResult strategyResult) {
        recommendationTextField.setText(strategyResult.recommendation().toString());
        recommendationProfitablilityTextField.setText(strategyResult.profitability() + "/10");
        recommendationGrowthTextField.setText(strategyResult.growth() + "/10");
        recommendationStabilityTextField.setText(strategyResult.stability() + "/10");
        recommendationValuationTextField.setText(strategyResult.valuation() + "/10");
    }

    /**
     * Displays an alert dialog.
     *
     * @param alertType the type of alert
     * @param title the title of the alert dialog
     * @param header the header text of the alert dialog
     * @param content the content text of the alert dialog
     */
    private void displayAlert(Alert.AlertType alertType, String title, String header, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    /**
     * Clears the data from all KPI tables.
     */
    private void clearTableData() {
        companyInformationKPIs.clear();
        profitabilityKPIs.clear();
        financialStabilityKPIs.clear();
        growthKPIs.clear();
        valuationKPIs.clear();
    }

    /**
     * Initializes the table views and sets up their data handling.
     */
    private void initializeTables() {
        informationKPIColumn.setCellValueFactory(kpiPropertyValueFactory);
        informationValueColumn.setCellValueFactory(valuePropertyValueFactory);
        companyInformationTable.setItems(companyInformationKPIs);

        profitabilityKPIColumn.setCellValueFactory(kpiPropertyValueFactory);
        profitabilityValueColumn.setCellValueFactory(valuePropertyValueFactory);
        profitabilityTable.setItems(profitabilityKPIs);

        financialStabilityKPIColumn.setCellValueFactory(kpiPropertyValueFactory);
        financialStabilityValueColumn.setCellValueFactory(valuePropertyValueFactory);
        financialStabilityTable.setItems(financialStabilityKPIs);

        growthKPIColumn.setCellValueFactory(kpiPropertyValueFactory);
        growthValueColumn.setCellValueFactory(valuePropertyValueFactory);
        growthTable.setItems(growthKPIs);

        valuationKPIColumn.setCellValueFactory(kpiPropertyValueFactory);
        valuationValueColumn.setCellValueFactory(valuePropertyValueFactory);
        valuationTable.setItems(valuationKPIs);
    }

    /**
     * Sets data into the table views based on provided KPIs and a stock quote.
     *
     * @param kpis the KPIs of the selected company
     * @param stockQuote the stock quote of the selected company
     */
    private void setTableData(KPICollection kpis, SimpleStockQuote stockQuote) {
        companyInformationKPIs.setAll(FXCollections.observableArrayList(
            new KPITableRow("Symbol", stockQuote.symbol()),
            new KPITableRow("Share Price", TextUtil.roundToDecimalPlaces(stockQuote.price())),
            new KPITableRow("Market Cap", TextUtil.formatLargeNumber(kpis.companyKPIs().marketCapTTM())),
            new KPITableRow("Enterprise Value", TextUtil.formatLargeNumber(kpis.companyKPIs().enterpriseValueTTM())),
            new KPITableRow("Price / Earnings", TextUtil.roundToDecimalPlaces(kpis.companyKPIs().peRatioTTM())),
            new KPITableRow("Dividend Yield", TextUtil.formatToPercentage(kpis.companyKPIs().dividendYieldTTM())),
            new KPITableRow("Dividend per Share", TextUtil.roundToDecimalPlaces(kpis.companyKPIs().dividendPerShareTTM()))
        ));
        profitabilityKPIs.setAll(FXCollections.observableArrayList(
            new KPITableRow("Gross Profit Margin", TextUtil.formatToPercentage(kpis.companyRatios().grossProfitMarginTTM())),
            new KPITableRow("Operating Profit Margin", TextUtil.formatToPercentage(kpis.companyRatios().operatingProfitMarginTTM())),
            new KPITableRow("Pre Tax Profit Margin", TextUtil.formatToPercentage(kpis.companyRatios().pretaxProfitMarginTTM())),
            new KPITableRow("Net Income Margin", TextUtil.formatToPercentage(kpis.companyRatios().netProfitMarginTTM())),
            new KPITableRow("Return on Equity", TextUtil.formatToPercentage(kpis.companyRatios().returnOnEquityTTM())),
            new KPITableRow("Return on Capital Employed", TextUtil.formatToPercentage(kpis.companyRatios().returnOnCapitalEmployedTTM())),
            new KPITableRow("Return on Assets", TextUtil.formatToPercentage(kpis.companyRatios().returnOnAssetsTTM())),
            new KPITableRow("Return on Invested Capital", TextUtil.formatToPercentage(kpis.companyKPIs().roicTTM()))
        ));
        financialStabilityKPIs.setAll(FXCollections.observableArrayList(
            new KPITableRow("Debt / Equity", TextUtil.roundToDecimalPlaces(kpis.companyRatios().debtEquityRatioTTM())),
            new KPITableRow("Debt / Assets", TextUtil.roundToDecimalPlaces(kpis.companyKPIs().debtToAssetsTTM())),
            new KPITableRow("Cash Flow / Debt Ratio", TextUtil.roundToDecimalPlaces(kpis.companyRatios().cashFlowToDebtRatioTTM())),
            new KPITableRow("Interest Coverage", TextUtil.roundToDecimalPlaces(kpis.companyRatios().interestCoverageTTM())),
            new KPITableRow("Current Ratio", TextUtil.roundToDecimalPlaces(kpis.companyRatios().currentRatioTTM())),
            new KPITableRow("Net Debt / EBITDA", TextUtil.roundToDecimalPlaces(kpis.companyKPIs().netDebtToEBITDATTM())),
            new KPITableRow("Dividend Payout Ratio", TextUtil.formatToPercentage(kpis.companyKPIs().payoutRatioTTM()))
        ));
        growthKPIs.setAll(FXCollections.observableArrayList(
            new KPITableRow("10 Years Revenue Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().tenYRevenueGrowthPerShare())),
            new KPITableRow("5 Years Revenue Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().fiveYRevenueGrowthPerShare())),
            new KPITableRow("3 Years Revenue Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().threeYRevenueGrowthPerShare())),
            new KPITableRow("10 Years Operating Cash Flow Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().tenYOperatingCFGrowthPerShare())),
            new KPITableRow("5 Years Operating Cash Flow Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().fiveYOperatingCFGrowthPerShare())),
            new KPITableRow("3 Years Operating Cash Flow Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().threeYOperatingCFGrowthPerShare())),
            new KPITableRow("10 Years Net Income Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().tenYNetIncomeGrowthPerShare())),
            new KPITableRow("5 Years Net Income Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().fiveYNetIncomeGrowthPerShare())),
            new KPITableRow("3 Years Net Income Growth per Share", TextUtil.formatToPercentage(kpis.growthKPIs().threeYNetIncomeGrowthPerShare())),
            new KPITableRow("Revenue Growth (TTM)", TextUtil.formatToPercentage(kpis.growthKPIs().revenueGrowth())),
            new KPITableRow("Free Cash Flow Growth (TTM)", TextUtil.formatToPercentage(kpis.growthKPIs().freeCashFlowGrowth())),
            new KPITableRow("Operating Cash Flow Growth (TTM)", TextUtil.formatToPercentage(kpis.growthKPIs().operatingCashFlowGrowth())),
            new KPITableRow("Earnings per Share Growth (TTM)", TextUtil.formatToPercentage(kpis.growthKPIs().epsgrowth())),
            new KPITableRow("EBIT Growth (TTM)", TextUtil.formatToPercentage(kpis.growthKPIs().ebitgrowth()))
        ));
        valuationKPIs.setAll(FXCollections.observableArrayList(
            new KPITableRow("Price / Free Cash Flow", TextUtil.roundToDecimalPlaces(kpis.companyRatios().priceToFreeCashFlowsRatioTTM())),
            new KPITableRow("Price / Earnings", TextUtil.roundToDecimalPlaces(kpis.companyRatios().peRatioTTM())),
            new KPITableRow("Price / Sales", TextUtil.roundToDecimalPlaces(kpis.companyRatios().priceToSalesRatioTTM())),
            new KPITableRow("Price / Book", TextUtil.roundToDecimalPlaces(kpis.companyRatios().priceToBookRatioTTM())),
            new KPITableRow("EV / Operating Cash Flow", TextUtil.roundToDecimalPlaces(kpis.companyKPIs().evToOperatingCashFlowTTM())),
            new KPITableRow("EV / Free Cash Flow", TextUtil.roundToDecimalPlaces(kpis.companyKPIs().evToFreeCashFlowTTM())),
            new KPITableRow("PEG Ratio", TextUtil.roundToDecimalPlaces(kpis.companyRatios().pegRatioTTM())),
            new KPITableRow("Dividend Yield", TextUtil.formatToPercentage(kpis.companyKPIs().dividendYieldTTM()))
        ));
    }

}
