package br.com.brzn.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.brzn.service.SearchService;

/** Busca global do header: devolve o fragmento de resultados para o overlay (HTMX). */
@Controller
public class SearchController {

	private final SearchService searchService;

	public SearchController(SearchService searchService) {
		this.searchService = searchService;
	}

	@GetMapping("/search")
	public String search(@RequestParam(required = false, defaultValue = "") String q, Model model) {
		model.addAttribute("results", searchService.search(q));
		return "fragments/search-results";
	}
}
