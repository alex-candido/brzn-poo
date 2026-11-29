package br.com.brzn.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	/**
	 * Versionamento nativo do Spring 7: a versão é o 2º segmento do caminho (/api/v1/...).
	 * Só vale para /api/**; as páginas e a documentação ficam sem versão.
	 * Endpoints sem "version" na anotação respondem a todas as versões suportadas; quando
	 * houver uma v2, só o que mudou ganha um método com version = "2".
	 */
	@Override
	public void configureApiVersioning(ApiVersionConfigurer configurer) {
		configurer
			.usePathSegment(1, path -> path.value().startsWith("/api/"))
			.addSupportedVersions("1")
			// a documentação (/swagger-ui, /v3/api-docs) não tem versão
			.setVersionRequired(false);
	}
}
