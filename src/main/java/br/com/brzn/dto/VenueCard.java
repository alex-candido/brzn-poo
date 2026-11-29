package br.com.brzn.dto;

import java.util.List;

/** Um local na lista de busca: distância, tipo, comodidades e o próximo jogo do catálogo. */
public record VenueCard(
		String slug,
		String name,
		String typeLabel,
		String neighborhood,
		String city,
		double distanceKm,
		String distanceLabel,
		double latitude,
		double longitude,
		List<String> amenities,
		FixtureSummary nextScreening) {
}
