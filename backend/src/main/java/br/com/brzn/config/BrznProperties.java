package br.com.brzn.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * Validador da configuração própria do BRZN POO ({@code brzn.*}), como no BRZN: se uma variável
 * de ambiente faltar ou estiver errada, a aplicação não sobe e a mensagem diz qual definir no .env.
 * As variáveis do banco são conferidas pelo próprio Spring.
 *
 * <p>Aqui fica só o que é do ambiente (camada 1). O que a plataforma decide, como as regiões
 * atendidas e a padrão, é dado no banco (tabela {@code region}).
 */
@Validated
@ConfigurationProperties(prefix = "brzn")
public record BrznProperties(@NotNull(message = "defina BRZN_SEED_ENABLED no .env") @Valid Seed seed) {

	/** Dados de desenvolvimento (DevSeeder). */
	public record Seed(@NotNull(message = "defina BRZN_SEED_ENABLED (true ou false) no .env") Boolean enabled) {
	}
}
