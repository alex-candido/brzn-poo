package br.com.brzn.controller.api;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.startsWith;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.repository.EventRepository;
import br.com.brzn.support.SeedData;

@SpringBootTest
@org.springframework.context.annotation.Import(br.com.brzn.support.CleanDatabaseConfig.class)
@AutoConfigureMockMvc
@Transactional
class ApiTest {

	@Autowired MockMvc mvc;
	@Autowired EventRepository events;

	String code(String slug) {
		return events.findAll().stream().filter(e -> e.getSlug().equals(slug)).findFirst().orElseThrow().getCode();
	}

	@Test
	void shouldSearchVenuesWithoutExposingIds() throws Exception {
		mvc.perform(get("/api/v1/venues?neighborhood=aldeota&event=" + code("fortaleza-x-ceara")))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.venues", hasSize(SeedData.venuesShowing("fortaleza-x-ceara").size())))
				.andExpect(jsonPath("$.venues[0].neighborhood").value("Aldeota"))
				.andExpect(content().string(not(containsString("\"id\""))));
	}

	@Test
	void shouldReturnProblemDetailForUnknownVenue() throws Exception {
		mvc.perform(get("/api/v1/venues/nao-existe"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.code").value("venue.not-found"))
				.andExpect(jsonPath("$.detail").value("Local não encontrado."));
	}

	@Test
	void shouldReturn400ForInvalidType() throws Exception {
		mvc.perform(get("/api/v1/venues?type=CASSINO")).andExpect(status().isBadRequest());
	}

	@Test
	void shouldManageCatalog() throws Exception {
		String url = "/api/v1/venues/novos-boemios/screenings";
		mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON)
				.content("{\"eventCode\":\"" + code("fortaleza-x-sport") + "\"}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.displayTitle").value("Fortaleza x Sport"));
		mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON)
				.content("{\"eventCode\":\"" + code("fortaleza-x-sport") + "\"}"))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.code").value("screening.duplicate"));
		mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON)
				.content("{\"eventCode\":\"" + code("sao-paulo-x-gremio") + "\"}"))
				.andExpect(status().isUnprocessableContent())
				.andExpect(jsonPath("$.code").value("screening.event.started"));
		mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content("{\"eventCode\":\"\"}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void shouldServeSiteEndpoints() throws Exception {
		mvc.perform(get("/api/v1/search?q=ceara")).andExpect(status().isOk())
				.andExpect(jsonPath("$.groups[0].title").value("Times"))
				.andExpect(jsonPath("$.groups[0].hits[0].title").value("Ceará"));
		mvc.perform(get("/api/v1/search-options?neighborhood=meireles&amenities=wifi")).andExpect(status().isOk())
				.andExpect(jsonPath("$.neighborhoods[?(@.slug == 'meireles')].selected").value(true))
				.andExpect(jsonPath("$.amenities[?(@.slug == 'wifi')].selected").value(true));
		mvc.perform(get("/api/v1/navigation")).andExpect(status().isOk())
				.andExpect(jsonPath("$.sports[0].label").value("Futebol"))
				.andExpect(jsonPath("$.neighborhoods[0].href").value(startsWith("/venues?region=fortaleza&neighborhood=")));
		// só as regiões ativas: Recife existe no seed, mas está desligada
		mvc.perform(get("/api/v1/regions")).andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].slug").value("fortaleza"))
				.andExpect(jsonPath("$[0].isDefault").value(true));
		mvc.perform(get("/api/v1/venues/boteco-do-mariano")).andExpect(status().isOk())
				.andExpect(jsonPath("$.neighborhoodHref").value("/venues?region=fortaleza&neighborhood=meireles"));
	}

	@Test
	void shouldReturnPanel() throws Exception {
		mvc.perform(get("/api/v1/events")).andExpect(status().isOk())
				.andExpect(jsonPath("$.sports[0].name").value("Futebol"));
	}
}
