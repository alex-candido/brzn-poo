package br.com.brzn.model.support;

import java.security.SecureRandom;

/**
 * Gera o {@code code} público (D16): 8 caracteres aleatórios em Base32 Crockford, o alfabeto sem
 * I, L, O e U, que a pessoa consegue ler e digitar sem confusão. São ~1 trilhão de combinações;
 * o índice único do banco garante que não haja repetição.
 */
public final class PublicCode {

	public static final int LENGTH = 8;

	private static final char[] ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ".toCharArray();
	private static final SecureRandom RANDOM = new SecureRandom();

	private PublicCode() {
	}

	public static String generate() {
		var code = new char[LENGTH];
		for (int i = 0; i < LENGTH; i++) {
			code[i] = ALPHABET[RANDOM.nextInt(ALPHABET.length)];
		}
		return new String(code);
	}
}
