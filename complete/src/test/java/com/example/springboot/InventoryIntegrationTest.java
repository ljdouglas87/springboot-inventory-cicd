package com.example.springboot;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InventoryIntegrationTest {

    @LocalServerPort
    private int port;

    private HttpResponse<String> get(String path) throws Exception {
        return HttpClient.newHttpClient().send(
            HttpRequest.newBuilder(
                URI.create("http://localhost:" + port + path)
            ).GET().build(),
            HttpResponse.BodyHandlers.ofString()
        );
    }

    @Test
    void inventoryReturnsProducts() throws Exception {
        var response = get("/api/inventory");
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body())
            .contains("\"Laptop\"", "\"Keyboard\"", "\"Monitor\"");
    }

    @Test
    void versionIdentifiesApplication() throws Exception {
        var response = get("/api/version");
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body())
            .contains("\"springboot-inventory\"", "\"version\"");
    }

    @Test
    void healthIsUp() throws Exception {
        var response = get("/actuator/health");
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body()).contains("\"UP\"");
    }
}
