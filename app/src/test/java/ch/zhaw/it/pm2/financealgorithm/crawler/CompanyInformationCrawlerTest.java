package ch.zhaw.it.pm2.financealgorithm.crawler;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

class CompanyInformationCrawlerTest {
    @Test
    void testSearchCompanyThrowsExceptionIfGivenNullArgument() {
        CompanyInformationCrawler companyInformationCrawler = new CompanyInformationCrawler();

        assertThrows(NullPointerException.class, () -> companyInformationCrawler.searchCompany(null));
    }

    @Test
    void testGetCompanyKPIsThrowsExceptionIfGivenNullArgument() {
        CompanyInformationCrawler companyInformationCrawler = new CompanyInformationCrawler();

        assertThrows(NullPointerException.class, () -> companyInformationCrawler.getCompanyKPIs(null));
    }

    @Test
    void testGetRatiosThrowsExceptionIfGivenNullArgument() {
        CompanyInformationCrawler companyInformationCrawler = new CompanyInformationCrawler();

        assertThrows(NullPointerException.class, () -> companyInformationCrawler.getRatios(null));
    }

    @Test
    void testGetCompanyGrowthKPIsThrowsExceptionIfGivenNullArgument() {
        CompanyInformationCrawler companyInformationCrawler = new CompanyInformationCrawler();

        assertThrows(NullPointerException.class, () -> companyInformationCrawler.getGrowthKPIs(null));
    }

    @Test
    void testSearchCompanyReturnsEmptyIfStatusCodeIsNot200() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(500);

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.searchCompany("").isEmpty());
    }

    @Test
    void testGetCompanyKPIsReturnsEmptyIfStatusCodeIsNot200() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(500);

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.getCompanyKPIs("").isEmpty());
    }

    @Test
    void testGetRatiosReturnsEmptyIfStatusCodeIsNot200() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(500);

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.getRatios("").isEmpty());
    }

    @Test
    void testGetCompanyGrowthKPIsReturnsEmptyIfStatusCodeIsNot200() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(500);

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.getCompanyKPIs("").isEmpty());
    }

    @Test
    void testSearchCompanyReturnsEmptyIfResponseContainsEmptyList() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(200);
        Mockito.when(response.body()).thenReturn("[]");

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.searchCompany("").isEmpty());
    }

    @Test
    void testGetCompanyKPIsReturnsEmptyIfResponseContainsEmptyList() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(200);
        Mockito.when(response.body()).thenReturn("[]");

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.getCompanyKPIs("").isEmpty());
    }

    @Test
    void testGetRatiosReturnsEmptyIfResponseContainsEmptyList() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(200);
        Mockito.when(response.body()).thenReturn("[]");

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.getRatios("").isEmpty());
    }

    @Test
    void testGetCompanyGrowthKPIsReturnsEmptyIfResponseContainsEmptyList() throws IOException, InterruptedException {
        HttpResponse response = Mockito.mock(HttpResponse.class);
        Mockito.when(response.statusCode()).thenReturn(200);
        Mockito.when(response.body()).thenReturn("[]");

        CompanyInformationCrawler crawler = setupCrawlerWithCustomResponse(response);

        assertTrue(crawler.getCompanyKPIs("").isEmpty());
    }

    private CompanyInformationCrawler setupCrawlerWithCustomResponse(HttpResponse response) throws IOException, InterruptedException {
        HttpClient client = Mockito.mock(HttpClient.class);

        Mockito.when(client.send(Mockito.any(), Mockito.any())).thenReturn(response);

        try (MockedStatic<HttpClient> httpClient = Mockito.mockStatic(HttpClient.class)) {
            httpClient
                .when(HttpClient::newHttpClient)
                .thenReturn(client);

            return new CompanyInformationCrawler();
        }
    }
}