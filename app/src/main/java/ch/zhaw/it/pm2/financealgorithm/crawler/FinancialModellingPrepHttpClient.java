package ch.zhaw.it.pm2.financealgorithm.crawler;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;

/**
 * This class serves as a base HTTP client for financial modeling prep APIs.
 * It includes a constant API key and base URL, as well as an HttpClient instance.
 */
public abstract class FinancialModellingPrepHttpClient {

    /**
     * API key for accessing the Financial Modeling Prep API. Ensure this key remains secure and not exposed in production.
     */
    protected final static String API_KEY = System.getenv().getOrDefault("FMP_API_KEY", "");

    /**
     * Base URL for the Financial Modeling Prep API.
     */
    protected final static String BASE_URL = "https://financialmodelingprep.com/api/v3";

    /**
     *  HTTP Response code for successful API returns.
     */
    protected final static int HTTP_SUCCESS_STATUS_CODE = 200;

    /**
     *  Charset for encoding and decoding strings.
     */
    private final static String CHARSET = StandardCharsets.UTF_8.toString();

    /**
     * Shared HttpClient instance for making HTTP requests. This client is configured with default settings.
     */
    protected final HttpClient httpClient;

    /**
     * Initializes the HTTP client for financial modeling prep APIs.
     */
    public FinancialModellingPrepHttpClient() {
        httpClient = HttpClient.newHttpClient();
    }

    /**
     * Encodes a string using the UTF-8 charset.
     *
     * @param string The string to encode
     * @return The encoded string
     */
    protected String encodeString(String string) {
        try {
            return URLEncoder.encode(string, CHARSET);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException("Unsupported encoding: " + CHARSET, e);
        }
    }
}
