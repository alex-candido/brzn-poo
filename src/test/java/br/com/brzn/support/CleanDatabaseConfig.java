package br.com.brzn.support;

import org.springframework.boot.flyway.autoconfigure.FlywayMigrationStrategy;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Nos testes, a base brzn_test é recriada a cada subida do contexto (clean + migrate), para o
 * DevSeeder sempre partir do zero com os CSVs atuais.
 */
@TestConfiguration(proxyBeanMethods = false)
public class CleanDatabaseConfig {

	@Bean
	FlywayMigrationStrategy cleanMigrate() {
		return flyway -> {
			flyway.clean();
			flyway.migrate();
		};
	}
}
