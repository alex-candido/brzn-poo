package br.com.brzn.service.support;

import java.time.Instant;

import br.com.brzn.model.Event;
import br.com.brzn.model.EventStatus;

/**
 * Quais eventos aparecem para o torcedor (RN02, RN03): os ao vivo e os agendados que ainda não
 * começaram. Adiados, cancelados e encerrados ficam de fora.
 */
public final class EventVisibility {

	private EventVisibility() {
	}

	public static boolean isVisible(Event event, Instant now) {
		return switch (event.getStatus()) {
			case LIVE -> true;
			case SCHEDULED -> event.getStartsAt().isAfter(now);
			case FINISHED, POSTPONED, CANCELLED -> false;
		};
	}

	public static boolean isLive(Event event) {
		return event.getStatus() == EventStatus.LIVE;
	}
}
