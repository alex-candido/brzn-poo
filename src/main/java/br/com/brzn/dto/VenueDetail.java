package br.com.brzn.dto;

import java.util.List;

/** Página do local (UC03): dados, endereço, comodidades, horário e programação. */
public record VenueDetail(
		String slug,
		String name,
		String typeLabel,
		String description,
		String phone,
		String instagram,
		String addressLine,
		double latitude,
		double longitude,
		List<String> amenities,
		List<String> openingHours,
		List<FixtureSummary> upcoming) {
}
