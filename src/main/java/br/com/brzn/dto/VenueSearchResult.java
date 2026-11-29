package br.com.brzn.dto;

import java.util.List;

/** Resultado da busca: de onde partiu (para o texto "perto de Aldeota") e os locais, do mais perto ao mais longe. */
public record VenueSearchResult(String originLabel, double originLatitude, double originLongitude, List<VenueCard> venues) {
}
