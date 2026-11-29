package br.com.brzn.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.Archivable;
import br.com.brzn.model.support.PublicEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: organization
//
//  id           bigint                    not null, primary key, identity
//  public_id    uuid                      not null
//  slug         character varying(120)    not null
//  name         character varying(150)    not null
//  archived_at  timestamp with time zone  null
//  created_at   timestamp with time zone  not null, default now()
//  updated_at   timestamp with time zone  not null, default now()
//
// Indexes:
//  organization_pkey: UNIQUE btree (id)
//  uq_organization_public_id: UNIQUE btree (public_id)
//  uq_organization_slug: UNIQUE btree (slug)
//
// Checks:
//  ck_organization_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//
// Referenced by:
//  venue (venue_organization_id_fkey)
//
// == End of Schema Information ==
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
