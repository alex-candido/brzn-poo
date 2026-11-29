package br.com.brzn.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.brzn.controller.support.Htmx;
import br.com.brzn.dto.EventPanel;
import br.com.brzn.service.EventService;
import jakarta.servlet.http.HttpServletRequest;

/** Home: painel de transmissões por esporte e dia (UC01). */
@Controller
public class HomeController {

	private final EventService eventService;

	public HomeController(EventService eventService) {
		this.eventService = eventService;
	}

	@GetMapping("/")
	public String home(@RequestParam(required = false) String sport, @RequestParam(required = false) String day,
			HttpServletRequest request, Model model) {
		EventPanel panel = eventService.panel(sport, day);
		model.addAttribute("nav", "events");
		model.addAttribute("panel", panel);
		model.addAttribute("selectedSport", panel.selectedSport() == null ? "" : panel.selectedSport());
		model.addAttribute("selectedDay", panel.selectedDay());
		return Htmx.isHtmx(request) ? "fragments/event-panel" : "pages/home";
	}
}
