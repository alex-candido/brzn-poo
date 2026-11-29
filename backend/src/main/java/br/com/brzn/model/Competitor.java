package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import br.com.brzn.model.support.TimestampedEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: competitor
//
//  id          bigint                    not null, primary key, identity
//  sport_id    bigint                    not null
//  slug        character varying(120)    not null
//  type        character varying(20)     not null
//  name        character varying(150)    not null
//  short_name  character varying(50)     null
//  created_at  timestamp with time zone  not null, default now()
//  updated_at  timestamp with time zone  not null, default now()
//
// Indexes:
//  competitor_pkey: UNIQUE btree (id)
//  uq_competitor_slug: UNIQUE btree (sport_id, slug)
//
// Foreign keys:
//  competitor_sport_id_fkey: FOREIGN KEY (sport_id) REFERENCES sport(id)
//
// Checks:
//  ck_competitor_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//  competitor_type_check: CHECK (((type)::text = ANY ((ARRAY['CLUB'::character varying, 'NATIONAL_TEAM'::character varying, 'ATHLETE'::character varying])::text[])))
//
// Referenced by:
//  event (event_away_competitor_id_fkey)
//  event (event_home_competitor_id_fkey)
//
// == End of Schema Information ==
/**
 * Quem disputa um evento: clube, seleção ou atleta. O "Flamengo" do futebol e o do basquete são
 * competidores diferentes, cada um com o seu slug dentro do esporte (D16).
 */
@Entity
@Table(name = "competitor")
public class Competitor extends TimestampedEntity {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "sport_id", nullable = false, updatable = false)
	private Sport sport;

	@Column(nullable = false, updatable = false)
	private String slug;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private CompetitorType type;

	@Column(nullable = false)
	private String name;

	private String shortName;

	protected Competitor() {
		// exigido pelo JPA
	}

	public Competitor(Sport sport, String slug, CompetitorType type,
			String name) {
		this.sport = sport;
		this.slug = slug;
		this.type = type;
		this.name = name;
	}

	public Sport getSport() { return sport; }
	public String getSlug() { return slug; }
	public CompetitorType getType() { return type; }
	public void setType(CompetitorType type) { this.type = type; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getShortName() { return shortName; }
	public void setShortName(String shortName) { this.shortName = shortName; }
}
