package br.com.brzn.config;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.config.support.CsvSeedFile;
import br.com.brzn.config.support.CsvSeedFile.Row;
import br.com.brzn.model.Channel;
import br.com.brzn.model.ChannelType;
import br.com.brzn.model.Competition;
import br.com.brzn.model.Competitor;
import br.com.brzn.model.CompetitorType;
import br.com.brzn.model.Event;
import br.com.brzn.model.EventStatus;
import br.com.brzn.model.OpeningPeriod;
import br.com.brzn.model.Region;
import br.com.brzn.model.Organization;
import br.com.brzn.model.Place;
import br.com.brzn.model.Screening;
import br.com.brzn.model.Sport;
import br.com.brzn.model.Venue;
import br.com.brzn.model.VenueStatus;
import br.com.brzn.model.VenueType;
import br.com.brzn.repository.AmenityRepository;
import br.com.brzn.repository.ChannelRepository;
import br.com.brzn.repository.CompetitionRepository;
import br.com.brzn.repository.CompetitorRepository;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.repository.OrganizationRepository;
import br.com.brzn.repository.PlaceRepository;
import br.com.brzn.repository.RegionRepository;
import br.com.brzn.repository.ScreeningRepository;
import br.com.brzn.repository.SportRepository;
import br.com.brzn.repository.VenueRepository;

/**
 * Dados de desenvolvimento, lidos dos CSVs em {@code resources/seed/}: regiões atendidas, organizações, locais,
 * competições, competidores, canais, eventos e o catálogo de exibição. Esportes e comodidades são
 * dados de referência e vêm das migrations.
 *
 * <p>Os horários dos eventos são relativos ao momento em que a aplicação sobe, para a demonstração
 * sempre ter jogos futuros. Idempotente: não faz nada se já existir alguma organização. Liga e
 * desliga por BRZN_SEED_ENABLED.
 */
@Component
public class DevSeeder implements CommandLineRunner {

	private final SportRepository sports;
	private final CompetitionRepository competitions;
	private final CompetitorRepository competitors;
	private final ChannelRepository channels;
	private final EventRepository events;
	private final OrganizationRepository organizations;
	private final PlaceRepository places;
	private final RegionRepository regions;
	private final VenueRepository venues;
	private final AmenityRepository amenities;
	private final ScreeningRepository screenings;
	private final Clock clock;
	private final BrznProperties properties;

	public DevSeeder(SportRepository sports, CompetitionRepository competitions, CompetitorRepository competitors,
			ChannelRepository channels, EventRepository events, OrganizationRepository organizations,
			PlaceRepository places, RegionRepository regions, VenueRepository venues, AmenityRepository amenities,
			ScreeningRepository screenings, Clock clock, BrznProperties properties) {
		this.sports = sports;
		this.competitions = competitions;
		this.competitors = competitors;
		this.channels = channels;
		this.events = events;
		this.organizations = organizations;
		this.places = places;
		this.regions = regions;
		this.venues = venues;
		this.amenities = amenities;
		this.screenings = screenings;
		this.clock = clock;
		this.properties = properties;
	}

	@Override
	@Transactional
	public void run(String... args) {
		if (!properties.seed().enabled()) {
			return;
		}
		// separado do resto: bancos criados antes da tabela region também recebem as regiões
		if (regions.count() == 0) {
			seedRegions();
		}
		if (organizations.count() > 0) {
			refreshEventTimes();
			return;
		}
		Map<String, Organization> orgs = seedOrganizations();
		Map<String, Competition> comps = seedCompetitions();
		Map<String, Competitor> teams = seedCompetitors();
		Map<String, Channel> chans = seedChannels();
		Map<String, Event> evts = seedEvents(comps, teams, chans);
		Map<String, Venue> vens = seedVenues(orgs);
		for (Row row : CsvSeedFile.read("screenings.csv")) {
			screenings.save(new Screening(vens.get(row.require("venue")), evts.get(row.require("event"))));
		}
	}

	/**
	 * O banco persiste entre execuções: sem isto, os horários do seed (relativos à primeira carga)
	 * ficariam no passado. A cada subida, os eventos do CSV voltam a ser relativos a agora.
	 */
	private void refreshEventTimes() {
		Instant now = Instant.now(clock).truncatedTo(ChronoUnit.HOURS);
		for (Row row : CsvSeedFile.read("events.csv")) {
			events.findFirstBySlug(row.require("slug")).ifPresent(event -> {
				event.setStartsAt(now.plus(Duration.ofHours(Long.parseLong(row.require("starts_in_hours")))));
				event.setStatus(EventStatus.valueOf(row.require("status")));
			});
		}
	}

