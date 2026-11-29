package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import br.com.brzn.model.support.TimestampedEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: competition
//
//  id          bigint                    not null, primary key, identity
//  sport_id    bigint                    not null
//  slug        character varying(120)    not null
//  name        character varying(150)    not null
//  country     character varying(100)    null
//  created_at  timestamp with time zone  not null, default now()
//  updated_at  timestamp with time zone  not null, default now()
//
// Indexes:
//  competition_pkey: UNIQUE btree (id)
//  uq_competition_slug: UNIQUE btree (sport_id, slug)
//
// Foreign keys:
//  competition_sport_id_fkey: FOREIGN KEY (sport_id) REFERENCES sport(id)
//
// Checks:
//  ck_competition_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//
// Referenced by:
//  event (event_competition_id_fkey)
//
// == End of Schema Information ==
/**
 * Campeonato ou torneio (Brasileirão, Libertadores, UFC...). No BRZN vem do provedor esportivo;
 * aqui vem do seed. É endereçado pelo {@code slug} dentro do esporte (D16).
 */
@Entity
@Table(name = "competition")
public class Competition extends TimestampedEntity {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "sport_id", nullable = false, updatable = false)
	private Sport sport;

	@Column(nullable = false, updatable = false)
	private String slug;

	@Column(nullable = false)
	private String name;

	private String country;

	protected Competition() {
		// exigido pelo JPA
	}

	public Competition(Sport sport, String slug, String name) {
		this.sport = sport;
		this.slug = slug;
		this.name = name;
	}

	public Sport getSport() { return sport; }
	public String getSlug() { return slug; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getCountry() { return country; }
	public void setCountry(String country) { this.country = country; }
}
