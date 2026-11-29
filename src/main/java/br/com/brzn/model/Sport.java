package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: sport
//
//  id             bigint                  not null, primary key, identity
//  slug           character varying(50)   not null
//  name           character varying(100)  not null
//  display_order  integer                 not null
//  visible        boolean                 not null, default true
//
// Indexes:
//  sport_pkey: UNIQUE btree (id)
//  uq_sport_slug: UNIQUE btree (slug)
//
// Checks:
//  ck_sport_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//
// Referenced by:
//  competition (competition_sport_id_fkey)
//  competitor (competitor_sport_id_fkey)
//
// == End of Schema Information ==
/**
 * Modalidade (futebol, MMA, F1...). Lista fixa, criada por migration. O admin só muda a ordem e a
 * visibilidade no painel (RN04). O {@code slug} é a chave natural na API (D16).
 */
@Entity
@Table(name = "sport")
public class Sport extends BaseEntity {

	@Column(nullable = false, updatable = false, unique = true)
	private String slug;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private int displayOrder;

	@Column(nullable = false)
	private boolean visible = true;

	protected Sport() {
		// exigido pelo JPA
	}

	public String getSlug() { return slug; }
	public String getName() { return name; }
	public int getDisplayOrder() { return displayOrder; }
	public void setDisplayOrder(int displayOrder) { this.displayOrder = displayOrder; }
	public boolean isVisible() { return visible; }
	public void setVisible(boolean visible) { this.visible = visible; }
}
