package br.com.brzn.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Assets no estilo do Rails: tudo em src/main/resources/assets/ e servido em /assets/**.
 * <ul>
 * <li>builds/: CSS gerado pelo Tailwind (application.css);</li>
 * <li>bundles/: JS da aplicação (application.js);</li>
 * <li>images/: marca e favicon.</li>
 * </ul>
 * Os fontes (stylesheets/) não são servidos.
 */
@Configuration
public class AssetsConfig implements WebMvcConfigurer {

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/assets/**")
				.addResourceLocations("classpath:/assets/builds/", "classpath:/assets/bundles/",
						"classpath:/assets/images/");
	}
}
