package ru.netology.springBootDemo;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterAll;
import org.testcontainers.containers.GenericContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SpringBootDemoApplicationTests {

	@Autowired
	private TestRestTemplate restTemplate;
	static GenericContainer devContainer;
	static GenericContainer prodContainer;

	@BeforeAll
	static void setUp() {
		devContainer = new GenericContainer<>("devapp:latest")
				.withExposedPorts(8080);
		devContainer.start();

		prodContainer = new GenericContainer<>("prodapp:latest")
				.withExposedPorts(8081);
		prodContainer.start();
	}

	@AfterAll
	static void tearDown() {
		if (devContainer != null) devContainer.stop();
		if (prodContainer != null) prodContainer.stop();
	}

	@Test
	void testDevApplicationResponse() {
		Integer port = devContainer.getMappedPort(8080);
		String url = "http://localhost:" + port + "/Desktop/target/springBootDemo-0.0.1-SNAPSHOT.jar";

		ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

		String expectedResponse = "Expected response for dev";
		assertEquals(expectedResponse, response.getBody());
	}

	@Test
	void testProdApplicationResponse() {
		Integer port = prodContainer.getMappedPort(8081);
		String url = "http://localhost:" + port + "/target/springBootDemo-0.0.1-SNAPSHOT.jar";

		ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
		
		String expectedResponse = "Expected response for prod";
		assertEquals(expectedResponse, response.getBody());
	}
}
