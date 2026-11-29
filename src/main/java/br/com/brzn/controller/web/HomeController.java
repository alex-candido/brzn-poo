package br.com.brzn.controller.web;

import java.util.List;
import java.util.Map;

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

	/** Os três passos da seção "Como funciona". */
	private static final List<Map<String, String>> STEPS = List.of(
			Map.of("icon", "calendar-search", "title", "Escolha o jogo",
					"text", "Futebol, MMA, Fórmula 1 e basquete, com o canal de cada transmissão."),
			Map.of("icon", "map-pinned", "title", "Ache um bar",
					"text", "Veja quem vai passar o jogo, do mais perto ao mais longe, com telão e som do jogo."),
			Map.of("icon", "party-popper", "title", "Vá torcer",
					"text", "Confira endereço, horário e comodidades e chame a galera."));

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
		model.addAttribute("steps", STEPS);
		return Htmx.isHtmx(request) ? "fragments/event-panel" : "pages/home";
	}
}
