package ch.zhaw.it.pm2.financealgorithm.crawler;

import ch.zhaw.it.pm2.financealgorithm.dto.SimpleStockQuote;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * This class extends the FinancialModellingPrepHttpClient and is specifically designed to fetch quick stock quote data.
 * It provides a method to retrieve a simple stock quote for a specific symbol from the Financial Modeling Prep API.
 */
public class QuoteDataCrawler extends FinancialModellingPrepHttpClient {
    private static final Logger logger = Logger.getLogger(FinancialModellingPrepHttpClient.class.getName());

    /**
     * Retrieves a quick stock quote for a specified stock symbol. The result is wrapped in an Optional.
     * If the API call is successful and returns data, the Optional contains a SimpleStockQuote object; otherwise, it's empty.
     * The method handles HTTP request and response, checking the status code for success, and parsing the JSON response into
     * a SimpleStockQuote object.
     *
     * @param symbol The stock symbol for which to fetch the quote.
     * @return Optional containing a SimpleStockQuote if successful, otherwise an empty Optional due to failure in API call
     * or response parsing.
     */
    public Optional<SimpleStockQuote> getQuoteShort(String symbol) {
        Objects.requireNonNull(symbol);

        String searchString = String.format("/quote-short/%s?apikey=%s", encodeString(symbol), API_KEY);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + searchString))
            .version(HttpClient.Version.HTTP_2).GET().build();

        HttpResponse<String> response;
        try {
            response = super.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == HTTP_SUCCESS_STATUS_CODE) {
                String jsonResponse = response.body();
                List<SimpleStockQuote> quotes = new Gson().fromJson(jsonResponse, new TypeToken<List<SimpleStockQuote>>(){}.getType());
                return quotes.stream().findFirst();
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
