package br.com.brzn.service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.dto.VenueCard;
import br.com.brzn.dto.VenueSearchParams;
import br.com.brzn.dto.VenueSearchResult;
import br.com.brzn.exception.NotFoundException;
import br.com.brzn.model.Amenity;
import br.com.brzn.model.Event;
import br.com.brzn.model.Region;
import br.com.brzn.model.Screening;
import br.com.brzn.model.Venue;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.repository.ScreeningRepository;
import br.com.brzn.repository.VenueRepository;
import br.com.brzn.repository.VenueRepository.VenueDistance;
import br.com.brzn.service.support.EventVisibility;
import br.com.brzn.service.support.Formats;
import br.com.brzn.service.support.VenueLabels;

/**
 * Busca de locais no estilo FANZO (RF05–RF08): a partir de uma localização, os locais públicos do
 * mais perto ao mais longe, filtrados por tipo, comodidades e, opcionalmente, por um evento do
 * catálogo de exibição. Cada local vem com o próximo jogo que vai passar.
 */
@Service
public class VenueSearchService {

	/** Janela para trás ao buscar o catálogo: inclui eventos que já começaram e estão ao vivo. */
	private static final Duration LIVE_WINDOW = Duration.ofHours(6);

	private final VenueRepository venues;
	private final EventRepository events;
	private final ScreeningRepository screenings;
	private final Clock clock;
	private final RegionService regions;

	public VenueSearchService(VenueRepository venues, EventRepository events, ScreeningRepository screenings,
			Clock clock, RegionService regions) {
		this.venues = venues;
		this.events = events;
		this.screenings = screenings;
		this.clock = clock;
		this.regions = regions;
	}

	/** Locais por página na busca ("Ver mais bares" traz a próxima). */
	public static final int PAGE_SIZE = 10;

	/** Quantos bares próximos aparecem na página de um bar. */
	public static final int NEARBY_SIZE = 6;

	@Transactional(readOnly = true)
	public VenueSearchResult search(VenueSearchParams params, String eventCode) {
		Long eventId = null;
		if (eventCode != null && !eventCode.isBlank()) {
			eventId = events.findByCode(eventCode).orElseThrow(() -> new NotFoundException("event.not-found")).getId();
		}

		// a origem: o aparelho, um bairro da região ou o centro da região
		Region region = regions.resolve(params.region());
		String originLabel = region.getLabel();
		double lat = region.getLatitude();
		double lng = region.getLongitude();
		if (params.hasDeviceLocation()) {
			originLabel = "sua localização";
			lat = params.lat();
			lng = params.lng();
		} else {
			var neighborhood = regions.neighborhood(region, params.neighborhood());
			if (neighborhood.isPresent()) {
				originLabel = neighborhood.get().name();
				lat = neighborhood.get().latitude();
				lng = neighborhood.get().longitude();
			}
		}

		String type = params.type() == null ? null : params.type().name();
		String amenities = String.join(",", params.amenities());
		boolean area = params.hasBounds();
		Double swLat = area ? params.swLat() : null;
		Double swLng = area ? params.swLng() : null;
		Double neLat = area ? params.neLat() : null;
		Double neLng = area ? params.neLng() : null;

		long total = venues.countPublic(type, eventId, amenities, params.amenities().size(), swLat, swLng, neLat, neLng, null,
				region.getId());
		List<VenueDistance> page = venues.searchPublic(lat, lng, type, eventId, amenities, params.amenities().size(),
				swLat, swLng, neLat, neLng, null, region.getId(), PAGE_SIZE, params.page() * PAGE_SIZE);
		boolean hasMore = (long) (params.page() + 1) * PAGE_SIZE < total;
		return new VenueSearchResult(area ? "a área do mapa" : originLabel, lat, lng, total, params.page(), hasMore,
				area, cards(page));
	}

	/** Os bares mais próximos de um bar (na mesma região), sem ele mesmo. */
	@Transactional(readOnly = true)
	public List<VenueCard> nearby(Venue venue, Region region) {
		return cards(venues.searchPublic(venue.getPlace().getLatitude(), venue.getPlace().getLongitude(), null, null, "",
				0, null, null, null, null, venue.getId(), region.getId(), NEARBY_SIZE, 0));
	}

	private List<VenueCard> cards(List<VenueDistance> page) {
		Map<Long, Venue> byId = venues.findAllWithPlaceAndAmenities(page.stream().map(VenueDistance::getVenueId).toList())
				.stream().collect(Collectors.toMap(Venue::getId, Function.identity()));
		List<Venue> ordered = page.stream().map(d -> byId.get(d.getVenueId())).toList();
		Map<Long, FixtureSummary> next = nextScreenings(ordered);
		return page.stream()
				.map(d -> card(byId.get(d.getVenueId()), d.getDistanceKm(), next.get(d.getVenueId())))
				.toList();
	}

	/** O próximo evento visível do catálogo de cada local (ao vivo ou o primeiro a começar). */
	private Map<Long, FixtureSummary> nextScreenings(List<Venue> list) {
		Map<Long, FixtureSummary> next = new HashMap<>();
		if (list.isEmpty()) {
			return next;
		}
		Instant now = Instant.now(clock);
		for (Screening s : screenings.findUpcoming(list, now.minus(LIVE_WINDOW))) {
			Event event = s.getEvent();
			if (EventVisibility.isVisible(event, now)) {
				next.putIfAbsent(s.getVenue().getId(), FixtureSummary.of(event));
			}
		}
		return next;
	}

	private static VenueCard card(Venue venue, double distanceKm, FixtureSummary next) {
		var place = venue.getPlace();
		return new VenueCard(
				venue.getSlug(),
				venue.getName(),
				VenueLabels.type(venue.getType()),
				place.getNeighborhood(),
				place.getCity(),
				distanceKm,
				Formats.distance(distanceKm),
				place.getLatitude(),
				place.getLongitude(),
				venue.getAmenities().stream().map(Amenity::getName).sorted(Comparator.naturalOrder()).toList(),
				hasAmenity(venue, "game_sound"),
				hasAmenity(venue, "big_screen"),
				next);
	}

	private static boolean hasAmenity(Venue venue, String slug) {
		return venue.getAmenities().stream().anyMatch(a -> a.getSlug().equals(slug));
	}
}
