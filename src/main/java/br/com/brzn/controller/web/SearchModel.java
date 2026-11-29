package br.com.brzn.controller.web;

import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.brzn.config.BrznProperties;
import br.com.brzn.dto.SearchFilters;
import br.com.brzn.dto.SearchView;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.dto.VenueSearchResult;
import br.com.brzn.service.VenueSearchService;
import br.com.brzn.service.VenueService;
import br.com.brzn.service.support.Neighborhoods;

/** Monta o model da busca (filtros + resultado + "Ver mais"), comum à página do jogo e à lista de bares. */
@Component
class SearchModel {

	private final VenueSearchService searchService;
	private final VenueService venueService;
	private final BrznProperties properties;

	SearchModel(VenueSearchService searchService, VenueService venueService, BrznProperties properties) {
		this.searchService = searchService;
		this.venueService = venueService;
		this.properties = properties;
	}

	void fill(Model model, String baseUrl, VenueSearchParams params, String eventCode) {
		boolean device = params.hasDeviceLocation();
		String neighborhood = Neighborhoods.find(params.neighborhood()).isPresent() ? params.neighborhood()
				: properties.search().defaultNeighborhood();
		VenueSearchResult result = searchService.search(params, eventCode);
		String locationLabel = params.hasBounds() ? "Área do mapa"
				: device ? "Sua localização" : Neighborhoods.find(neighborhood).orElseThrow().name();

		model.addAttribute("search", SearchView.of(result));
		model.addAttribute("loadMoreUrl", ServletUriComponentsBuilder.fromCurrentRequest()
				.replaceQueryParam("page", result.page() + 1).build().toUriString());
		model.addAttribute("filters", new SearchFilters(
				baseUrl,
				locationLabel,
				device ? params.lat() : null,
				device ? params.lng() : null,
				venueService.neighborhoods(device || params.hasBounds() ? null : neighborhood),
				venueService.types(params.type()),
				venueService.amenities(params.amenities())));
	}

	/** Página seguinte do "Ver mais" (só os cards) ou o bloco inteiro de filtros + resultados. */
	static String view(boolean htmx, VenueSearchParams params, String fullPage) {
		if (!htmx) return fullPage;
		return params.page() > 0 ? "fragments/venue-page" : "fragments/search";
	}
}
