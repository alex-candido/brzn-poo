package br.com.brzn.model.support;

import java.time.Instant;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

/**
 * Entidade com {@code created_at} e {@code updated_at} (o "timestamps" do Rails),
 * preenchidos pelo Spring Data JPA Auditing.
 */
@MappedSuperclass
public abstract class TimestampedEntity extends BaseEntity {

	@CreatedDate
	@Column(nullable = false, updatable = false)
	private Instant createdAt;

	@LastModifiedDate
	@Column(nullable = false)
	private Instant updatedAt;

	public Instant getCreatedAt() { return createdAt; }
	public Instant getUpdatedAt() { return updatedAt; }
}
