package br.com.brzn.config;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.model.Channel;
import br.com.brzn.model.ChannelType;
import br.com.brzn.model.Competition;
import br.com.brzn.model.Competitor;
import br.com.brzn.model.CompetitorType;
import br.com.brzn.model.Event;
import br.com.brzn.model.EventStatus;
import br.com.brzn.model.OpeningPeriod;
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
import br.com.brzn.repository.ScreeningRepository;
import br.com.brzn.repository.SportRepository;
import br.com.brzn.repository.VenueRepository;

/**
 * Dados de desenvolvimento: organizações, locais em Fortaleza, competições, competidores, canais,
 * eventos (relativos ao momento em que a aplicação sobe) e o catálogo de exibição.
 *
 * <p>Esportes e comodidades são dados de referência e vêm das migrations. O seeder é idempotente:
 * não faz nada se já existir alguma organização.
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
	private final VenueRepository venues;
	private final AmenityRepository amenities;
	private final ScreeningRepository screenings;
	private final Clock clock;

	public DevSeeder(SportRepository sports, CompetitionRepository competitions, CompetitorRepository competitors,
			ChannelRepository channels, EventRepository events, OrganizationRepository organizations,
			PlaceRepository places, VenueRepository venues, AmenityRepository amenities,
			ScreeningRepository screenings, Clock clock) {
		this.sports = sports;
		this.competitions = competitions;
		this.competitors = competitors;
		this.channels = channels;
		this.events = events;
		this.organizations = organizations;
		this.places = places;
		this.venues = venues;
		this.amenities = amenities;
		this.screenings = screenings;
		this.clock = clock;
	}

	@Override
	@Transactional
	public void run(String... args) {
		if (organizations.count() > 0) {
			return;
		}
		Instant now = Instant.now(clock).truncatedTo(ChronoUnit.HOURS);

		Sport futebol = sport("futebol");
		Sport mma = sport("mma");
		Sport f1 = sport("f1");

		Competition brasileirao = competition(futebol, "brasileirao-serie-a", "Brasileirão Série A");
		Competition copaDoBrasil = competition(futebol, "copa-do-brasil", "Copa do Brasil");
		Competition ufc = competition(mma, "ufc", "UFC");
		Competition formula1 = competition(f1, "formula-1", "Fórmula 1");

		Competitor fortaleza = club(futebol, "fortaleza", "Fortaleza", "FOR");
		Competitor ceara = club(futebol, "ceara", "Ceará", "CEA");
		Competitor flamengo = club(futebol, "flamengo", "Flamengo", "FLA");
		Competitor palmeiras = club(futebol, "palmeiras", "Palmeiras", "PAL");
		Competitor bahia = club(futebol, "bahia", "Bahia", "BAH");
		Competitor corinthians = club(futebol, "corinthians", "Corinthians", "COR");
		Competitor saoPaulo = club(futebol, "sao-paulo", "São Paulo", "SAO");
		Competitor gremio = club(futebol, "gremio", "Grêmio", "GRE");

		Channel globo = channel("globo", "Globo", ChannelType.OPEN_TV);
		Channel premiere = channel("premiere", "Premiere", ChannelType.PAY_TV);
		Channel sportv = channel("sportv", "SporTV", ChannelType.PAY_TV);
		Channel band = channel("band", "Band", ChannelType.OPEN_TV);
		Channel primeVideo = channel("prime-video", "Prime Video", ChannelType.STREAMING);
		Channel fightPass = channel("ufc-fight-pass", "UFC Fight Pass", ChannelType.STREAMING);

		Event fortalezaCeara = match(brasileirao, fortaleza, ceara, now.plus(Duration.ofHours(2)), "38ª rodada",
				globo, premiere);
		Event saoPauloGremio = match(brasileirao, saoPaulo, gremio, now.minus(Duration.ofHours(1)), "38ª rodada",
				premiere);
		saoPauloGremio.setStatus(EventStatus.LIVE);
		Event flamengoPalmeiras = match(brasileirao, flamengo, palmeiras, now.plus(Duration.ofDays(1)), "38ª rodada",
				globo, premiere);
		Event cearaCorinthians = match(copaDoBrasil, ceara, corinthians, now.plus(Duration.ofDays(2)), "Final",
				primeVideo, sportv);
		Event ufc320 = titled(ufc, "UFC 320: Pereira x Ankalaev", now.plus(Duration.ofDays(3)), band, fightPass);
		Event fortalezaBahia = match(brasileirao, fortaleza, bahia, now.plus(Duration.ofDays(4)), "1ª rodada",
				premiere);
		Event gpSaoPaulo = titled(formula1, "GP de São Paulo", now.plus(Duration.ofDays(5)), band);

		Organization arenaGroup = organization("arena-group", "Arena Group");
		Organization botecos = organization("botecos-de-fortaleza", "Botecos de Fortaleza");
		Organization cantinas = organization("cantinas-iracema", "Cantinas Iracema");

		Venue arena = venue(arenaGroup, "arena-sports-bar", "Arena Sports Bar", VenueType.SPORTS_BAR,
				place("Av. Dom Luís", "1200", "Aldeota", "60160230", -3.7360, -38.4975),
				"Oito telões, som do jogo em todas as áreas e chopp gelado.",
				List.of("big_screen", "multiple_screens", "game_sound", "wifi", "food", "air_conditioning"));
		Venue octogono = venue(arenaGroup, "octogono-bar", "Octógono Bar", VenueType.BAR,
				place("Rua Carlos Vasconcelos", "850", "Aldeota", "60115170", -3.7380, -38.4995),
				"O bar das lutas: todo card do UFC no telão.",
				List.of("big_screen", "game_sound", "wifi"));
		Venue meirelesPub = venue(arenaGroup, "meireles-pub", "Meireles Pub", VenueType.PUB,
				place("Av. Beira Mar", "2500", "Meireles", "60165121", -3.7262, -38.4927),
				"Pub de frente para o mar, com telão na área externa.",
				List.of("big_screen", "outdoor_area", "wifi", "food"));
		Venue botecoVarjota = venue(botecos, "boteco-da-varjota", "Boteco da Varjota", VenueType.BAR,
				place("Rua Frederico Borges", "400", "Varjota", "60175040", -3.7340, -38.4875),
				"Boteco raiz, petiscos e o jogo na TV.",
				List.of("outdoor_area", "food", "pet_friendly"));
		Venue barDoZe = venue(botecos, "bar-do-ze", "Bar do Zé", VenueType.BAR,
				place("Av. da Universidade", "2100", "Benfica", "60020180", -3.7400, -38.5390),
				"Tradicional do Benfica, ponto de encontro da torcida.",
				List.of("multiple_screens", "outdoor_area", "pet_friendly"));
		Venue cervejariaBenfica = venue(botecos, "cervejaria-benfica", "Cervejaria Benfica", VenueType.BREWERY,
				place("Rua Marechal Deodoro", "300", "Benfica", "60020060", -3.7415, -38.5370),
				"Cervejas artesanais e as corridas de F1.",
				List.of("big_screen", "food", "parking"));
		Venue cantinaIracema = venue(cantinas, "cantina-iracema", "Cantina Iracema", VenueType.RESTAURANT,
				place("Rua dos Tabajaras", "150", "Praia de Iracema", "60060510", -3.7205, -38.5160),
				"Massas, pizzas e os jogos grandes no salão.",
				List.of("food", "wifi", "air_conditioning", "accessible"));
		// Sem catálogo de exibição, de propósito: mostra o estado "sem jogos programados".
		venue(cantinas, "restaurante-do-centro", "Restaurante do Centro",
				VenueType.RESTAURANT,
				place("Rua Guilherme Rocha", "100", "Centro", "60030140", -3.7275, -38.5270),
				"Almoço executivo com TV ligada no noticiário esportivo.",
				List.of("food", "accessible"));

		Map<Venue, List<Event>> catalog = Map.of(
				arena, List.of(fortalezaCeara, saoPauloGremio, flamengoPalmeiras, ufc320, fortalezaBahia),
				octogono, List.of(ufc320, fortalezaCeara),
				meirelesPub, List.of(fortalezaCeara, gpSaoPaulo, cearaCorinthians),
				botecoVarjota, List.of(fortalezaCeara),
				barDoZe, List.of(cearaCorinthians, fortalezaBahia),
				cervejariaBenfica, List.of(gpSaoPaulo, flamengoPalmeiras),
				cantinaIracema, List.of(flamengoPalmeiras));
		catalog.forEach((venue, list) -> list.forEach(event -> screenings.save(new Screening(venue, event))));
	}

	private Sport sport(String slug) {
		return sports.findBySlug(slug).orElseThrow();
	}

	private Competition competition(Sport sport, String slug, String name) {
		Competition competition = new Competition(sport, slug, name);
		competition.setCountry("Brasil");
		return competitions.save(competition);
	}

	private Competitor club(Sport sport, String slug, String name, String shortName) {
		Competitor competitor = new Competitor(sport, slug, CompetitorType.CLUB, name);
		competitor.setShortName(shortName);
		return competitors.save(competitor);
	}

	private Channel channel(String slug, String name, ChannelType type) {
		return channels.save(new Channel(slug, name, type));
	}

	private Event match(Competition competition, Competitor home, Competitor away, Instant startsAt, String round,
			Channel... on) {
		Event event = new Event(competition, home.getSlug() + "-x-" + away.getSlug(), startsAt);
		event.between(home, away);
		event.setSeason("2026");
		event.setRound(round);
		for (Channel channel : on) {
			event.broadcastOn(channel);
		}
		return events.save(event);
	}

	private Event titled(Competition competition, String title, Instant startsAt, Channel... on) {
		Event event = new Event(competition, slugify(title), startsAt);
		event.setTitle(title);
		event.setSeason("2026");
		for (Channel channel : on) {
			event.broadcastOn(channel);
		}
		return events.save(event);
	}

	private Organization organization(String slug, String name) {
		return organizations.save(new Organization(slug, name));
	}

	private Place place(String street, String number, String neighborhood, String postalCode, double lat, double lng) {
		Place place = new Place(street, "Fortaleza", "CE", postalCode, Place.point(lat, lng));
		place.setNumber(number);
		place.setNeighborhood(neighborhood);
		return places.save(place);
	}

	private Venue venue(Organization organization, String slug, String name, VenueType type, Place place,
			String description, List<String> amenitySlugs) {
		Venue venue = new Venue(organization, place, slug, name, type);
		venue.setDescription(description);
		venue.setPhone("(85) 3000-0000");
		venue.setInstagram("@" + slug.replace("-", ""));
		venue.setStatus(VenueStatus.APPROVED);
		venue.setOpeningHours(List.of(
				new OpeningPeriod(DayOfWeek.WEDNESDAY, "17:00", "00:00"),
				new OpeningPeriod(DayOfWeek.FRIDAY, "17:00", "02:00"),
				new OpeningPeriod(DayOfWeek.SATURDAY, "12:00", "02:00"),
				new OpeningPeriod(DayOfWeek.SUNDAY, "12:00", "22:00")));
		amenitySlugs.forEach(a -> venue.getAmenities().add(amenities.findBySlug(a).orElseThrow()));
		return venues.save(venue);
	}

	private static String slugify(String text) {
		String ascii = java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFD).replaceAll("\\p{M}", "");
		return ascii.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
	}
}
