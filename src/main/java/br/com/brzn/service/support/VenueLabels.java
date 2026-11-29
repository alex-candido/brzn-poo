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

	/** "Sexta: 17:00 às 02:00" */
	public static String opening(OpeningPeriod period) {
		return day(period.day()) + ": " + period.opens() + " às " + period.closes();
	}

	private static String day(DayOfWeek day) {
		String name = day.getDisplayName(TextStyle.FULL_STANDALONE, Formats.PT_BR).replace("-feira", "");
		return Character.toUpperCase(name.charAt(0)) + name.substring(1);
	}
}
