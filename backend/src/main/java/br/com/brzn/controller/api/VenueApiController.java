package br.com.brzn.controller.api;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.brzn.controller.support.ApiPaths;
import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.dto.ScreeningRequest;
import br.com.brzn.dto.VenueDetail;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.dto.VenueSearchResult;
import br.com.brzn.service.ScreeningService;
import br.com.brzn.service.VenueSearchService;
import br.com.brzn.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Locais", description = "Busca de locais e catálogo de exibição")
@RestController
@RequestMapping(ApiPaths.API + "/venues")
public class VenueApiController {

	private final VenueSearchService searchService;
	private final VenueService venueService;
	private final ScreeningService screeningService;

	public VenueApiController(VenueSearchService searchService, VenueService venueService,
			ScreeningService screeningService) {
		this.searchService = searchService;
		this.venueService = venueService;
		this.screeningService = screeningService;
	}

	@Operation(summary = "Locais do mais perto ao mais longe, filtrados por tipo, comodidades e evento")
	@GetMapping
	public VenueSearchResult search(@ParameterObject VenueSearchParams params,
			@RequestParam(required = false) String event) {
		return searchService.search(params, event);
	}

	@Operation(summary = "Página do local, com a programação de jogos")
	@GetMapping("/{slug}")
	public VenueDetail detail(@PathVariable String slug) {
		return venueService.detail(slug);
	}

	@Operation(summary = "Adiciona um evento ao catálogo de exibição do local")
	@PostMapping("/{slug}/screenings")
	@ResponseStatus(HttpStatus.CREATED)
	public FixtureSummary addScreening(@PathVariable String slug, @Valid @RequestBody ScreeningRequest body) {
		return screeningService.add(slug, body.eventCode());
	}

	@Operation(summary = "Retira um evento do catálogo de exibição do local")
	@DeleteMapping("/{slug}/screenings/{eventCode}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void removeScreening(@PathVariable String slug, @PathVariable String eventCode) {
		screeningService.remove(slug, eventCode);
	}
}
