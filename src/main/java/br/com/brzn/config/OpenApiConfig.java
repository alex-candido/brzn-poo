package br.com.brzn.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI brznOpenApi() {
		return new OpenAPI().info(new Info()
				.title("BRZN POO API")
				.version("v1")
				.description("Onde assistir jogos em Fortaleza: painel de jogos, busca de locais e catálogo de exibição."));
	}
}
