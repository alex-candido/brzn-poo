package br.com.brzn.controller.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import br.com.brzn.model.Event;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.support.CleanDatabaseConfig;

/** As páginas renderizam (Pug), o HTMX recebe só o fragmento e o 404 vira página de erro. */
@SpringBootTest
@AutoConfigureMockMvc
@Import(CleanDatabaseConfig.class)
class PagesTest {

	@Autowired MockMvc mvc;
	@Autowired EventRepository events;

	record Page(int status, String body) {
	}

	Page open(MockHttpServletRequestBuilder request) throws Exception {
		var response = mvc.perform(request).andReturn().getResponse();
		return new Page(response.getStatus(), response.getContentAsString());
	}

	Event event(String slug) {
		return events.findAll().stream().filter(e -> e.getSlug().equals(slug)).findFirst().orElseThrow();
	}

	@Test
	void shouldRenderPanelAndItsHtmxFragment() throws Exception {
		Page home = open(get("/"));
		assertThat(home.status()).isEqualTo(200);
		assertThat(home.body()).contains("<html", "Como funciona", "Ver bares", "/events/");

		Page fragment = open(get("/?sport=mma&day=today").header("HX-Request", "true"));
		assertThat(fragment.body()).doesNotContain("<html").contains("id=\"event-panel\"");
	}

	@Test
	void shouldListVenuesShowingTheEvent() throws Exception {
		Event event = event("ufc-320");
		Page page = open(get("/events/" + event.getCode() + "/" + event.getSlug()));
		assertThat(page.status()).isEqualTo(200);
		assertThat(page.body()).contains("UFC 320: Pereira x Ankalaev", "Bulls Beer House", "data-marker")
				.doesNotContain("Novos Bo");

		Page filtered = open(get("/events/" + event.getCode() + "/x?amenities=big_screen").header("HX-Request", "true"));
		assertThat(filtered.body()).doesNotContain("<html").contains("id=\"search\"");
	}

	@Test
	void shouldRenderVenuesAndVenuePage() throws Exception {
		assertThat(open(get("/venues?neighborhood=meireles")).body()).contains("perto de Meireles", "Hoots Gastropub");
		assertThat(open(get("/venues/brewstone-pub")).body()).contains("Brewstone Pub", "Como chegar", "Lakers");
	}

	@Test
	void shouldRenderErrorPages() throws Exception {
		Page unknownVenue = open(get("/venues/nao-existe"));
		assertThat(unknownVenue.status()).isEqualTo(404);
		assertThat(unknownVenue.body()).contains("Local n");

		assertThat(open(get("/events/ZZZZZZZZ/x")).status()).isEqualTo(404);
		assertThat(open(get("/venues?type=CASSINO")).status()).isEqualTo(400);
	}
}
