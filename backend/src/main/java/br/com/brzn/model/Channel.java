package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: channel
//
//  id    bigint                  not null, primary key, identity
//  slug  character varying(50)   not null
//  name  character varying(100)  not null
//  type  character varying(20)   not null
//
// Indexes:
//  channel_pkey: UNIQUE btree (id)
//  uq_channel_slug: UNIQUE btree (slug)
//
// Checks:
//  channel_type_check: CHECK (((type)::text = ANY ((ARRAY['OPEN_TV'::character varying, 'PAY_TV'::character varying, 'STREAMING'::character varying, 'PPV'::character varying])::text[])))
//  ck_channel_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//
// Referenced by:
//  event_broadcast (event_broadcast_channel_id_fkey)
//
// == End of Schema Information ==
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
