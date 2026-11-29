package br.com.brzn.dto;

import java.util.Set;

import br.com.brzn.model.VenueType;

/**
 * Parâmetros da busca de locais (RF06, RF07). Todos opcionais:
 * <ul>
 * <li>{@code region}: a região atendida (slug); desconhecida ou inativa vira a região padrão. A busca
 * só traz bares dentro do raio dela;</li>
 * <li>localização: {@code neighborhood} (um bairro da região) ou {@code lat}+{@code lng} ("usar minha
 * localização"); sem nenhum, a busca parte do centro da região;</li>
 * <li>{@code type} e {@code amenities} (todas exigidas);</li>
 * <li>{@code swLat, swLng, neLat, neLng}: a área visível do mapa ("Buscar nesta área");</li>
 * <li>{@code page}: paginação incremental ("Ver mais bares"), começando em 0.</li>
 * </ul>
 */
public record VenueSearchParams(String region, String neighborhood, Double lat, Double lng, VenueType type,
		Set<String> amenities, Double swLat, Double swLng, Double neLat, Double neLng, Integer page) {

	public VenueSearchParams {
		amenities = amenities == null ? Set.of() : Set.copyOf(amenities);
		page = page == null || page < 0 ? 0 : page;
	}

	/** Atalho para buscas na região padrão, sem área do mapa nem paginação. */
	public VenueSearchParams(String neighborhood, Double lat, Double lng, VenueType type, Set<String> amenities) {
		this(null, neighborhood, lat, lng, type, amenities, null, null, null, null, 0);
	}

	public boolean hasDeviceLocation() {
		return lat != null && lng != null && lat >= -90 && lat <= 90 && lng >= -180 && lng <= 180;
	}

	public boolean hasBounds() {
		return swLat != null && swLng != null && neLat != null && neLng != null && swLat < neLat && swLng < neLng;
	}
}
