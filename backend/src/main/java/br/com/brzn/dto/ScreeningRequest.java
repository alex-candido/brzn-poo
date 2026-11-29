package br.com.brzn.dto;

import jakarta.validation.constraints.NotBlank;

/** Evento a adicionar ao catálogo de exibição, pelo código público. */
public record ScreeningRequest(@NotBlank String eventCode) {
}
