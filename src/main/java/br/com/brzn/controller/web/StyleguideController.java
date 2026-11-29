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

	/** Estilos de mapa comparados no /styleguide (os mesmos de js/map/styles.js). */
	private static final List<Map<String, Object>> MAP_STYLES = List.of(
			Map.of("key", "openfreemap-positron", "name", "OpenFreeMap · Positron", "recommended", true,
					"notes", "Claro e dessaturado, o mais próximo do FANZO: os pinos saltam. Gratuito, sem chave e sem limite."),
			Map.of("key", "carto-dark-matter", "name", "CARTO · Dark Matter", "recommended", false,
					"notes", "Escuro, casa com o \"Gramado à noite\". Gratuito com atribuição; limites para uso comercial."),
			Map.of("key", "carto-positron", "name", "CARTO · Positron", "recommended", false,
					"notes", "Claro e limpo, ótima tipografia. Gratuito com atribuição; limites para uso comercial."),
			Map.of("key", "carto-voyager", "name", "CARTO · Voyager", "recommended", false,
					"notes", "Claro com cores suaves. Gratuito com atribuição; limites para uso comercial."),
			Map.of("key", "openfreemap-liberty", "name", "OpenFreeMap · Liberty", "recommended", false,
					"notes", "Colorido, estilo Google. Gratuito e sem chave; os pinos destacam menos."),
			Map.of("key", "openfreemap-bright", "name", "OpenFreeMap · Bright", "recommended", false,
					"notes", "OSM clássico, muitas cores. Gratuito e sem chave; compete com a marca."));

	private final EventService eventService;

	public StyleguideController(EventService eventService) {
		this.eventService = eventService;
	}

	@GetMapping("/styleguide")
	public String styleguide(Model model) {
		EventPanel panel = eventService.panel("futebol", "today");
		model.addAttribute("nav", "");
		model.addAttribute("swatches", SWATCHES);
		model.addAttribute("mapStyles", MAP_STYLES);
		model.addAttribute("days", panel.days());
		model.addAttribute("sample", panel.groups().isEmpty() ? null : panel.groups().getFirst().events().getFirst());
		return "pages/styleguide";
	}
}
