package br.com.brzn.dto;

import java.util.List;

/** Painel de transmissões (UC01): abas por esporte, botões de dia e jogos agrupados por competição. */
public record EventPanel(
		List<SportTab> sports,
		List<DayButton> days,
		List<CompetitionGroup> groups,
		DayButton nextDayWithEvents) {

	public record SportTab(String slug, String name, int count, boolean selected) {
	}

	public record DayButton(String param, String label, boolean selected) {
	}

	public record CompetitionGroup(String competitionName, List<FixtureSummary> events) {
	}

	public String selectedSport() {
		return sports.stream().filter(SportTab::selected).map(SportTab::slug).findFirst().orElse(null);
	}

	public String selectedDay() {
		return days.stream().filter(DayButton::selected).map(DayButton::param).findFirst().orElse("today");
	}
}
