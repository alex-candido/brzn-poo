package br.com.brzn.service;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.EventPanel;
import br.com.brzn.dto.EventPanel.CompetitionGroup;
import br.com.brzn.dto.EventPanel.DayButton;
import br.com.brzn.dto.EventPanel.SportTab;
import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.exception.NotFoundException;
import br.com.brzn.model.Event;
import br.com.brzn.model.Sport;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.repository.SportRepository;
import br.com.brzn.service.support.EventVisibility;
import br.com.brzn.service.support.Formats;

/** Painel de transmissões (UC01, spec 002) e a página do evento. */
@Service
public class EventService {

	/** Janela do painel: hoje e os próximos 6 dias (RF01). */
	static final int WINDOW_DAYS = 7;

	private final EventRepository events;
	private final SportRepository sports;
	private final Clock clock;

	public EventService(EventRepository events, SportRepository sports, Clock clock) {
		this.events = events;
		this.sports = sports;
		this.clock = clock;
	}

	/**
	 * @param sportSlug esporte para filtrar; vazio ou inválido mostra todos
	 * @param day "highlights" (padrão: toda a semana), "today", "tomorrow" ou AAAA-MM-DD; inválido vira "highlights"
	 */
	@Transactional(readOnly = true)
	public EventPanel panel(String sportSlug, String day) {
		Instant now = Instant.now(clock);
		LocalDate today = LocalDate.ofInstant(now, Formats.ZONE);
		LocalDate selectedDay = parseDay(day, today); // nulo = destaques

		List<Event> window = events.findWindow(
				today.atStartOfDay(Formats.ZONE).toInstant().minusSeconds(6 * 3600),
				today.plusDays(WINDOW_DAYS).atStartOfDay(Formats.ZONE).toInstant()).stream()
				.filter(e -> EventVisibility.isVisible(e, now))
				.toList();

		List<Sport> withEvents = sports.findAllByVisibleTrueOrderByDisplayOrderAsc().stream()
				.filter(s -> window.stream().anyMatch(e -> sportOf(e).equals(s.getSlug())))
				.toList();
		String selectedSport = withEvents.stream().map(Sport::getSlug).filter(s -> s.equals(sportSlug)).findFirst()
				.orElse(null);

		List<SportTab> tabs = withEvents.stream()
				.map(s -> new SportTab(s.getSlug(), s.getName(),
						(int) window.stream().filter(e -> sportOf(e).equals(s.getSlug())).count(),
						s.getSlug().equals(selectedSport)))
				.toList();

		List<DayButton> days = new ArrayList<>();
		days.add(new DayButton(EventPanel.HIGHLIGHTS, "Destaques", selectedDay == null));
		for (int i = 0; i < WINDOW_DAYS; i++) {
			LocalDate d = today.plusDays(i);
			days.add(new DayButton(param(d, today), Formats.dayLabel(d, today), d.equals(selectedDay)));
		}

		List<Event> ofSport = window.stream()
				.filter(e -> selectedSport == null || sportOf(e).equals(selectedSport))
				.toList();
		List<Event> shown = ofSport.stream()
				.filter(e -> selectedDay == null || dayOf(e, today).equals(selectedDay))
				.toList();

		DayButton next = null;
		if (shown.isEmpty() && selectedDay != null) {
			next = ofSport.stream()
					.map(e -> dayOf(e, today))
					.filter(d -> d.isAfter(selectedDay))
					.min(LocalDate::compareTo)
					.map(d -> new DayButton(param(d, today), Formats.dayLabel(d, today), false))
					.orElse(null);
		}
		return new EventPanel(tabs, days, shown.stream().map(FixtureSummary::of).toList(), group(shown), next);
	}

	@Transactional(readOnly = true)
	public FixtureSummary find(String code) {
		return events.findByCode(code).map(FixtureSummary::of)
				.orElseThrow(() -> new NotFoundException("event.not-found"));
	}

	private static String sportOf(Event event) {
		return event.getCompetition().getSport().getSlug();
	}

	/** Um evento ao vivo que começou ontem aparece em "Hoje". */
	private static LocalDate dayOf(Event event, LocalDate today) {
		LocalDate d = LocalDate.ofInstant(event.getStartsAt(), Formats.ZONE);
		return d.isBefore(today) ? today : d;
	}

	private static List<CompetitionGroup> group(List<Event> list) {
		Map<String, List<FixtureSummary>> byCompetition = new LinkedHashMap<>();
		for (Event e : list) {
			byCompetition.computeIfAbsent(e.getCompetition().getName(), k -> new ArrayList<>()).add(FixtureSummary.of(e));
		}
		return byCompetition.entrySet().stream().map(en -> new CompetitionGroup(en.getKey(), en.getValue())).toList();
	}

	/** O dia escolhido; nulo significa "Destaques" (a semana inteira). */
	private static LocalDate parseDay(String day, LocalDate today) {
		if (day == null || day.isBlank() || day.equals(EventPanel.HIGHLIGHTS)) return null;
		if (day.equals("today")) return today;
		if (day.equals("tomorrow")) return today.plusDays(1);
		try {
			return LocalDate.parse(day);
		} catch (DateTimeParseException e) {
			return null;
		}
	}

	private static String param(LocalDate d, LocalDate today) {
		if (d.equals(today)) return "today";
		if (d.equals(today.plusDays(1))) return "tomorrow";
		return d.toString();
	}
}
