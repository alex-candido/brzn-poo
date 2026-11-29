package br.com.brzn.dto;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

import br.com.brzn.model.Channel;
import br.com.brzn.model.Event;
import br.com.brzn.model.EventStatus;
import br.com.brzn.service.support.Formats;

/** Um evento como aparece nos cards: título, competição, horário, canais e selo "Ao vivo". */
public record FixtureSummary(
		String code,
		String slug,
		String path,
		String displayTitle,
		String competitionName,
		String sportName,
		Instant startsAt,
		String startsAtLabel,
		String timeLabel,
		boolean live,
		List<String> channels) {

	public static FixtureSummary of(Event event) {
		return new FixtureSummary(
				event.getCode(),
				event.getSlug(),
				"/events/" + event.getCode() + "/" + event.getSlug(),
				event.getDisplayTitle(),
				event.getCompetition().getName(),
				event.getCompetition().getSport().getName(),
				event.getStartsAt(),
				Formats.dateTime(event.getStartsAt()),
				Formats.time(event.getStartsAt()),
				event.getStatus() == EventStatus.LIVE,
				event.getChannels().stream().sorted(Comparator.comparing(Channel::getName)).map(Channel::getName).toList());
	}
}
