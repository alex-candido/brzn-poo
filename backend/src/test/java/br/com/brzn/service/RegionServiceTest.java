package br.com.brzn.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import br.com.brzn.dto.RegionView;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.support.CleanDatabaseConfig;
import br.com.brzn.support.SeedData;

/** Região ativa (centro + raio), cidades atendidas e bairros derivados dos bares (seed: regions.csv). */
@SpringBootTest
@Import(CleanDatabaseConfig.class)
class RegionServiceTest {

	@Autowired RegionService regions;
	@Autowired VenueSearchService search;

	@Test
	void shouldListOnlyActiveRegionsWithTheDefaultMarked() {
		assertThat(regions.active()).extracting(RegionView::slug).containsExactly("fortaleza");
		RegionView fortaleza = regions.active().getFirst();
		assertThat(fortaleza.isDefault()).isTrue();
		assertThat(fortaleza.label()).isEqualTo("Fortaleza e região");
		assertThat(fortaleza.venueCount()).isEqualTo(SeedData.venueCount());
	}

	@Test
	void shouldFallBackToTheDefaultForUnknownOrInactiveRegions() {
		assertThat(regions.resolve(null).getSlug()).isEqualTo("fortaleza");
		assertThat(regions.resolve("atlantida").getSlug()).isEqualTo("fortaleza");
		assertThat(regions.resolve("recife").getSlug()).isEqualTo("fortaleza"); // existe, mas está inativa
	}

	@Test
	void shouldDeriveNeighborhoodsFromTheVenuesInsideTheRadius() {
		var neighborhoods = regions.neighborhoods(regions.resolve("fortaleza"));
		assertThat(neighborhoods).extracting(RegionService.Neighborhood::name)
				.containsExactlyInAnyOrderElementsOf(SeedData.neighborhoods());
		assertThat(neighborhoods).extracting(RegionService.Neighborhood::slug).contains("meireles", "dionisio-torres");
	}

	@Test
	void shouldStartTheSearchFromTheRegionCenter() {
		var result = search.search(new VenueSearchParams("fortaleza", null, null, null, null, null, null, null, null, null, 0), null);
		assertThat(result.originLabel()).isEqualTo("Fortaleza e região");
		assertThat(result.total()).isEqualTo(SeedData.venueCount());
	}
}
