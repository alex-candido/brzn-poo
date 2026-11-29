package br.com.brzn.model;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.locationtech.jts.geom.Point;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.TimestampedEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: region
//
//  id          bigint                    not null, primary key, identity
//  slug        character varying(60)     not null
//  name        character varying(100)    not null
//  state       character(2)              not null
//  center      geography(Point,4326)     not null
//  radius_km   double precision          not null
//  active      boolean                   not null, default false
//  is_default  boolean                   not null, default false
//  created_at  timestamp with time zone  not null, default now()
//  updated_at  timestamp with time zone  not null, default now()
//
// Indexes:
//  ix_region_center: gist (center)
//  region_pkey: UNIQUE btree (id)
//  uk_region_slug: UNIQUE btree (slug)
//  ux_region_default: UNIQUE btree (is_default) WHERE is_default
//
// Checks:
//  ck_region_default_active: CHECK ((NOT is_default) OR active)
//  ck_region_radius: CHECK ((radius_km > (0)::double precision))
//  ck_region_state: CHECK ((state ~ '^[A-Z]{2}$'::text))
//
// == End of Schema Information ==
/**
 * Cidade atendida pela plataforma ("Fortaleza e região"): um centro e um raio. Um bar pertence à
 * região se está dentro do raio (PostGIS), então cidades vizinhas entram sem cadastro próprio.
 *
 * <p>É configuração da plataforma (camada 2): o admin ativa e desativa regiões e escolhe a padrão,
 * sem mexer no código. Só regiões ativas aparecem no site.
 */
@Entity
@Table(name = "region")
public class Region extends TimestampedEntity {

	@Column(nullable = false, unique = true)
	private String slug;

	@Column(nullable = false)
	private String name;

	/** UF, duas letras maiúsculas. */
	@Column(nullable = false, columnDefinition = "bpchar(2)")
	private String state;

	@JdbcTypeCode(SqlTypes.GEOGRAPHY)
	@Column(nullable = false)
	private Point center;

	@Column(name = "radius_km", nullable = false)
	private double radiusKm;

	@Column(nullable = false)
	private boolean active;

	@Column(name = "is_default", nullable = false)
	private boolean isDefault;

	protected Region() {
		// exigido pelo JPA
	}

	public Region(String slug, String name, String state, Point center, double radiusKm) {
		this.slug = slug;
		this.name = name;
		this.state = state;
		this.center = center;
		this.radiusKm = radiusKm;
	}

	/** Como a região aparece no site: "Fortaleza e região". */
	public String getLabel() {
		return name + " e região";
	}

	public double getLatitude() { return center.getY(); }
	public double getLongitude() { return center.getX(); }

	public String getSlug() { return slug; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getState() { return state; }
	public Point getCenter() { return center; }
	public void setCenter(Point center) { this.center = center; }
	public double getRadiusKm() { return radiusKm; }
	public void setRadiusKm(double radiusKm) { this.radiusKm = radiusKm; }
	public boolean isActive() { return active; }
	public void setActive(boolean active) { this.active = active; }
	public boolean isDefault() { return isDefault; }
	public void setDefault(boolean isDefault) { this.isDefault = isDefault; }
}
