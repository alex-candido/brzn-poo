package br.com.brzn.dto;

import java.util.List;

/** Resultado da busca global do header, agrupado como no FANZO (times, bares, bairros, competições). */
public record SearchResults(String query, boolean empty, List<SearchGroup> groups) {

	/** Um grupo de resultados ("Times", "Bares"...). */
	public record SearchGroup(String title, String icon, List<SearchHit> hits) {
	}

	/** Um resultado: título, subtítulo, link e um selo curto (sigla do time, tipo do bar...). */
	public record SearchHit(String title, String subtitle, String href, String badge) {
	}
}
