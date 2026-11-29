package br.com.brzn.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import br.com.brzn.model.support.PublicCode;
import br.com.brzn.model.support.TimestampedEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: event
//
//  id                  bigint                    not null, primary key, identity
//  competition_id      bigint                    not null
//  code                character(8)              not null
//  slug                character varying(160)    not null
//  home_competitor_id  bigint                    null
//  away_competitor_id  bigint                    null
//  title               character varying(200)    null
//  season              character varying(20)     null
//  round               character varying(100)    null
//  starts_at           timestamp with time zone  not null
//  status              character varying(20)     not null, default 'SCHEDULED'::character varying
//  created_at          timestamp with time zone  not null, default now()
//  updated_at          timestamp with time zone  not null, default now()
//
// Indexes:
//  event_pkey: UNIQUE btree (id)
//  ix_event_competition_starts_at: btree (competition_id, starts_at)
//  ix_event_starts_at: btree (starts_at)
//  uq_event_code: UNIQUE btree (code)
//
// Foreign keys:
//  event_away_competitor_id_fkey: FOREIGN KEY (away_competitor_id) REFERENCES competitor(id)
//  event_competition_id_fkey: FOREIGN KEY (competition_id) REFERENCES competition(id)
//  event_home_competitor_id_fkey: FOREIGN KEY (home_competitor_id) REFERENCES competitor(id)
//
// Checks:
//  ck_event_code: CHECK ((code ~ '^[0-9A-HJKMNP-TV-Z]{8}$'::text))
//  ck_event_competitors: CHECK (((home_competitor_id IS DISTINCT FROM away_competitor_id) OR (home_competitor_id IS NULL)))
//  ck_event_identity: CHECK (((title IS NOT NULL) OR ((home_competitor_id IS NOT NULL) AND (away_competitor_id IS NOT NULL))))
//  ck_event_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//  ck_event_status: CHECK (((status)::text = ANY ((ARRAY['SCHEDULED'::character varying, 'LIVE'::character varying, 'FINISHED'::character varying, 'POSTPONED'::character varying, 'CANCELLED'::character varying])::text[])))
//
// Referenced by:
//  event_broadcast (event_broadcast_event_id_fkey)
//  screening (screening_event_id_fkey)
//
// == End of Schema Information ==
/**
 * O jogo, a luta ou a corrida. No BRZN vem sempre do provedor (RN06, D14); aqui vem do seed.
 * Tem mandante e visitante ou um título (UFC 320, GP de Interlagos), e passa em um ou mais canais.
 *
 * <p>Na URL pública é identificado pelo {@code code} (8 caracteres) + {@code slug} decorativo:
 * {@code /jogos/{code}/{slug}} (D16).
 */
@Entity
@Table(name = "event")
public class Event extends TimestampedEntity {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "competition_id", nullable = false, updatable = false)
	private Competition competition;

	@Column(nullable = false, updatable = false, unique = true, columnDefinition = "bpchar(8)")
	private String code;

	/** Decorativo na URL e não único: o mesmo clássico se repete todo ano. */
	@Column(nullable = false)
	private String slug;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "home_competitor_id")
	private Competitor homeCompetitor;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "away_competitor_id")
	private Competitor awayCompetitor;

	/** Para eventos sem mandante e visitante (UFC 320, GP de Interlagos). */
	private String title;

	private String season;

	private String round;

	@Column(nullable = false)
	private Instant startsAt;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EventStatus status = EventStatus.SCHEDULED;

	/** Onde o evento passa (RF03). */
	@ManyToMany
	@JoinTable(name = "event_broadcast",
			joinColumns = @JoinColumn(name = "event_id"),
			inverseJoinColumns = @JoinColumn(name = "channel_id"))
	private Set<Channel> channels = new HashSet<>();

	protected Event() {
		// exigido pelo JPA
	}

	public Event(Competition competition, String slug, Instant startsAt) {
		this.competition = competition;
		this.slug = slug;
		this.startsAt = startsAt;
		this.code = PublicCode.generate();
	}

	/** Partida entre dois competidores (futebol, basquete). */
	public void between(Competitor home, Competitor away) {
		this.homeCompetitor = home;
		this.awayCompetitor = away;
	}

	/** Título de exibição: o {@code title} ou "Mandante x Visitante". */
	public String getDisplayTitle() {
		if (title != null) {
			return title;
		}
		return homeCompetitor.getName() + " x " + awayCompetitor.getName();
	}

	/** Passa a ser transmitido no canal (RF34). */
	public void broadcastOn(Channel channel) {
		channels.add(channel);
	}

	public Competition getCompetition() { return competition; }
	public String getCode() { return code; }
	public String getSlug() { return slug; }
	public void setSlug(String slug) { this.slug = slug; }
	public Competitor getHomeCompetitor() { return homeCompetitor; }
	public Competitor getAwayCompetitor() { return awayCompetitor; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getSeason() { return season; }
	public void setSeason(String season) { this.season = season; }
	public String getRound() { return round; }
	public void setRound(String round) { this.round = round; }
	public Instant getStartsAt() { return startsAt; }
	public void setStartsAt(Instant startsAt) { this.startsAt = startsAt; }
	public Set<Channel> getChannels() { return channels; }
	public EventStatus getStatus() { return status; }
	public void setStatus(EventStatus status) { this.status = status; }
}
