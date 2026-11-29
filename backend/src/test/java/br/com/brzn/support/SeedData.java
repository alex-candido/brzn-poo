package br.com.brzn.support;

import java.util.Set;
import java.util.stream.Collectors;

import br.com.brzn.config.support.CsvSeedFile;

/** Resultados esperados calculados a partir dos próprios CSVs do seed. */
public final class SeedData {

	private SeedData() {
	}

	/** Locais que têm o evento no catálogo de exibição (screenings.csv). */
	public static Set<String> venuesShowing(String eventSlug) {
		return CsvSeedFile.read("screenings.csv").stream()
				.filter(r -> r.require("event").equals(eventSlug))
				.map(r -> r.require("venue"))
				.collect(Collectors.toSet());
	}

	/** Locais de um tipo (venues.csv). */
	public static Set<String> venuesOfType(String type) {
		return CsvSeedFile.read("venues.csv").stream()
				.filter(r -> r.require("type").equals(type))
				.map(r -> r.require("slug"))
				.collect(Collectors.toSet());
	}

	/** Locais com a comodidade (venues.csv). */
	public static Set<String> venuesWithAmenity(String amenity) {
		return CsvSeedFile.read("venues.csv").stream()
				.filter(r -> r.list("amenities").contains(amenity))
				.map(r -> r.require("slug"))
				.collect(Collectors.toSet());
	}

	public static int venueCount() {
		return CsvSeedFile.read("venues.csv").size();
	}

	/** Bairros distintos dos locais (venues.csv): a lista do "Perto de" sai deles. */
	public static Set<String> neighborhoods() {
		return CsvSeedFile.read("venues.csv").stream().map(r -> r.require("neighborhood")).collect(Collectors.toSet());
	}
}
