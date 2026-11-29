package br.com.brzn.model;

/**
 * Ciclo de moderação do local: DRAFT → PENDING → APPROVED ⇄ SUSPENDED.
 * Só APPROVED aparece para o torcedor (RN20); SUSPENDED sai das buscas (RN22).
 */
public enum VenueStatus {
	DRAFT,
	PENDING,
	APPROVED,
	SUSPENDED
}
