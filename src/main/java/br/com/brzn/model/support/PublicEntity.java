package br.com.brzn.model.support;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

/**
 * Entidade acessada por id na API: ganha {@code public_id} (UUID v7, gerado pela aplicação) além
 * dos timestamps. A API só conhece o {@code publicId}; o PK continua interno (D16).
 */
@MappedSuperclass
public abstract class PublicEntity extends TimestampedEntity {

	@UuidGenerator(style = UuidGenerator.Style.VERSION_7)
	@Column(nullable = false, updatable = false, unique = true)
	private UUID publicId;

	public UUID getPublicId() { return publicId; }
}
