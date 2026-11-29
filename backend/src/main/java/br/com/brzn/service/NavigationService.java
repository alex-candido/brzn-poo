package br.com.brzn.service;

import java.util.Comparator;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.NavigationMenu;
import br.com.brzn.dto.NavigationMenu.Link;
import br.com.brzn.repository.CompetitionRepository;
import br.com.brzn.repository.SportRepository;

/** Monta os links de navegação (menu lateral e rodapé) a partir dos dados reais. */
@Service
public class NavigationService {

	private final SportRepository sports;
	private final CompetitionRepository competitions;
	private final RegionService regions;

	public NavigationService(SportRepository sports, CompetitionRepository competitions, RegionService regions) {
		this.sports = sports;
		this.competitions = competitions;
		this.regions = regions;
	}

	/** Links do menu e do rodapé; os bairros são os da região que o site está mostrando. */
	@Transactional(readOnly = true)
	public NavigationMenu menu(String regionSlug) {
		var region = regions.resolve(regionSlug);
		return new NavigationMenu(
				sports.findAllByVisibleTrueOrderByDisplayOrderAsc().stream()
						.map(s -> new Link(s.getName(), "/?sport=" + s.getSlug()))
						.toList(),
				competitions.findAll().stream()
						.sorted(Comparator.comparing(c -> c.getName()))
						.map(c -> new Link(c.getName(), "/?sport=" + c.getSport().getSlug()))
						.toList(),
				regions.neighborhoods(region).stream()
						.map(n -> new Link(n.name(), RegionService.neighborhoodHref(region, n.name())))
						.toList());
	}
}
