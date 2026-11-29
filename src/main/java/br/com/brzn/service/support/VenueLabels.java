package br.com.brzn.service.support;

import java.time.DayOfWeek;
import java.time.format.TextStyle;

import br.com.brzn.model.OpeningPeriod;
import br.com.brzn.model.VenueType;

/** Rótulos em pt-BR para a taxonomia do local e o horário de funcionamento. */
public final class VenueLabels {

	private VenueLabels() {
	}

	public static String type(VenueType type) {
		return switch (type) {
			case BAR -> "Bar";
			case PUB -> "Pub";
			case SPORTS_BAR -> "Sports bar";
			case RESTAURANT -> "Restaurante";
			case BREWERY -> "Cervejaria";
			case GYM -> "Academia";
			case OTHER -> "Outro";
		};
	}

	/** Ícone Lucide de cada comodidade (docs/frontend/03-design-system.md, seção Ícones). */
	public static String amenityIcon(String slug) {
		return switch (slug) {
			case "big_screen" -> "monitor";
			case "multiple_screens" -> "tv";
			case "game_sound" -> "volume-2";
			case "outdoor_area" -> "trees";
			case "food" -> "utensils";
			case "pet_friendly" -> "paw-print";
			case "wifi" -> "wifi";
			case "air_conditioning" -> "snowflake";
			case "accessible" -> "accessibility";
			case "parking" -> "square-parking";
			default -> "check";
		};
	}

	/** "Sexta: 17:00 às 02:00" */
	public static String opening(OpeningPeriod period) {
		return day(period.day()) + ": " + period.opens() + " às " + period.closes();
	}

	private static String day(DayOfWeek day) {
		String name = day.getDisplayName(TextStyle.FULL_STANDALONE, Formats.PT_BR).replace("-feira", "");
		return Character.toUpperCase(name.charAt(0)) + name.substring(1);
	}
}
