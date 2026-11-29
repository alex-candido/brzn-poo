package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: amenity
//
//  id    bigint                  not null, primary key, identity
//  slug  character varying(50)   not null
//  name  character varying(100)  not null
//
// Indexes:
//  amenity_pkey: UNIQUE btree (id)
//  uq_amenity_slug: UNIQUE btree (slug)
//
// Checks:
//  ck_amenity_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(_[a-z0-9]+)*$'::text))
//
// Referenced by:
//  venue_amenity (venue_amenity_amenity_id_fkey)
//
// == End of Schema Information ==
/**
 * Comodidade (telão, área externa...). Taxonomia fixa, criada por migration: o local escolhe, não cria (RN27).
 * O {@code slug} é a chave natural na API (D16).
 */
@Entity
@Table(name = "amenity")
public class Amenity extends BaseEntity {

	@Column(nullable = false, updatable = false, unique = true)
	private String slug;

	@Column(nullable = false)
	private String name;

	protected Amenity() {
		// exigido pelo JPA
	}

	public String getSlug() { return slug; }
	public String getName() { return name; }
}
