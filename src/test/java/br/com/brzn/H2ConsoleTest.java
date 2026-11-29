package br.com.brzn;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;

/** O console do H2 é um servlet à parte: só um servidor real (não o MockMvc) chega nele. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class H2ConsoleTest {

	@LocalServerPort
	int port;

	@Test
	void shouldServeH2Console() throws Exception {
		HttpResponse<String> response = HttpClient.newHttpClient().send(
				HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/h2-console/")).build(),
				HttpResponse.BodyHandlers.ofString());
		assertThat(response.statusCode()).isBetween(200, 399);
	}
}
