package br.com.brzn.dto;

import java.util.List;

/**
 * Resultado da busca: de onde partiu (para o texto "perto de Aldeota"), os locais desta página, do
 * mais perto ao mais longe, e a paginação ("Ver mais bares").
 */
public record VenueSearchResult(String originLabel, double originLatitude, double originLongitude, long total,
		int page, boolean hasMore, boolean areaSearch, List<VenueCard> venues) {
}
