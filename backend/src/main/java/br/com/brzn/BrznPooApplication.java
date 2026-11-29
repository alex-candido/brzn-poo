package br.com.brzn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/** BRZN POO: onde assistir jogos em Fortaleza. Versão simplificada do BRZN para o trabalho final de POO. */
@SpringBootApplication
@EnableJpaAuditing
@ConfigurationPropertiesScan
public class BrznPooApplication {

	public static void main(String[] args) {
		SpringApplication.run(BrznPooApplication.class, args);
	}
}
