package br.com.brzn.service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.AmenityOption;
import br.com.brzn.dto.FixtureSummary;
import br.com.brzn.dto.NeighborhoodOption;
import br.com.brzn.dto.VenueDetail;
import br.com.brzn.dto.VenueTypeOption;
import br.com.brzn.exception.NotFoundException;
import br.com.brzn.model.Amenity;
import br.com.brzn.model.Venue;
import br.com.brzn.model.VenueType;
import br.com.brzn.repository.AmenityRepository;
import br.com.brzn.repository.ScreeningRepository;
import br.com.brzn.repository.VenueRepository;
import br.com.brzn.service.support.EventVisibility;
import br.com.brzn.service.support.Neighborhoods;
import br.com.brzn.service.support.VenueLabels;

/** Página do local (UC03) e as opções dos filtros de busca. */
@Service
public class VenueService {

	private final VenueRepository venues;
	private final AmenityRepository amenities;
	private final ScreeningRepository screenings;
	private final Clock clock;

	public VenueService(VenueRepository venues, AmenityRepository amenities, ScreeningRepository screenings,
			Clock clock) {
		this.venues = venues;
		this.amenities = amenities;
		this.screenings = screenings;
		this.clock = clock;
	}

	/** Só locais públicos (aprovados e não arquivados) têm página (RN20). */
	@Transactional(readOnly = true)
	public VenueDetail detail(String slug) {
		Venue venue = venues.findBySlug(slug).filter(Venue::isPublic)
				.orElseThrow(() -> new NotFoundException("venue.not-found"));
		Instant now = Instant.now(clock);
		List<FixtureSummary> upcoming = screenings.findUpcoming(List.of(venue), now.minus(Duration.ofHours(6))).stream()
				.map(s -> s.getEvent())
				.filter(e -> EventVisibility.isVisible(e, now))
				.map(FixtureSummary::of)
				.toList();
		var place = venue.getPlace();
		String number = place.getNumber() == null ? "s/n" : place.getNumber();
		return new VenueDetail(
				venue.getSlug(),
				venue.getName(),
				VenueLabels.type(venue.getType()),
				venue.getDescription(),
				venue.getPhone(),
				venue.getInstagram(),
				place.getStreet() + ", " + number + " · " + place.getNeighborhood() + ", " + place.getCity() + "/"
						+ place.getState(),
				place.getLatitude(),
				place.getLongitude(),
				venue.getAmenities().stream().map(Amenity::getName).sorted().toList(),
				venue.getOpeningHours().stream().map(VenueLabels::opening).toList(),
				upcoming);
	}

	@Transactional(readOnly = true)
	public List<AmenityOption> amenities(Set<String> selected) {
		return amenities.findAllByOrderByNameAsc().stream()
				.map(a -> new AmenityOption(a.getSlug(), a.getName(), selected.contains(a.getSlug())))
				.toList();
	}

	public List<NeighborhoodOption> neighborhoods(String selected) {
		return Neighborhoods.all().stream()
				.map(n -> new NeighborhoodOption(n.slug(), n.name(), n.slug().equals(selected)))
				.toList();
	}

	public List<VenueTypeOption> types(VenueType selected) {
		return Arrays.stream(VenueType.values())
				.filter(t -> t != VenueType.OTHER)
				.sorted(Comparator.comparing(VenueLabels::type))
				.map(t -> new VenueTypeOption(t.name(), VenueLabels.type(t), t == selected))
				.toList();
	}
}
