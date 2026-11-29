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

	List<VenueDistance> search(String type, Long eventId) {
		return venues.searchPublic(LAT, LNG, type, eventId, "", 0, null, null, null, null, null, null, 100, 0);
	}

	@Test
	void shouldFilterByAllAmenitiesAndArea() {
		var withScreen = venues.searchPublic(LAT, LNG, null, null, "big_screen", 1, null, null, null, null, null, null, 100, 0);
		assertThat(slugs(withScreen)).containsExactlyInAnyOrderElementsOf(SeedData.venuesWithAmenity("big_screen"));
		// uma área pequena em volta do centro da Aldeota só traz os bares de lá
		var area = venues.searchPublic(LAT, LNG, null, null, "", 0, -3.745, -38.505, -3.728, -38.490, null, null, 100, 0);
		assertThat(area).isNotEmpty().hasSizeLessThan(SeedData.venueCount());
		assertThat(venues.countPublic(null, null, "", 0, -3.745, -38.505, -3.728, -38.490, null, null)).isEqualTo(area.size());
	}

	Event event(String slug) {
		return events.findAll().stream().filter(e -> e.getSlug().equals(slug)).findFirst().orElseThrow();
	}

	@Test
	void shouldOrderPublicVenuesByDistance() {
		List<VenueDistance> result = search(null, null);
		assertThat(result).hasSize(SeedData.venueCount());
		assertThat(result).extracting(VenueDistance::getDistanceKm).isSorted();
	}

	@Test
	void shouldFilterByEventInCatalog() {
		assertThat(slugs(search(null, event("fortaleza-x-ceara").getId())))
				.containsExactlyInAnyOrderElementsOf(SeedData.venuesShowing("fortaleza-x-ceara"));
	}

	@Test
	void shouldFilterByType() {
		assertThat(slugs(search("BREWERY", null)))
				.containsExactlyInAnyOrderElementsOf(SeedData.venuesOfType("BREWERY"));
	}

	@Test
	void shouldBuildDisplayTitleAndChannels() {
		assertThat(events.findByCode(event("fortaleza-x-ceara").getCode()).orElseThrow().getDisplayTitle())
				.isEqualTo("Fortaleza x Ceará");
		assertThat(events.findByCode(event("ufc-320").getCode()).orElseThrow().getChannels()).hasSize(2);
	}
}
