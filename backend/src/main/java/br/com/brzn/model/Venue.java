package br.com.brzn.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import br.com.brzn.model.support.Archivable;
import br.com.brzn.model.support.PublicEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: venue
//
//  id               bigint                    not null, primary key, identity
//  public_id        uuid                      not null
//  organization_id  bigint                    not null
//  place_id         bigint                    not null
//  slug             character varying(120)    not null
//  name             character varying(150)    not null
//  type             character varying(20)     not null
//  description      text                      null
//  phone            character varying(30)     null
//  instagram        character varying(60)     null
//  opening_hours    jsonb                     not null, default '[]'::jsonb
//  status           character varying(20)     not null, default 'DRAFT'::character varying
//  archived_at      timestamp with time zone  null
//  created_at       timestamp with time zone  not null, default now()
//  updated_at       timestamp with time zone  not null, default now()
//
// Indexes:
//  ix_venue_organization: btree (organization_id)
//  ix_venue_place: btree (place_id)
//  ix_venue_status: btree (status)
//  uq_venue_public_id: UNIQUE btree (public_id)
//  uq_venue_slug: UNIQUE btree (slug)
//  venue_pkey: UNIQUE btree (id)
//
// Foreign keys:
//  venue_organization_id_fkey: FOREIGN KEY (organization_id) REFERENCES organization(id)
//  venue_place_id_fkey: FOREIGN KEY (place_id) REFERENCES place(id)
//
// Checks:
//  ck_venue_opening_hours: CHECK ((jsonb_typeof(opening_hours) = 'array'::text))
//  ck_venue_slug: CHECK (((slug)::text ~ '^[a-z0-9]+(-[a-z0-9]+)*$'::text))
//  ck_venue_status: CHECK (((status)::text = ANY ((ARRAY['DRAFT'::character varying, 'PENDING'::character varying, 'APPROVED'::character varying, 'SUSPENDED'::character varying])::text[])))
//  ck_venue_type: CHECK (((type)::text = ANY ((ARRAY['BAR'::character varying, 'PUB'::character varying, 'SPORTS_BAR'::character varying, 'RESTAURANT'::character varying, 'BREWERY'::character varying, 'GYM'::character varying, 'OTHER'::character varying])::text[])))
//
// Referenced by:
//  venue_amenity (venue_amenity_venue_id_fkey)
//  screening (screening_venue_id_fkey)
//
// == End of Schema Information ==
/**
 * O local onde se assiste aos jogos (bar, pub, academia...). Pertence a uma {@link Organization}
 * e fica num {@link Place}, que pode ser compartilhado com outros locais (DER, Parte A).
 * Nunca é apagado, só arquivado (D15). A API usa {@code publicId} e {@code slug} (D16).
 */
@Entity
@Table(name = "venue")
public class Venue extends PublicEntity implements Archivable {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "organization_id", nullable = false, updatable = false)
	private Organization organization;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "place_id", nullable = false)
	private Place place;

	/** Estável: não muda sozinho quando o nome muda (D16). */
	@Column(nullable = false, updatable = false, unique = true)
	private String slug;

	@Column(nullable = false)
	private String name;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private VenueType type;

	private String description;

	private String phone;

	private String instagram;

	/** Atributo (value object), guardado como JSON: não é uma tabela. */
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(nullable = false)
	private List<OpeningPeriod> openingHours = new ArrayList<>();

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private VenueStatus status = VenueStatus.DRAFT;

	private Instant archivedAt;

	@ManyToMany
	@JoinTable(name = "venue_amenity",
			joinColumns = @JoinColumn(name = "venue_id"),
			inverseJoinColumns = @JoinColumn(name = "amenity_id"))
	private Set<Amenity> amenities = new HashSet<>();

	protected Venue() {
		// exigido pelo JPA
	}

	public Venue(Organization organization, Place place, String slug, String name, VenueType type) {
		this.organization = organization;
		this.place = place;
		this.slug = slug;
		this.name = name;
		this.type = type;
	}

	/** Só locais aprovados e não arquivados aparecem para o torcedor (RN20, RN28). */
	public boolean isPublic() {
		return status == VenueStatus.APPROVED && !isArchived();
	}

	public Organization getOrganization() { return organization; }
	public Place getPlace() { return place; }
	public void setPlace(Place place) { this.place = place; }
	public String getSlug() { return slug; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public VenueType getType() { return type; }
	public void setType(VenueType type) { this.type = type; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }
	public String getInstagram() { return instagram; }
	public void setInstagram(String instagram) { this.instagram = instagram; }
	public List<OpeningPeriod> getOpeningHours() { return openingHours; }
	public void setOpeningHours(List<OpeningPeriod> openingHours) { this.openingHours = new ArrayList<>(openingHours); }
	public VenueStatus getStatus() { return status; }
	public void setStatus(VenueStatus status) { this.status = status; }
	@Override
	public Instant getArchivedAt() { return archivedAt; }
	@Override
	public void setArchivedAt(Instant archivedAt) { this.archivedAt = archivedAt; }
	public Set<Amenity> getAmenities() { return amenities; }
}
