package br.com.brzn.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.model.Event;
import br.com.brzn.repository.VenueRepository.VenueDistance;
import br.com.brzn.support.CleanDatabaseConfig;
import br.com.brzn.support.SeedData;

/** Migrations + entidades + seed (CSV) + a busca por distância no PostGIS. */
@SpringBootTest
@Import(CleanDatabaseConfig.class)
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
		List<VenueDistance> result = venues.searchPublic(LAT, LNG, null, null);
		assertThat(result).hasSize(SeedData.venueCount());
		assertThat(result).extracting(VenueDistance::getDistanceKm).isSorted();
	}

	@Test
	void shouldFilterByEventInCatalog() {
		assertThat(slugs(venues.searchPublic(LAT, LNG, null, event("fortaleza-x-ceara").getId())))
				.containsExactlyInAnyOrderElementsOf(SeedData.venuesShowing("fortaleza-x-ceara"));
	}

	@Test
	void shouldFilterByType() {
		assertThat(slugs(venues.searchPublic(LAT, LNG, "BREWERY", null)))
				.containsExactlyInAnyOrderElementsOf(SeedData.venuesOfType("BREWERY"));
	}

	@Test
	void shouldBuildDisplayTitleAndChannels() {
		assertThat(events.findByCode(event("fortaleza-x-ceara").getCode()).orElseThrow().getDisplayTitle())
				.isEqualTo("Fortaleza x Ceará");
		assertThat(events.findByCode(event("ufc-320").getCode()).orElseThrow().getChannels()).hasSize(2);
	}
}
