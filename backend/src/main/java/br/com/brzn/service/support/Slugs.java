package br.com.brzn.service.support;

import java.text.Normalizer;
import java.util.Locale;

/** Slugs para URLs: "Dionísio Torres" → "dionisio-torres". */
public final class Slugs {

	private Slugs() {
	}

	public static String of(String text) {
		if (text == null) {
			return "";
		}
		return Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}", "")
				.toLowerCase(Locale.ROOT)
				.replaceAll("[^a-z0-9]+", "-")
				.replaceAll("(^-|-$)", "");
	}
}