	private void seedRegions() {
		for (Row row : CsvSeedFile.read("regions.csv")) {
			Region region = new Region(row.require("slug"), row.require("name"), row.require("state"),
					Place.point(Double.parseDouble(row.require("latitude")), Double.parseDouble(row.require("longitude"))),
					Double.parseDouble(row.require("radius_km")));
			region.setActive(Boolean.parseBoolean(row.require("active")));
			region.setDefault(Boolean.parseBoolean(row.require("default")));
			regions.save(region);
		}
	}

	private Map<String, Organization> seedOrganizations() {
		Map<String, Organization> bySlug = new HashMap<>();
		for (Row row : CsvSeedFile.read("organizations.csv")) {
			bySlug.put(row.require("slug"), organizations.save(new Organization(row.require("slug"), row.require("name"))));
		}
		return bySlug;
	}

	private Map<String, Competition> seedCompetitions() {
		Map<String, Competition> bySlug = new HashMap<>();
		for (Row row : CsvSeedFile.read("competitions.csv")) {
			Competition competition = new Competition(sport(row.require("sport")), row.require("slug"), row.require("name"));
			competition.setCountry(row.get("country"));
			bySlug.put(row.require("slug"), competitions.save(competition));
		}
		return bySlug;
	}

	private Map<String, Competitor> seedCompetitors() {
		Map<String, Competitor> bySlug = new HashMap<>();
		for (Row row : CsvSeedFile.read("competitors.csv")) {
			Competitor competitor = new Competitor(sport(row.require("sport")), row.require("slug"),
					CompetitorType.valueOf(row.require("type")), row.require("name"));
			competitor.setShortName(row.get("short_name"));
			bySlug.put(row.require("slug"), competitors.save(competitor));
		}
		return bySlug;
	}

	private Map<String, Channel> seedChannels() {
		Map<String, Channel> bySlug = new HashMap<>();
		for (Row row : CsvSeedFile.read("channels.csv")) {
			bySlug.put(row.require("slug"), channels.save(
					new Channel(row.require("slug"), row.require("name"), ChannelType.valueOf(row.require("type")))));
		}
		return bySlug;
	}

	private Map<String, Event> seedEvents(Map<String, Competition> comps, Map<String, Competitor> teams,
			Map<String, Channel> chans) {
		Instant now = Instant.now(clock).truncatedTo(ChronoUnit.HOURS);
		Map<String, Event> bySlug = new HashMap<>();
		for (Row row : CsvSeedFile.read("events.csv")) {
			Instant startsAt = now.plus(Duration.ofHours(Long.parseLong(row.require("starts_in_hours"))));
			Event event = new Event(comps.get(row.require("competition")), row.require("slug"), startsAt);
			if (row.get("title") != null) {
				event.setTitle(row.get("title"));
			} else {
				event.between(teams.get(row.require("home")), teams.get(row.require("away")));
			}
			event.setSeason(row.get("season"));
			event.setRound(row.get("round"));
			event.setStatus(EventStatus.valueOf(row.require("status")));
			row.list("channels").forEach(slug -> event.broadcastOn(chans.get(slug)));
			bySlug.put(row.require("slug"), events.save(event));
		}
		return bySlug;
	}

	private Map<String, Venue> seedVenues(Map<String, Organization> orgs) {
		List<OpeningPeriod> openingHours = CsvSeedFile.read("opening-hours.csv").stream()
				.map(row -> new OpeningPeriod(DayOfWeek.valueOf(row.require("day")), row.require("opens"),
						row.require("closes")))
				.toList();
		Map<String, Venue> bySlug = new HashMap<>();
		for (Row row : CsvSeedFile.read("venues.csv")) {
			Place place = new Place(row.require("street"), row.require("city"), row.require("state"), row.require("postal_code"),
					Place.point(Double.parseDouble(row.require("latitude")), Double.parseDouble(row.require("longitude"))));
			place.setNumber(row.get("number"));
			place.setNeighborhood(row.get("neighborhood"));

			Venue venue = new Venue(orgs.get(row.require("organization")), places.save(place), row.require("slug"),
					row.require("name"), VenueType.valueOf(row.require("type")));
			venue.setDescription(row.get("description"));
			venue.setPhone(row.get("phone"));
			venue.setInstagram(row.get("instagram"));
			venue.setOpeningHours(openingHours);
			venue.setStatus(VenueStatus.APPROVED);
			row.list("amenities").forEach(slug -> venue.getAmenities().add(amenities.findBySlug(slug).orElseThrow()));
			bySlug.put(row.require("slug"), venues.save(venue));
		}
		return bySlug;
	}

	private Sport sport(String slug) {
		return sports.findBySlug(slug).orElseThrow(() -> new IllegalStateException("Esporte inexistente no seed: " + slug));
	}
}
