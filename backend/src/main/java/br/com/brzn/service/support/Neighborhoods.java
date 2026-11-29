package br.com.brzn.service.support;

import java.util.List;
import java.util.Optional;

/**
 * Bairros de Fortaleza oferecidos no campo de localização, com o centro de cada um. Substituem o
 * geocoding (ViaCEP/Nominatim) do BRZN nesta versão.
 */
public final class Neighborhoods {

	public record Neighborhood(String slug, String name, double latitude, double longitude) {
	}

	/** Origem padrão da busca: Praça do Ferreira, no Centro. */
	public static final Neighborhood CENTER = new Neighborhood("centro", "Centro", -3.7275, -38.5270);

	private static final List<Neighborhood> ALL = List.of(
			new Neighborhood("aldeota", "Aldeota", -3.7365, -38.4980),
			new Neighborhood("meireles", "Meireles", -3.7262, -38.4927),
			new Neighborhood("varjota", "Varjota", -3.7330, -38.4860),
			new Neighborhood("praia-de-iracema", "Praia de Iracema", -3.7205, -38.5160),
			new Neighborhood("dionisio-torres", "Dionísio Torres", -3.7480, -38.5050),
			CENTER,
			new Neighborhood("benfica", "Benfica", -3.7400, -38.5390),
			new Neighborhood("parangaba", "Parangaba", -3.7760, -38.5640),
			new Neighborhood("passare", "Passaré", -3.8030, -38.5340));

	private Neighborhoods() {
	}

	public static List<Neighborhood> all() {
		return ALL;
	}

	/** O bairro da lista mais próximo de um ponto (aproximação plana: as distâncias são curtas). */
	public static Neighborhood nearest(double latitude, double longitude) {
		return ALL.stream()
				.min(java.util.Comparator.comparingDouble(
						n -> Math.pow(n.latitude() - latitude, 2) + Math.pow(n.longitude() - longitude, 2)))
				.orElse(CENTER);
	}

	public static Optional<Neighborhood> find(String slug) {
		return ALL.stream().filter(n -> n.slug().equals(slug)).findFirst();
	}
}
