package br.com.brzn.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import br.com.brzn.service.support.Neighborhoods;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Validador da configuração própria do BRZN POO ({@code brzn.*}), como no BRZN: se uma variável
 * de ambiente faltar ou estiver errada, a aplicação não sobe e a mensagem diz qual definir no .env.
 * As variáveis do banco são conferidas pelo próprio Spring.
 */
@Validated
@ConfigurationProperties(prefix = "brzn")
public record BrznProperties(
		@NotNull(message = "defina BRZN_SEED_ENABLED no .env") @Valid Seed seed,
		@NotNull(message = "defina BRZN_SEARCH_DEFAULT_NEIGHBORHOOD no .env") @Valid Search search) {

	/** Dados de desenvolvimento (DevSeeder). */
	public record Seed(@NotNull(message = "defina BRZN_SEED_ENABLED (true ou false) no .env") Boolean enabled) {
	}

	/** Busca de locais. */
	public record Search(
			@NotBlank(message = "defina BRZN_SEARCH_DEFAULT_NEIGHBORHOOD no .env") String defaultNeighborhood) {

		@AssertTrue(message = "BRZN_SEARCH_DEFAULT_NEIGHBORHOOD precisa ser um bairro conhecido (aldeota, meireles, varjota, praia-de-iracema, centro, benfica)")
		public boolean isDefaultNeighborhoodKnown() {
			return defaultNeighborhood == null || Neighborhoods.find(defaultNeighborhood).isPresent();
		}
	}
}
