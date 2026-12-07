package ch.zhaw.it.pm2.financealgorithm.crawler;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

class QuoteDataCrawlerTest {
    @Test
    void testSearchCompanyThrowsExceptionIfGivenNullArgument() {
        QuoteDataCrawler quoteDataCrawler = new QuoteDataCrawler();

        assertThrows(NullPointerException.class, () -> quoteDataCrawler.getQuoteShort(null));
    }

    @Test
    void testSearchCompanyReturnsEmptyIfStatusCodeIsNot200() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(500);

        QuoteDataCrawler crawler = setupQuoteDataCrawlerWithCustomResponse(response);

        assertTrue(crawler.getQuoteShort("").isEmpty());
    }

    @Test
    void testSearchCompanyReturnsEmptyIfResponseContainsEmptyList() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(200);
        Mockito.when(response.body()).thenReturn("[]");

        QuoteDataCrawler crawler = setupQuoteDataCrawlerWithCustomResponse(response);

        assertTrue(crawler.getQuoteShort("").isEmpty());
    }

    private QuoteDataCrawler setupQuoteDataCrawlerWithCustomResponse(HttpResponse response) throws IOException, InterruptedException {
        HttpClient client = Mockito.mock(HttpClient.class);

        Mockito.when(client.send(Mockito.any(), Mockito.any())).thenReturn(response);

        try (MockedStatic<HttpClient> httpClient = Mockito.mockStatic(HttpClient.class)) {
            httpClient
                .when(HttpClient::newHttpClient)
                .thenReturn(client);

            return new QuoteDataCrawler();
        }
    }
}