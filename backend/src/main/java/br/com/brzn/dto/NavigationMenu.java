package br.com.brzn.dto;

import java.util.List;

/** Links do menu lateral e do rodapé (esportes, competições e bairros reais da base). */
public record NavigationMenu(List<Link> sports, List<Link> competitions, List<Link> neighborhoods) {

	public record Link(String label, String href) {
	}
}
