package br.com.brzn.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.dto.VenueCard;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.exception.NotFoundException;
import br.com.brzn.model.VenueType;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.support.CleanDatabaseConfig;
import br.com.brzn.support.SeedData;

/** Busca, página do local e painel sobre os dados do seed. */
@SpringBootTest
@Import(CleanDatabaseConfig.class)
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

	/** Procura o card de um bar percorrendo as páginas da busca. */
	VenueCard card(String slug) {
		for (int page = 0; page < 10; page++) {
			var result = search.search(new VenueSearchParams(null, "centro", null, null, null, null, null, null, null, null, page), null);
			var found = result.venues().stream().filter(c -> c.slug().equals(slug)).findFirst();
			if (found.isPresent()) return found.get();
			if (!result.hasMore()) break;
		}
		throw new AssertionError("bar não encontrado: " + slug);
	}

	@Test
	void shouldSortByDistanceFromNeighborhood() {
		var result = search.search(from("aldeota"), null);
		assertThat(result.originLabel()).isEqualTo("Aldeota");
		assertThat(result.venues().getFirst().neighborhood()).isEqualTo("Aldeota");
		assertThat(result.venues()).extracting(VenueCard::distanceKm).isSorted();
	}

	@Test
	void shouldFallBackToDefaultOriginWithIncompleteLocation() {
		var result = search.search(new VenueSearchParams("xyz", -3.7, null, null, null), null);
		assertThat(result.originLabel()).isEqualTo("Fortaleza e região");
		assertThat(result.total()).isEqualTo(SeedData.venueCount());
		assertThat(result.venues()).hasSize(VenueSearchService.PAGE_SIZE);
		assertThat(result.hasMore()).isTrue();
	}

	@Test
	void shouldFilterByEventTypeAndAmenities() {
		String fortalezaCeara = code("fortaleza-x-ceara");
		assertThat(search.search(from("aldeota"), fortalezaCeara).venues()).extracting(VenueCard::slug)
				.containsExactlyInAnyOrderElementsOf(SeedData.venuesShowing("fortaleza-x-ceara"));

		Set<String> withScreen = new HashSet<>(SeedData.venuesShowing("fortaleza-x-ceara"));
		withScreen.retainAll(SeedData.venuesWithAmenity("big_screen"));
		assertThat(search.search(new VenueSearchParams(null, null, null, null, Set.of("big_screen")), fortalezaCeara)
				.venues()).extracting(VenueCard::slug).containsExactlyInAnyOrderElementsOf(withScreen);

		assertThat(search.search(new VenueSearchParams(null, null, null, VenueType.BREWERY, null), null).venues())
				.extracting(VenueCard::slug).containsExactlyInAnyOrderElementsOf(SeedData.venuesOfType("BREWERY"));
	}

	@Test
	void shouldAttachNextScreeningWithLiveBadge() {
		FixtureSummary next = card("mago-dos-drinks").nextScreening();
		assertThat(next.displayTitle()).isEqualTo("São Paulo x Grêmio");
		assertThat(next.live()).isTrue();
		assertThat(card("novos-boemios").nextScreening()).isNull();
	}

	@Test
	void shouldBuildVenueDetailOrThrow() {
		var detail = venueService.detail("brewstone-pub");
		assertThat(detail.typeLabel()).isEqualTo("Cervejaria");
		assertThat(detail.upcoming()).extracting(FixtureSummary::displayTitle).containsExactly(
				"Los Angeles Lakers x Boston Celtics", "UFC 320: Pereira x Ankalaev", "GP de São Paulo · Interlagos");
		assertThatThrownBy(() -> venueService.detail("nao-existe")).isInstanceOf(NotFoundException.class);
	}

	@Test
	void shouldBuildPanelWithSportTabsAndFallbacks() {
		var panel = eventService.panel(null, "ontem");
		assertThat(panel.sports()).extracting(t -> t.name()).containsExactly("Futebol", "MMA", "Fórmula 1", "Basquete");
		// padrão: Destaques, com todos os esportes da semana em ordem de horário
		assertThat(panel.selectedSport()).isNull();
		assertThat(panel.selectedDay()).isEqualTo("highlights");
		assertThat(panel.fixtures()).hasSizeGreaterThan(5)
				.extracting(f -> f.startsAt()).isSorted();
		assertThat(panel.fixtures()).extracting(f -> f.sportName()).contains("Futebol", "MMA", "Fórmula 1");

		var f1Today = eventService.panel("f1", "today");
		assertThat(f1Today.fixtures()).isEmpty();
		assertThat(f1Today.nextDayWithEvents()).isNotNull();
	}
}
