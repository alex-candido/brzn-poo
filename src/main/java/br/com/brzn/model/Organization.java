package br.com.brzn.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.Archivable;
import br.com.brzn.model.support.PublicEntity;

/**
 * O cliente da plataforma (tenant): um bar, uma rede ou uma marca. É dona dos locais (D13).
 * Nunca é apagada, só arquivada (D15). O {@code id} é interno; a API usa {@code publicId} e {@code slug} (D16).
 */
@Entity
@Table(name = "organization")
public class Organization extends PublicEntity implements Archivable {

	/** Estável: não muda sozinho quando o nome muda (D16). */
	@Column(nullable = false, updatable = false, unique = true)
	private String slug;

	@Column(nullable = false)
	private String name;

	private Instant archivedAt;

	protected Organization() {
		// exigido pelo JPA
	}

	public Organization(String slug, String name) {
		this.slug = slug;
		this.name = name;
	}

	public String getSlug() { return slug; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	@Override
	public Instant getArchivedAt() { return archivedAt; }
	@Override
	public void setArchivedAt(Instant archivedAt) { this.archivedAt = archivedAt; }
}
