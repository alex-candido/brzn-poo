package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import br.com.brzn.model.support.TimestampedEntity;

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
