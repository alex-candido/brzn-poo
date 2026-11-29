package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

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
