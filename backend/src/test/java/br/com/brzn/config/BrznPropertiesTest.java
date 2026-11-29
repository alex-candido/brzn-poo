package br.com.brzn.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.validation.autoconfigure.ValidationAutoConfiguration;
import org.springframework.context.annotation.Configuration;

/** A aplicação não sobe com a configuração faltando ou errada, e a mensagem diz o que definir. */
class BrznPropertiesTest {

	@Configuration
	@EnableConfigurationProperties(BrznProperties.class)
	static class Config {
	}

	final ApplicationContextRunner runner = new ApplicationContextRunner()
			.withConfiguration(AutoConfigurations.of(ValidationAutoConfiguration.class))
			.withUserConfiguration(Config.class);

	@Test
	void shouldStartWithValidConfig() {
		runner.withPropertyValues("brzn.seed.enabled=true", "brzn.search.default-neighborhood=aldeota")
				.run(ctx -> assertThat(ctx).hasNotFailed());
	}

	@Test
	void shouldFailWhenSeedFlagIsMissing() {
		runner.withPropertyValues("brzn.search.default-neighborhood=aldeota")
				.run(ctx -> assertThat(ctx.getStartupFailure()).rootCause().hasMessageContaining("BRZN_SEED_ENABLED"));
	}

	@Test
	void shouldFailWithUnknownNeighborhood() {
		runner.withPropertyValues("brzn.seed.enabled=true", "brzn.search.default-neighborhood=copacabana")
				.run(ctx -> assertThat(ctx.getStartupFailure()).rootCause()
						.hasMessageContaining("BRZN_SEARCH_DEFAULT_NEIGHBORHOOD"));
	}
}
