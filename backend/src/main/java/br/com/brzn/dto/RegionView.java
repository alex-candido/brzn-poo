package br.com.brzn.dto;

/** Região ativa no seletor do header ("Fortaleza e região"), com o centro do mapa e quantos bares tem. */
public record RegionView(String slug, String name, String state, String label, double latitude, double longitude,
		double radiusKm, long venueCount, boolean isDefault) {
}
