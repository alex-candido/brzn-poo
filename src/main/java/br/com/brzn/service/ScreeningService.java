package br.com.brzn.service;

import java.time.Clock;
import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.exception.BusinessException;
import br.com.brzn.exception.NotFoundException;
import br.com.brzn.model.Event;
import br.com.brzn.model.Screening;
import br.com.brzn.model.Venue;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.repository.ScreeningRepository;
import br.com.brzn.repository.VenueRepository;

/** Catálogo de exibição do local (UC12, RF22): adicionar e retirar eventos. */
@Service
public class ScreeningService {

	private final VenueRepository venues;
	private final EventRepository events;
	private final ScreeningRepository screenings;
	private final Clock clock;

	public ScreeningService(VenueRepository venues, EventRepository events, ScreeningRepository screenings,
			Clock clock) {
		this.venues = venues;
		this.events = events;
		this.screenings = screenings;
		this.clock = clock;
	}

	/** Só eventos que ainda não começaram (RN23), e cada um uma vez por local. */
	@Transactional
	public FixtureSummary add(String venueSlug, String eventCode) {
		Venue venue = venue(venueSlug);
		Event event = event(eventCode);
		if (!event.getStartsAt().isAfter(Instant.now(clock))) {
			throw new BusinessException("screening.event.started");
		}
		if (screenings.existsByVenueAndEvent(venue, event)) {
			throw BusinessException.conflict("screening.duplicate");
		}
		screenings.save(new Screening(venue, event));
		return FixtureSummary.of(event);
	}

	@Transactional
	public void remove(String venueSlug, String eventCode) {
		Screening screening = screenings.findByVenueAndEvent(venue(venueSlug), event(eventCode))
				.orElseThrow(() -> new NotFoundException("screening.not-found"));
		screenings.delete(screening);
	}

	private Venue venue(String slug) {
		return venues.findBySlug(slug).filter(Venue::isPublic).orElseThrow(() -> new NotFoundException("venue.not-found"));
	}

	private Event event(String code) {
		return events.findByCode(code).orElseThrow(() -> new NotFoundException("event.not-found"));
	}
}
