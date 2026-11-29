package br.com.brzn.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.brzn.dto.VenueCard;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.exception.NotFoundException;
import br.com.brzn.model.VenueType;
import br.com.brzn.repository.EventRepository;

/** Busca, página do local e painel sobre os dados do DevSeeder. */
@SpringBootTest
@org.springframework.context.annotation.Import(br.com.brzn.support.CleanDatabaseConfig.class)
class SearchAndPanelServiceTest {

	@Autowired VenueSearchService search;
	@Autowired VenueService venueService;
	@Autowired EventService eventService;
	@Autowired EventRepository events;

	String code(String slug) {
		return events.findAll().stream().filter(e -> e.getSlug().equals(slug)).findFirst().orElseThrow().getCode();
	}

	VenueSearchParams from(String neighborhood) {
		return new VenueSearchParams(neighborhood, null, null, null, null);
	}

	@Test
	void shouldSortByDistanceFromNeighborhood() {
		var result = search.search(from("aldeota"), null);
		assertThat(result.originLabel()).isEqualTo("Aldeota");
		assertThat(result.venues()).extracting(VenueCard::slug).startsWith("arena-sports-bar", "octogono-bar");
	}

	@Test
	void shouldFallBackToDefaultOriginWithIncompleteLocation() {
		var result = search.search(new VenueSearchParams("xyz", -3.7, null, null, null), null);
		assertThat(result.originLabel()).isEqualTo("Centro");
		assertThat(result.venues()).hasSize(8);
	}

	@Test
	void shouldFilterByEventTypeAndAmenities() {
		String fortalezaCeara = code("fortaleza-x-ceara");
		assertThat(search.search(from("aldeota"), fortalezaCeara).venues()).extracting(VenueCard::slug)
				.containsExactlyInAnyOrder("arena-sports-bar", "octogono-bar", "meireles-pub", "boteco-da-varjota");
		assertThat(search.search(new VenueSearchParams(null, null, null, null, Set.of("wifi")), fortalezaCeara).venues())
				.extracting(VenueCard::slug).containsExactlyInAnyOrder("arena-sports-bar", "octogono-bar", "meireles-pub");
		assertThat(search.search(new VenueSearchParams(null, null, null, VenueType.RESTAURANT, null), null).venues())
				.extracting(VenueCard::slug).containsExactlyInAnyOrder("cantina-iracema", "restaurante-do-centro");
	}

	@Test
	void shouldAttachNextScreeningWithLiveBadge() {
		var cards = search.search(from("aldeota"), null).venues();
		VenueCard arena = cards.stream().filter(c -> c.slug().equals("arena-sports-bar")).findFirst().orElseThrow();
		assertThat(arena.nextScreening().displayTitle()).isEqualTo("São Paulo x Grêmio");
		assertThat(arena.nextScreening().live()).isTrue();
		VenueCard centro = cards.stream().filter(c -> c.slug().equals("restaurante-do-centro")).findFirst().orElseThrow();
		assertThat(centro.nextScreening()).isNull();
	}

	@Test
	void shouldBuildVenueDetailOrThrow() {
		var detail = venueService.detail("octogono-bar");
		assertThat(detail.typeLabel()).isEqualTo("Bar");
		assertThat(detail.upcoming()).extracting(f -> f.displayTitle())
				.containsExactly("Fortaleza x Ceará", "UFC 320: Pereira x Ankalaev");
		assertThatThrownBy(() -> venueService.detail("nao-existe")).isInstanceOf(NotFoundException.class);
	}

	@Test
	void shouldBuildPanelWithSportTabsAndFallbacks() {
		var panel = eventService.panel(null, "ontem");
		assertThat(panel.sports()).extracting(t -> t.name()).containsExactly("Futebol", "MMA", "Fórmula 1");
		assertThat(panel.selectedSport()).isEqualTo("futebol");
		assertThat(panel.selectedDay()).isEqualTo("today");

		var f1Today = eventService.panel("f1", "today");
		assertThat(f1Today.groups()).isEmpty();
		assertThat(f1Today.nextDayWithEvents()).isNotNull();
	}
}
