package br.com.brzn.dto;

import java.util.List;

/** Resultado da busca preparado para a tela (o template não chama métodos). */
public record SearchView(int count, String originLabel, double originLatitude, double originLongitude,
		List<VenueCard> venues) {

	public static SearchView of(VenueSearchResult result) {
		return new SearchView(result.venues().size(), result.originLabel(), result.originLatitude(),
				result.originLongitude(), result.venues());
	}
}
