package br.com.brzn.model.support;

import java.security.SecureRandom;

/**
 * Gera o {@code code} público do evento: 8 caracteres em Base32 Crockford (sem I, L, O e U), fáceis
 * de ler e digitar. Igual ao BRZN.
 */
public final class PublicCode {

	public static final int LENGTH = 8;

	private static final char[] ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ".toCharArray();
	private static final SecureRandom RANDOM = new SecureRandom();

	private PublicCode() {
	}

	public static String generate() {
		char[] code = new char[LENGTH];
		for (int i = 0; i < LENGTH; i++) {
			code[i] = ALPHABET[RANDOM.nextInt(ALPHABET.length)];
		}
		return new String(code);
	}
}
