package br.com.brzn.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.brzn.controller.support.Htmx;
import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.service.EventService;
import jakarta.servlet.http.HttpServletRequest;

/** Página do jogo: os bares que vão transmitir, com filtros e mapa (UC02). */
@Controller
public class EventPageController {

	private final EventService eventService;
	private final SearchModel searchModel;

	public EventPageController(EventService eventService, SearchModel searchModel) {
		this.eventService = eventService;
		this.searchModel = searchModel;
	}

	/** O slug é decorativo: o evento é encontrado pelo código (D16). */
	@GetMapping("/events/{code}/{slug}")
	public String event(@PathVariable String code, @PathVariable String slug,
			@ModelAttribute VenueSearchParams params, HttpServletRequest request, Model model) {
		FixtureSummary event = eventService.find(code);
		model.addAttribute("nav", "events");
		model.addAttribute("event", event);
		searchModel.fill(model, event.path(), params, code);
		return SearchModel.view(Htmx.isHtmx(request), params, "pages/event");
	}
}
