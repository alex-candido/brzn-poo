package br.com.brzn.controller.api;

import java.util.List;
import java.util.Set;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.brzn.controller.support.ApiPaths;
import br.com.brzn.dto.NavigationMenu;
import br.com.brzn.dto.RegionView;
import br.com.brzn.dto.SearchOptions;
import br.com.brzn.dto.SearchResults;
import br.com.brzn.model.VenueType;
import br.com.brzn.service.NavigationService;
import br.com.brzn.service.RegionService;
import br.com.brzn.service.SearchService;
import br.com.brzn.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/** O que o frontend usa em todas as páginas: regiões, menu, busca global e as opções dos filtros. */
@Tag(name = "Site", description = "Regiões, menu, busca global e opções de filtro")
@RestController
@RequestMapping(ApiPaths.API)
public class SiteApiController {

	private final NavigationService navigationService;
	private final SearchService searchService;
	private final VenueService venueService;
	private final RegionService regionService;

	public SiteApiController(NavigationService navigationService, SearchService searchService,
			VenueService venueService, RegionService regionService) {
		this.navigationService = navigationService;
		this.searchService = searchService;
		this.venueService = venueService;
		this.regionService = regionService;
	}

	@Operation(summary = "Regiões atendidas (ativas), com a padrão marcada: o seletor do header")
	@GetMapping("/regions")
	public List<RegionView> regions() {
		return regionService.active();
	}

	@Operation(summary = "Links do menu lateral e do rodapé (esportes, competições e bairros da região)")
	@GetMapping("/navigation")
	public NavigationMenu navigation(@RequestParam(required = false) String region) {
		return navigationService.menu(region);
	}

	@Operation(summary = "Busca global: times, bares, bairros da região e competições (ignora acentos)")
	@GetMapping("/search")
	public SearchResults search(@RequestParam(required = false, defaultValue = "") String q,
			@RequestParam(required = false) String region) {
		return searchService.search(q, region);
	}

	@Operation(summary = "Opções dos filtros da busca de bares (bairros da região), com o que está selecionado")
	@GetMapping("/search-options")
	public SearchOptions searchOptions(@RequestParam(required = false) String region,
			@RequestParam(required = false) String neighborhood, @RequestParam(required = false) VenueType type,
			@RequestParam(required = false) Set<String> amenities) {
		return new SearchOptions(regionService.options(regionService.resolve(region), neighborhood),
				venueService.types(type), venueService.amenities(amenities == null ? Set.of() : amenities));
	}
}
