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
