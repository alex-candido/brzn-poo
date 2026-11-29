package br.com.brzn.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.model.Event;
import br.com.brzn.repository.VenueRepository.VenueDistance;

/** Migrations + entidades + seed + a busca por distância no PostGIS. */
@SpringBootTest
@org.springframework.context.annotation.Import(br.com.brzn.support.CleanDatabaseConfig.class)
@Transactional
class SeedAndSearchQueryTest {

	// Centro da Aldeota
	static final double LAT = -3.7365, LNG = -38.4980;

	@Autowired VenueRepository venues;
	@Autowired EventRepository events;

	List<String> slugs(List<VenueDistance> result) {
		var ids = result.stream().map(VenueDistance::getVenueId).toList();
		var byId = venues.findAllWithPlaceAndAmenities(ids).stream()
				.collect(java.util.stream.Collectors.toMap(v -> v.getId(), v -> v.getSlug()));
		return ids.stream().map(byId::get).toList();
	}

	Event event(String slug) {
		return events.findAll().stream().filter(e -> e.getSlug().equals(slug)).findFirst().orElseThrow();
	}

	@Test
	void shouldOrderPublicVenuesByDistance() {
		List<String> result = slugs(venues.searchPublic(LAT, LNG, null, null));
		assertThat(result).hasSize(8);
		assertThat(result.subList(0, 2)).containsExactly("arena-sports-bar", "octogono-bar");
		assertThat(result.getLast()).isIn("bar-do-ze", "cervejaria-benfica");
	}

	@Test
	void shouldFilterByEventInCatalog() {
		Event fortalezaCeara = event("fortaleza-x-ceara");
		assertThat(slugs(venues.searchPublic(LAT, LNG, null, fortalezaCeara.getId())))
				.containsExactlyInAnyOrder("arena-sports-bar", "octogono-bar", "meireles-pub", "boteco-da-varjota");
	}

	@Test
	void shouldFilterByType() {
		assertThat(slugs(venues.searchPublic(LAT, LNG, "RESTAURANT", null)))
				.containsExactlyInAnyOrder("cantina-iracema", "restaurante-do-centro");
	}

	@Test
	void shouldBuildDisplayTitleFromCompetitorsOrTitle() {
		assertThat(events.findByCode(event("fortaleza-x-ceara").getCode()).orElseThrow().getDisplayTitle())
				.isEqualTo("Fortaleza x Ceará");
		assertThat(events.findByCode(event("ufc-320").getCode()).orElseThrow().getChannels())
				.hasSize(2);
	}
}
