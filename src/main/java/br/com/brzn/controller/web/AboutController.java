package br.com.brzn.controller.web;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/** Página institucional (como o About do FANZO). */
@Controller
public class AboutController {

	/** Créditos de dados e tecnologia, no lugar dos parceiros comerciais (que ainda não existem). */
	private static final List<Map<String, String>> CREDITS = List.of(
			Map.of("name", "OpenStreetMap", "role", "Bares e endereços (ODbL)", "href", "https://www.openstreetmap.org/copyright"),
			Map.of("name", "OpenFreeMap", "role", "Mapa base", "href", "https://openfreemap.org"),
			Map.of("name", "MapLibre", "role", "Mapa interativo", "href", "https://maplibre.org"),
			Map.of("name", "UFC · SMD0017", "role", "Programação Orientada a Objetos", "href", "https://www.ufc.br"));

	@GetMapping("/about")
	public String about(Model model) {
		model.addAttribute("nav", "about");
		model.addAttribute("credits", CREDITS);
		return "pages/about";
	}
}
