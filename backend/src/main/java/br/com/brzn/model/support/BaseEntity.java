package br.com.brzn.model.support;

import org.hibernate.Hibernate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * Base de toda entidade (equivalente a um concern do Rails, via herança JPA): PK interno e igualdade.
 *
 * <ul>
 * <li>O {@code id} é interno e nunca sai da API (D16).</li>
 * <li>Igualdade pelo id, segura com proxies do Hibernate: duas instâncias são iguais se forem da mesma
 * classe e tiverem o mesmo id. Entidades novas (sem id) só são iguais a si mesmas.</li>
 * <li>O {@link AuditingEntityListener} preenche os campos {@code @CreatedDate}/{@code @LastModifiedDate}
 * das subclasses (Spring Data JPA Auditing).</li>
 * </ul>
 */
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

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
