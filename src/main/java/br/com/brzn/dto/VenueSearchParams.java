package br.com.brzn.dto;

import java.util.Set;

import br.com.brzn.model.VenueType;

/**
 * Parâmetros da busca de locais (RF06, RF07). Todos opcionais: sem localização, a busca parte do
 * centro de Fortaleza; {@code lat} só vale junto com {@code lng}.
 */
public record VenueSearchParams(String neighborhood, Double lat, Double lng, VenueType type, Set<String> amenities) {

	public VenueSearchParams {
		amenities = amenities == null ? Set.of() : Set.copyOf(amenities);
	}

	public boolean hasDeviceLocation() {
		return lat != null && lng != null && lat >= -90 && lat <= 90 && lng >= -180 && lng <= 180;
	}
}
