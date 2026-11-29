package br.com.brzn.controller.web;

import org.springframework.stereotype.Component;
import org.springframework.ui.Model;

import br.com.brzn.config.BrznProperties;
import br.com.brzn.dto.SearchFilters;
import br.com.brzn.dto.SearchView;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.service.VenueSearchService;
import br.com.brzn.service.VenueService;

/** Monta o model da busca (filtros + resultado), comum à página do jogo e à lista de bares. */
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
		String neighborhood = params.neighborhood() != null ? params.neighborhood()
				: properties.search().defaultNeighborhood();
		model.addAttribute("search", SearchView.of(searchService.search(params, eventCode)));
		model.addAttribute("filters", new SearchFilters(
				baseUrl,
				device ? params.lat() : null,
				device ? params.lng() : null,
				venueService.neighborhoods(device ? null : neighborhood),
				venueService.types(params.type()),
				venueService.amenities(params.amenities())));
	}
}
