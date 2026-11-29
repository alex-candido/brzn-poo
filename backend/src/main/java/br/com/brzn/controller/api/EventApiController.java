package br.com.brzn.controller.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.brzn.controller.support.ApiPaths;
import br.com.brzn.dto.EventPanel;
import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Jogos", description = "Painel de transmissões e eventos")
@RestController
@RequestMapping(ApiPaths.API + "/events")
public class EventApiController {

	private final EventService eventService;

	public EventApiController(EventService eventService) {
		this.eventService = eventService;
	}

	@Operation(summary = "Painel de transmissões: abas por esporte, dias e jogos por competição")
	@GetMapping
	public EventPanel panel(@RequestParam(required = false) String sport, @RequestParam(required = false) String day) {
		return eventService.panel(sport, day);
	}

	@Operation(summary = "Um evento pelo código público")
	@GetMapping("/{code}")
	public FixtureSummary find(@PathVariable String code) {
		return eventService.find(code);
	}
}
