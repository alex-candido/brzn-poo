package br.com.brzn.controller.web;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import br.com.brzn.dto.EventPanel;
import br.com.brzn.service.EventService;

/** Página do design system: tokens, átomos e moléculas renderizados (docs/frontend/03-design-system.md). */
@Controller
public class StyleguideController {

	private static final List<Map<String, String>> SWATCHES = List.of(
			Map.of("name", "pitch-900", "hex", "#0a1f16", "cls", "bg-pitch-900"),
			Map.of("name", "pitch-800", "hex", "#0f2e20", "cls", "bg-pitch-800"),
			Map.of("name", "pitch-700", "hex", "#16402c", "cls", "bg-pitch-700"),
			Map.of("name", "volt-400", "hex", "#c8f53a", "cls", "bg-volt-400"),
			Map.of("name", "volt-500", "hex", "#aedb14", "cls", "bg-volt-500"),
			Map.of("name", "ink", "hex", "#121614", "cls", "bg-ink"),
			Map.of("name", "mist", "hex", "#f3f5f1", "cls", "bg-mist"),
			Map.of("name", "line", "hex", "#e2e7df", "cls", "bg-line"),
			Map.of("name", "muted", "hex", "#6b756e", "cls", "bg-muted"),
			Map.of("name", "live", "hex", "#ff3b30", "cls", "bg-live"));

	private final EventService eventService;

	public StyleguideController(EventService eventService) {
		this.eventService = eventService;
	}

	@GetMapping("/styleguide")
	public String styleguide(Model model) {
		EventPanel panel = eventService.panel("futebol", "today");
		model.addAttribute("nav", "");
		model.addAttribute("swatches", SWATCHES);
		model.addAttribute("days", panel.days());
		model.addAttribute("sample", panel.groups().isEmpty() ? null : panel.groups().getFirst().events().getFirst());
		return "pages/styleguide";
	}
}
