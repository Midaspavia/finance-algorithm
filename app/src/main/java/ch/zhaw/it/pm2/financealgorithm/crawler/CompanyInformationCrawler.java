package ch.zhaw.it.pm2.financealgorithm.crawler;

import ch.zhaw.it.pm2.financealgorithm.dto.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * This class serves as a crawler for company information, extending a base HTTP client class
 * for financial modeling prep APIs. It includes methods to search for company stock symbols,
 * retrieve company key performance indicators (KPIs), growth KPIs, and ratios.
 */
public class CompanyInformationCrawler extends FinancialModellingPrepHttpClient {
    private static final Logger logger = Logger.getLogger(FinancialModellingPrepHttpClient.class.getName());

    /**
     * Searches for company stock symbols based on a given search term. Returns a list of StockSymbol objects wrapped in an Optional.
     * If the API call is successful and returns data, the Optional contains the list of symbols. Otherwise, it's empty.
     *
     * @param searchTerm The term used to search for the company symbols.
     * @return Optional containing a list of StockSymbol objects if successful, otherwise an empty Optional.
     */
    public Optional<List<StockSymbol>> searchCompany(String searchTerm) {
        Objects.requireNonNull(searchTerm);

        String searchString = String.format("/search?apikey=%s&query=%s&limit=10", API_KEY, encodeString(searchTerm));
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + searchString))
            .version(HttpClient.Version.HTTP_2)
            .GET()
            .build();

        HttpResponse<String> response;
        try {
            response = super.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == HTTP_SUCCESS_STATUS_CODE) {
                String jsonResponse = response.body();
                List<StockSymbol> symbols = new Gson().fromJson(jsonResponse, new TypeToken<List<StockSymbol>>(){}.getType());

                if (symbols.isEmpty()) return Optional.empty();

                return Optional.of(symbols);
            } else {
                logger.warning("API did not return a valid response");
                return Optional.empty();
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.WARNING, "Exception caught while calling external API", e);
            return Optional.empty();
        }
    }

    /**
     * Retrieves company key performance indicators (KPIs) based on a given stock symbol. Returns a CompanyKPIs object wrapped in an Optional.
     * If the API call is successful and returns data, the Optional contains the KPIs. Otherwise, it's empty.
     *
     * @param symbol The stock symbol used to retrieve the company KPIs.
     * @return Optional containing a CompanyKPIs object if successful, otherwise an empty Optional.
     */
    public Optional<CompanyKPIs> getCompanyKPIs(String symbol) {
        Objects.requireNonNull(symbol);

        String searchString = String.format("/key-metrics-ttm/%s?apikey=%s", encodeString(symbol), API_KEY);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + searchString))
            .version(HttpClient.Version.HTTP_2).GET().build();

        HttpResponse<String> response;
        try {
            response = super.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == HTTP_SUCCESS_STATUS_CODE) {
                String jsonResponse = response.body();
                List<CompanyKPIs> companyKPIsList = new Gson().fromJson(jsonResponse, new TypeToken<List<CompanyKPIs>>(){}.getType());
                return companyKPIsList.stream().findFirst();
            } else {
                logger.warning("API did not return a valid response");
                return Optional.empty();
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.WARNING, "Exception caught while calling external API", e);
            return Optional.empty();
        }
    }

    /**
     * Retrieves growth KPIs for a specified company symbol. The result is wrapped in an Optional.
     * If the API call is successful, the Optional contains the growth KPIs; otherwise, it's empty.
     *
     * @param symbol The stock symbol of the company to fetch growth KPIs for.
     * @return Optional containing GrowthKPIs if successful, otherwise an empty Optional.
     */
    public Optional<GrowthKPIs> getGrowthKPIs(String symbol) {
        Objects.requireNonNull(symbol);

        String searchString = String.format("/financial-growth/%s?apikey=%s&period=annual", encodeString(symbol), API_KEY);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + searchString))
            .version(HttpClient.Version.HTTP_2).GET().build();

        HttpResponse<String> response;
        try {
            response = super.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == HTTP_SUCCESS_STATUS_CODE) {
                String jsonResponse = response.body();
                List<GrowthKPIs> companyKPIsList = new Gson().fromJson(jsonResponse, new TypeToken<List<GrowthKPIs>>(){}.getType());
                return companyKPIsList.stream().findFirst();
            } else {
                logger.warning("API did not return a valid response");
                return Optional.empty();
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.WARNING, "Exception caught while calling external API", e);
            return Optional.empty();
        }
    }

    /**
     * Retrieves financial ratios for a specified company symbol. The result is wrapped in an Optional.
     * If the API call is successful, the Optional contains the ratios; otherwise, it's empty.
     *
     * @param symbol The stock symbol of the company to fetch the ratios for.
     * @return Optional containing CompanyRatios if successful, otherwise an empty Optional.
     */
    public Optional<CompanyRatios> getRatios(String symbol) {
        Objects.requireNonNull(symbol);

        String searchString = String.format("/ratios-ttm/%s?apikey=%s", encodeString(symbol), API_KEY);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + searchString))
            .version(HttpClient.Version.HTTP_2).GET().build();

        HttpResponse<String> response;
        try {
            response = super.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == HTTP_SUCCESS_STATUS_CODE) {
                String jsonResponse = response.body();
                List<CompanyRatios> companyRatiosList = new Gson().fromJson(jsonResponse, new TypeToken<List<CompanyRatios>>(){}.getType());
                return companyRatiosList.stream().findFirst();
            } else {
                logger.warning("API did not return a valid response");
                return Optional.empty();
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.WARNING, "Exception caught while calling external API", e);
            return Optional.empty();
        }
    }
}
