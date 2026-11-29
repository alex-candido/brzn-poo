package br.com.brzn.model;

/** Situação do evento, informada pelo provedor. Adiados, cancelados e encerrados somem do painel (RN01, RN02). */
public enum EventStatus {
	SCHEDULED,
	LIVE,
	FINISHED,
	POSTPONED,
	CANCELLED
}
