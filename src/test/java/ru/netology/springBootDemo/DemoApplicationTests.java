package ru.netology.springBootDemo;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
public class DemoApplicationTests {

    @Container
    public static GenericContainer<?> devContainer = new GenericContainer<>("devapp")
            .withExposedPorts(8080);

    @Container
    public static GenericContainer<?> prodContainer = new GenericContainer<>("prodapp")
            .withExposedPorts(8081);

    private final RestTemplate restTemplate = new RestTemplate();

    @Test
    void testDevProfile() {
        Integer port = devContainer.getMappedPort(8080);
        String url = "http://localhost:" + port;
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        assertEquals("Hello from DEV!", response.getBody());
    }

    @Test
    void testProdProfile() {
        Integer port = prodContainer.getMappedPort(8081);
        String url = "http://localhost:" + port;
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        assertEquals("Hello from PROD!", response.getBody());
    }
}

