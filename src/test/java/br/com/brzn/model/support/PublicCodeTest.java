package br.com.brzn.model.support;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

class PublicCodeTest {

	@Test
	void shouldGenerateEightCrockfordChars() {
		var codes = IntStream.range(0, 100).mapToObj(i -> PublicCode.generate()).collect(Collectors.toSet());
		assertThat(codes).hasSize(100).allMatch(c -> c.matches("^[0-9A-HJKMNP-TV-Z]{8}$"));
	}
}
