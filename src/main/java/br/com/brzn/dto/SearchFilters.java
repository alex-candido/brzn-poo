package br.com.brzn.dto;

import java.util.List;

/** Estado dos filtros da busca, para a tela: opções e o que está selecionado. */
public record SearchFilters(
		String baseUrl,
		Double lat,
		Double lng,
		List<NeighborhoodOption> neighborhoods,
		List<VenueTypeOption> types,
		List<AmenityOption> amenities) {
}
