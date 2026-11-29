package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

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
