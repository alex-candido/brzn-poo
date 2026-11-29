package br.com.brzn.dto;

import java.util.List;

/** Resultado da busca preparado para a tela (o template não chama métodos). */
public record SearchView(long total, String originLabel, double originLatitude, double originLongitude,
		boolean areaSearch, boolean hasMore, int nextPage, List<VenueCard> venues) {

	public static SearchView of(VenueSearchResult result) {
		return new SearchView(result.total(), result.originLabel(), result.originLatitude(), result.originLongitude(),
				result.areaSearch(), result.hasMore(), result.page() + 1, result.venues());
	}
}
