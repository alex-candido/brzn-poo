package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

/**
 * Canal de TV ou plataforma de streaming. Cadastrado pela operação, porque nenhuma API entrega
 * os canais brasileiros de forma confiável (D4). O {@code slug} é a chave natural na API (D16).
 */
@Entity
@Table(name = "channel")
public class Channel extends BaseEntity {

	@Column(nullable = false, updatable = false, unique = true)
	private String slug;

	@Column(nullable = false)
	private String name;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ChannelType type;

	protected Channel() {
		// exigido pelo JPA
	}

	public Channel(String slug, String name, ChannelType type) {
		this.slug = slug;
		this.name = name;
		this.type = type;
	}

	public String getSlug() { return slug; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public ChannelType getType() { return type; }
	public void setType(ChannelType type) { this.type = type; }
}
