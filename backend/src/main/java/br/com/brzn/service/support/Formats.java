package br.com.brzn.service.support;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/** Formatação para exibição, sempre em pt-BR e no fuso de Brasília (RN01). */
public final class Formats {

	public static final ZoneId ZONE = ZoneId.of("America/Sao_Paulo");
	public static final Locale PT_BR = Locale.of("pt", "BR");

	private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("dd/MM · HH:mm", PT_BR);
	private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm", PT_BR);
	private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("EEE dd/MM", PT_BR);
	private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("d MMM", PT_BR);

	private Formats() {
	}

	/** "0,4 km" */
	public static String distance(double km) {
		return String.format(PT_BR, "%.1f km", km);
	}

	/** "30/11 · 16:00" */
	public static String dateTime(Instant instant) {
		return DATE_TIME.format(instant.atZone(ZONE));
	}

	/** "30 nov" */
	public static String date(Instant instant) {
		return DATE.format(instant.atZone(ZONE)).replace(".", "");
	}

	/** "16:00" */
	public static String time(Instant instant) {
		return TIME.format(instant.atZone(ZONE));
	}

	/** "Hoje", "Amanhã" ou "qua 02/12" */
	public static String dayLabel(LocalDate date, LocalDate today) {
		if (date.equals(today)) return "Hoje";
		if (date.equals(today.plusDays(1))) return "Amanhã";
		return DAY.format(date).replace(".", "");
	}
}
