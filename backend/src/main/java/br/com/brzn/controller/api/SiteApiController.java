package br.com.brzn.controller.api;

import java.util.Set;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.brzn.config.BrznProperties;
import br.com.brzn.controller.support.ApiPaths;
import br.com.brzn.dto.NavigationMenu;
import br.com.brzn.dto.SearchOptions;
import br.com.brzn.dto.SearchResults;
import br.com.brzn.model.VenueType;
import br.com.brzn.service.NavigationService;
import br.com.brzn.service.SearchService;
import br.com.brzn.service.VenueService;
import br.com.brzn.service.support.Neighborhoods;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/** O que o frontend usa em todas as páginas: menu, busca global e as opções dos filtros. */
@Tag(name = "Site", description = "Menu, busca global e opções de filtro")
@RestController
@RequestMapping(ApiPaths.API)
public class SiteApiController {

	private final NavigationService navigationService;
	private final SearchService searchService;
	private final VenueService venueService;
	private final BrznProperties properties;

	public SiteApiController(NavigationService navigationService, SearchService searchService,
			VenueService venueService, BrznProperties properties) {
		this.navigationService = navigationService;
		this.searchService = searchService;
		this.venueService = venueService;
		this.properties = properties;
	}

	@Operation(summary = "Links do menu lateral e do rodapé (esportes, competições e bairros)")
	@GetMapping("/navigation")
	public NavigationMenu navigation() {
		return navigationService.menu();
	}

	@Operation(summary = "Busca global: times, bares, bairros e competições (ignora acentos)")
	@GetMapping("/search")
	public SearchResults search(@RequestParam(required = false, defaultValue = "") String q) {
		return searchService.search(q);
	}

	@Operation(summary = "Opções dos filtros da busca de bares, com o que está selecionado")
	@GetMapping("/search-options")
	public SearchOptions searchOptions(@RequestParam(required = false) String neighborhood,
			@RequestParam(required = false) VenueType type, @RequestParam(required = false) Set<String> amenities) {
		String selected = Neighborhoods.find(neighborhood).isPresent() ? neighborhood
				: properties.search().defaultNeighborhood();
		return new SearchOptions(venueService.neighborhoods(selected), venueService.types(type),
				venueService.amenities(amenities == null ? Set.of() : amenities));
	}
}
