package br.com.brzn.dto;

import java.util.List;

/** Página do local (UC03): dados, endereço, comodidades, horário, programação e bares próximos. */
public record VenueDetail(
		String slug,
		String name,
		String typeLabel,
		String description,
		String phone,
		String instagram,
		String instagramUrl,
		String neighborhood,
		/** Link para os bares do mesmo bairro (o bairro da lista fixa mais próximo). */
		String neighborhoodHref,
		String city,
		String addressLine,
		double latitude,
		double longitude,
		String directionsUrl,
		/** Capa com o mapa real em volta do local (enquanto não há fotos). */
		MapCover cover,
		List<AmenityView> amenities,
		List<String> openingHours,
		List<String> favouriteSports,
		List<FixtureSummary> upcoming,
		List<VenueCard> nearby) {
}
