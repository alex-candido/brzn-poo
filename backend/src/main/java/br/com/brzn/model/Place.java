package br.com.brzn.model;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import br.com.brzn.model.support.TimestampedEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: place
//
//  id            bigint                    not null, primary key, identity
//  street        character varying(200)    not null
//  number        character varying(20)     null
//  complement    character varying(100)    null
//  neighborhood  character varying(100)    null
//  city          character varying(100)    not null
//  state         character(2)              not null
//  postal_code   character(8)              not null
//  location      geography(Point,4326)     not null
//  created_at    timestamp with time zone  not null, default now()
//  updated_at    timestamp with time zone  not null, default now()
//
// Indexes:
//  ix_place_location: gist (location)
//  place_pkey: UNIQUE btree (id)
//
// Checks:
//  ck_place_postal_code: CHECK ((postal_code ~ '^[0-9]{8}$'::text))
//  ck_place_state: CHECK ((state ~ '^[A-Z]{2}$'::text))
//
// Referenced by:
//  venue (venue_place_id_fkey)
//
// == End of Schema Information ==
/**
 * O lugar no mapa: geografia pura, sem dono, compartilhado entre locais (DER, Parte A; RN26).
 * Nunca é acessado direto pela API: vem dentro do local (D16).
 *
 * <p>O ponto é WGS84 (SRID 4326). Atenção à ordem: no JTS e no PostGIS é (longitude, latitude).
 * Use sempre {@link #point(double, double)}, que recebe (latitude, longitude) com nomes explícitos.
 */
@Entity
@Table(name = "place")
public class Place extends TimestampedEntity {

	public static final int WGS84 = 4326;

	private static final GeometryFactory GEOMETRY = new GeometryFactory(new PrecisionModel(), WGS84);

	@Column(nullable = false)
	private String street;

	/** Nulo quando o endereço é "sem número". */
	private String number;

	private String complement;

	private String neighborhood;

	@Column(nullable = false)
	private String city;

	/** UF, duas letras maiúsculas. */
	@Column(nullable = false, columnDefinition = "bpchar(2)")
	private String state;

	/** CEP só com dígitos. */
	@Column(nullable = false, columnDefinition = "bpchar(8)")
	private String postalCode;

	/** Confirmado pelo dono do local no cadastro. */
	@JdbcTypeCode(SqlTypes.GEOGRAPHY)
	@Column(nullable = false)
	private Point location;

	protected Place() {
		// exigido pelo JPA
	}

	public Place(String street, String city, String state, String postalCode, Point location) {
		this.street = street;
		this.city = city;
		this.state = state;
		this.postalCode = postalCode;
		this.location = location;
	}

	/** Cria um ponto WGS84 a partir de latitude e longitude (nessa ordem), evitando a troca do JTS. */
	public static Point point(double latitude, double longitude) {
		return GEOMETRY.createPoint(new Coordinate(longitude, latitude));
	}

	public double getLatitude() { return location.getY(); }
	public double getLongitude() { return location.getX(); }

	public String getStreet() { return street; }
	public void setStreet(String street) { this.street = street; }
	public String getNumber() { return number; }
	public void setNumber(String number) { this.number = number; }
	public String getComplement() { return complement; }
	public void setComplement(String complement) { this.complement = complement; }
	public String getNeighborhood() { return neighborhood; }
	public void setNeighborhood(String neighborhood) { this.neighborhood = neighborhood; }
	public String getCity() { return city; }
	public void setCity(String city) { this.city = city; }
	public String getState() { return state; }
	public void setState(String state) { this.state = state; }
	public String getPostalCode() { return postalCode; }
	public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
	public Point getLocation() { return location; }
	public void setLocation(Point location) { this.location = location; }
}
