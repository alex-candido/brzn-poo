package br.com.brzn.dto;

import java.util.List;

/** Opções dos filtros da busca de bares, com o que está selecionado (bairros, tipos e comodidades). */
public record SearchOptions(List<NeighborhoodOption> neighborhoods, List<VenueTypeOption> types,
		List<AmenityOption> amenities) {
}
