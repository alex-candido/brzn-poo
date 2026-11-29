package br.com.brzn;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;


@SpringBootTest
@org.springframework.context.annotation.Import(br.com.brzn.support.CleanDatabaseConfig.class)
@AutoConfigureMockMvc
class SmokeTest {

	@Autowired
	MockMvc mvc;

	@Test
	void shouldRenderHomeWithPug() throws Exception {
		mvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().contentType("text/html;charset=UTF-8"))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Onde assistir o jogo hoje?")));
	}

	@Test
	void shouldServeOpenApiDocs() throws Exception {
		mvc.perform(get("/v3/api-docs")).andExpect(status().isOk());
	}
}
