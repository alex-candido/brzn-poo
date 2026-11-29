package br.com.brzn.service;

import java.text.Normalizer;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.brzn.dto.SearchResults;
import br.com.brzn.dto.SearchResults.SearchGroup;
import br.com.brzn.dto.SearchResults.SearchHit;
import br.com.brzn.model.Competitor;
import br.com.brzn.model.Event;
import br.com.brzn.model.Venue;
import br.com.brzn.repository.CompetitionRepository;
import br.com.brzn.repository.CompetitorRepository;
import br.com.brzn.repository.EventRepository;
import br.com.brzn.repository.VenueRepository;
import br.com.brzn.service.support.EventVisibility;
import br.com.brzn.service.support.VenueLabels;

/**
 * Busca global do header: times (levam ao próximo jogo), bares, bairros e competições. Ignora
 * acentos e maiúsculas ("ceara" encontra "Ceará"). A base é pequena, então a comparação é feita em
 * memória; num volume real, seria uma busca textual no banco (pg_trgm/unaccent).
 */
@Service
public class SearchService {

	/** Quantos resultados por grupo. */
	static final int GROUP_SIZE = 4;

	/** Termos com menos letras que isso não buscam nada. */
	static final int MIN_QUERY = 2;

	private final CompetitorRepository competitors;
	private final CompetitionRepository competitions;
	private final VenueRepository venues;
	private final EventRepository events;
	private final Clock clock;
	private final RegionService regions;

	public SearchService(CompetitorRepository competitors, CompetitionRepository competitions, VenueRepository venues,
			EventRepository events, Clock clock, RegionService regions) {
		this.competitors = competitors;
		this.competitions = competitions;
		this.venues = venues;
		this.events = events;
		this.clock = clock;
		this.regions = regions;
	}

	/** Busca global. Bares: só os das regiões atendidas. Bairros: os da região que o site está mostrando. */
	@Transactional(readOnly = true)
	public SearchResults search(String query, String regionSlug) {
		String q = normalize(query);
		if (q.length() < MIN_QUERY) {
			return new SearchResults(query == null ? "" : query.trim(), true, List.of());
		}
		Instant now = Instant.now(clock);
		List<Event> upcoming = events.findWindow(now.minus(Duration.ofHours(6)), now.plus(Duration.ofDays(30))).stream()
				.filter(e -> EventVisibility.isVisible(e, now))
				.toList();

		List<SearchGroup> groups = new ArrayList<>();
		add(groups, "Times", "shield", competitors.findAll().stream()
				.filter(c -> matches(c.getName(), q) || matches(c.getShortName(), q))
				.sorted(Comparator.comparing(Competitor::getName))
				.limit(GROUP_SIZE)
				.map(c -> teamHit(c, upcoming))
				.toList());
		add(groups, "Bares", "beer", venues.findAll().stream()
				.filter(Venue::isPublic)
				.filter(v -> matches(v.getName(), q))
				.filter(v -> regions.containing(v.getPlace().getLatitude(), v.getPlace().getLongitude()).isPresent())
				.sorted(Comparator.comparing(Venue::getName))
				.limit(GROUP_SIZE)
				.map(v -> new SearchHit(v.getName(), VenueLabels.type(v.getType()), "/venues/" + v.getSlug(), null))
				.toList());
		var region = regions.resolve(regionSlug);
		add(groups, "Bairros", "map-pin", regions.neighborhoods(region).stream()
				.filter(n -> matches(n.name(), q))
				.limit(GROUP_SIZE)
				.map(n -> new SearchHit(n.name(), "Bares perto de " + n.name(),
						RegionService.neighborhoodHref(region, n.name()), null))
				.toList());
		add(groups, "Competições", "trophy", competitions.findAll().stream()
				.filter(c -> matches(c.getName(), q))
				.limit(GROUP_SIZE)
				.map(c -> new SearchHit(c.getName(), c.getSport().getName(), "/?sport=" + c.getSport().getSlug(), null))
				.toList());
		return new SearchResults(query.trim(), groups.isEmpty(), groups);
	}

	/** O time leva ao próximo jogo dele; sem jogo marcado, ao painel do esporte. */
	private static SearchHit teamHit(Competitor team, List<Event> upcoming) {
		Optional<Event> next = upcoming.stream()
				.filter(e -> team.equals(e.getHomeCompetitor()) || team.equals(e.getAwayCompetitor()))
				.findFirst();
		String subtitle = next.map(e -> "Próximo jogo: " + e.getDisplayTitle()).orElse(team.getSport().getName());
		String href = next.map(e -> "/events/" + e.getCode() + "/" + e.getSlug())
				.orElse("/?sport=" + team.getSport().getSlug());
		return new SearchHit(team.getName(), subtitle, href, team.getShortName());
	}

	private static void add(List<SearchGroup> groups, String title, String icon, List<SearchHit> hits) {
		if (!hits.isEmpty()) {
			groups.add(new SearchGroup(title, icon, hits));
		}
	}

	private static boolean matches(String text, String normalizedQuery) {
		return text != null && normalize(text).contains(normalizedQuery);
	}

	static String normalize(String text) {
		if (text == null) return "";
		return Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT).trim();
	}
}
