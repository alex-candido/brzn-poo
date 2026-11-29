package br.com.brzn.dto;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

import br.com.brzn.model.Channel;
import br.com.brzn.model.Competitor;
import br.com.brzn.model.Event;
import br.com.brzn.model.EventStatus;
import br.com.brzn.service.support.Formats;

/**
 * Um evento como aparece nos cards: competição, data e hora, mandante x visitante (ou o título,
 * em lutas e corridas), canais e o selo "Ao vivo".
 */
public record FixtureSummary(
		String code,
		String slug,
		String path,
		String displayTitle,
		/** Título próprio do evento (UFC 320, GP...); nulo quando é mandante x visitante. */
		String title,
		String homeName,
		String homeShort,
		String awayName,
		String awayShort,
		String competitionName,
		String sportName,
		String sportSlug,
		Instant startsAt,
		String startsAtLabel,
		String dateLabel,
		String timeLabel,
		boolean live,
		List<String> channels,
		String channelsLabel) {

	public static FixtureSummary of(Event event) {
		Competitor home = event.getHomeCompetitor();
		Competitor away = event.getAwayCompetitor();
		List<String> channels = event.getChannels().stream()
				.sorted(Comparator.comparing(Channel::getName)).map(Channel::getName).toList();
		return new FixtureSummary(
				event.getCode(),
				event.getSlug(),
				"/events/" + event.getCode() + "/" + event.getSlug(),
				event.getDisplayTitle(),
				event.getTitle(),
				home == null ? null : home.getName(),
				home == null ? null : shortName(home),
				away == null ? null : away.getName(),
				away == null ? null : shortName(away),
				event.getCompetition().getName(),
				event.getCompetition().getSport().getName(),
				event.getCompetition().getSport().getSlug(),
				event.getStartsAt(),
				Formats.dateTime(event.getStartsAt()),
				Formats.date(event.getStartsAt()),
				Formats.time(event.getStartsAt()),
				event.getStatus() == EventStatus.LIVE,
				channels,
				channelsLabel(channels));
	}

	private static String shortName(Competitor competitor) {
		return competitor.getShortName() != null ? competitor.getShortName()
				: competitor.getName().substring(0, Math.min(3, competitor.getName().length())).toUpperCase();
	}

	/** "PREMIERE + 1" no rodapé do card, como no FANZO ("ITV 1 + MORE"). */
	private static String channelsLabel(List<String> channels) {
		if (channels.isEmpty()) return "";
		String first = channels.getFirst().toUpperCase();
		return channels.size() == 1 ? first : first + " + " + (channels.size() - 1);
	}
}
