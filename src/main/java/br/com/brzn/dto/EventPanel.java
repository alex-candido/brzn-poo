package br.com.brzn.dto;

import java.util.List;

/**
 * Painel de jogos da home (como o "Upcoming fixtures" do FANZO): uma faixa com "Destaques" (todos os
 * esportes da semana) e os dias, a grade de jogos em ordem de horário e um filtro opcional de esporte
 * (usado pelos links "Bares por esporte" do menu).
 */
public record EventPanel(
		/** Esportes com jogos na semana, com a contagem (o selecionado é o filtro ativo, se houver). */
		List<SportTab> sports,
		/** "Destaques" + os 7 dias da janela. */
		List<DayButton> days,
		/** Os jogos do dia (ou dos destaques), em ordem de horário. */
		List<FixtureSummary> fixtures,
		/** Os mesmos jogos agrupados por competição (API). */
		List<CompetitionGroup> groups,
		/** Atalho para o próximo dia com jogos, quando o dia escolhido está vazio. */
		DayButton nextDayWithEvents) {

	/** Parâmetro "day" dos destaques (o padrão). */
	public static final String HIGHLIGHTS = "highlights";

	public record SportTab(String slug, String name, int count, boolean selected) {
	}

	public record DayButton(String param, String label, boolean selected) {
	}

	public record CompetitionGroup(String competitionName, List<FixtureSummary> events) {
	}

	/** Slug do esporte filtrado, ou nulo quando são todos. */
	public String selectedSport() {
		return sports.stream().filter(SportTab::selected).map(SportTab::slug).findFirst().orElse(null);
	}

	public String selectedSportName() {
		return sports.stream().filter(SportTab::selected).map(SportTab::name).findFirst().orElse(null);
	}

	public String selectedDay() {
		return days.stream().filter(DayButton::selected).map(DayButton::param).findFirst().orElse(HIGHLIGHTS);
	}
}
