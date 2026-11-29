package br.com.brzn.support;

import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.boot.flyway.autoconfigure.FlywayMigrationStrategy;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Nos testes, a base brzn_test é recriada (clean + migrate) uma única vez por execução da suíte,
 * para o DevSeeder partir do zero com os CSVs atuais. Os demais contextos do Spring só migram: limpar
 * de novo invalidaria as consultas já preparadas nas conexões dos contextos anteriores.
 */
@TestConfiguration(proxyBeanMethods = false)
public class CleanDatabaseConfig {

	private static final AtomicBoolean CLEANED = new AtomicBoolean(false);

	@Bean
	FlywayMigrationStrategy cleanMigrate() {
		return flyway -> {
			if (CLEANED.compareAndSet(false, true)) {
				flyway.clean();
			}
			flyway.migrate();
		};
	}
}
