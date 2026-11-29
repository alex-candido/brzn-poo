package br.com.brzn.model;

import java.time.DayOfWeek;

/**
 * Um período de funcionamento num dia da semana. Faz parte do horário do local, guardado como
 * JSON dentro de {@link Venue} (value object, não tabela).
 *
 * <p>Horários no formato "HH:mm". Quando {@code closes} é menor que {@code opens}, o local fecha
 * no dia seguinte (ex.: sexta, das 18:00 às 02:00). A validação do formato fica no service.
 */
public record OpeningPeriod(DayOfWeek day, String opens, String closes) {
}
