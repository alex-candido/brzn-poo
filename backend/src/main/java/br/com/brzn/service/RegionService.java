package br.com.brzn.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.NeighborhoodOption;
import br.com.brzn.dto.RegionView;
import br.com.brzn.model.Region;
import br.com.brzn.repository.RegionRepository;
import br.com.brzn.repository.RegionRepository.RegionCount;
import br.com.brzn.service.support.Slugs;

/**
 * Regiões atendidas (camada de configuração da plataforma): qual região o site está mostrando e os
 * bairros dela, derivados dos próprios bares. Substitui a lista fixa de bairros de Fortaleza.
 */
@Service
public class RegionService {

	/** Bairro da região, com o centro calculado a partir dos bares dele. */
	public record Neighborhood(String slug, String name, double latitude, double longitude, long venueCount) {
	}

	private final RegionRepository regions;

	public RegionService(RegionRepository regions) {
		this.regions = regions;
	}

	/** Regiões ativas, para o seletor do header. */
	@Transactional(readOnly = true)
	public List<RegionView> active() {
		Map<Long, Long> counts = regions.countVenues().stream()
				.collect(Collectors.toMap(RegionCount::getRegionId, RegionCount::getVenueCount));
		return regions.findAllByActiveTrueOrderByNameAsc().stream()
				.map(r -> new RegionView(r.getSlug(), r.getName(), r.getState(), r.getLabel(), r.getLatitude(),
						r.getLongitude(), r.getRadiusKm(), counts.getOrDefault(r.getId(), 0L), r.isDefault()))
				.toList();
	}

	/** A região pedida, se estiver ativa; senão, a padrão. */
	@Transactional(readOnly = true)
	public Region resolve(String slug) {
		return Optional.ofNullable(slug).filter(s -> !s.isBlank())
				.flatMap(regions::findBySlugAndActiveTrue)
				.or(regions::findFirstByIsDefaultTrueAndActiveTrue)
				.orElseThrow(() -> new IllegalStateException(
						"Nenhuma região padrão ativa: marque uma região com active e is_default (tabela region)"));
	}

	/** A região ativa onde fica um ponto (um bar fora de todas não aparece no site). */
	@Transactional(readOnly = true)
	public Optional<Region> containing(double latitude, double longitude) {
		return regions.findActiveContaining(latitude, longitude);
	}

	@Transactional(readOnly = true)
	public List<Neighborhood> neighborhoods(Region region) {
		return regions.neighborhoods(region.getId()).stream()
				.map(n -> new Neighborhood(Slugs.of(n.getName()), n.getName(), n.getLatitude(), n.getLongitude(),
						n.getVenueCount()))
				.toList();
	}

	public Optional<Neighborhood> neighborhood(Region region, String slug) {
		if (slug == null || slug.isBlank()) {
			return Optional.empty();
		}
		return neighborhoods(region).stream().filter(n -> n.slug().equals(slug)).findFirst();
	}

	/** Bairros da região como opções do campo "Perto de". */
	public List<NeighborhoodOption> options(Region region, String selected) {
		return neighborhoods(region).stream()
				.map(n -> new NeighborhoodOption(n.slug(), n.name(), n.slug().equals(selected)))
				.toList();
	}

	/** Link da busca de bares num bairro da região. */
	public static String neighborhoodHref(Region region, String neighborhoodName) {
		return "/venues?region=" + region.getSlug() + "&neighborhood=" + Slugs.of(neighborhoodName);
	}
}
