package br.com.brzn.model.support;

import org.hibernate.Hibernate;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * Base de toda entidade: PK interno e igualdade (como no BRZN).
 *
 * <p>O {@code id} é interno e nunca sai da API nem chega aos templates. A igualdade é pelo id e
 * segura com proxies do Hibernate; entidades novas (sem id) só são iguais a si mesmas.
 */
@MappedSuperclass
public abstract class BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	protected BaseEntity() {
		// exigido pelo JPA
	}

	public Long getId() {
		return id;
	}

	@Override
	public final boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
		return id != null && id.equals(((BaseEntity) o).getId());
	}

	@Override
	public final int hashCode() {
		return Hibernate.getClass(this).hashCode();
	}
}
