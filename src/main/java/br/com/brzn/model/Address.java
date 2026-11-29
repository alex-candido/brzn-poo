package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

/**
 * Endereço do local. Só existe dentro de um {@link Venue} (composição) e contém o {@link GeoPoint}.
 * No BRZN real é o {@code Place}, compartilhado entre locais; aqui foi simplificado.
 */
@Embeddable
public class Address {

	@Column(nullable = false)
	private String street;

	private String number;

	@Column(nullable = false)
	private String neighborhood;

	@Column(nullable = false)
	private String city;

	@Column(nullable = false, length = 2)
	private String state;

	@Embedded
	private GeoPoint location;

	protected Address() {
		// exigido pelo JPA
	}

	public Address(String street, String number, String neighborhood, String city, String state, GeoPoint location) {
		this.street = street;
		this.number = number;
		this.neighborhood = neighborhood;
		this.city = city;
		this.state = state;
		this.location = location;
	}

	/** Linha de exibição: "Rua X, 123 · Aldeota, Fortaleza/CE". */
	public String getLine() {
		String streetPart = number == null ? street : street + ", " + number;
		return streetPart + " · " + neighborhood + ", " + city + "/" + state;
	}

	public String getStreet() { return street; }
	public String getNumber() { return number; }
	public String getNeighborhood() { return neighborhood; }
	public String getCity() { return city; }
	public String getState() { return state; }
	public GeoPoint getLocation() { return location; }
}
