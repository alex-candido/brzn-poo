package br.com.brzn.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.brzn.controller.support.Htmx;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.service.VenueService;
import jakarta.servlet.http.HttpServletRequest;

/** Bares por região (RF08) e a página do bar (UC03). */
@Controller
public class VenuePageController {

	private final VenueService venueService;
	private final SearchModel searchModel;

	public VenuePageController(VenueService venueService, SearchModel searchModel) {
		this.venueService = venueService;
		this.searchModel = searchModel;
	}

	@GetMapping("/venues")
	public String venues(@ModelAttribute VenueSearchParams params, HttpServletRequest request, Model model) {
		model.addAttribute("nav", "venues");
		searchModel.fill(model, "/venues", params, null);
		return SearchModel.view(Htmx.isHtmx(request), params, "pages/venues");
	}

	@GetMapping("/venues/{slug}")
	public String venue(@PathVariable String slug, Model model) {
		model.addAttribute("nav", "venues");
		model.addAttribute("venue", venueService.detail(slug));
		return "pages/venue";
	}
}
