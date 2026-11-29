package br.com.brzn.config.support;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ClassPathResource;

/**
 * Lê um CSV de seed em {@code classpath:seed/}: separador ";", primeira linha com os nomes das
 * colunas e linhas começando com "#" ignoradas (comentários). Cada linha vira um {@link Row}.
 */
public final class CsvSeedFile {

	private static final String SEPARATOR = ";";

	private CsvSeedFile() {
	}

	/** Uma linha do CSV, lida pelo nome da coluna. Célula vazia vira {@code null}. */
	public record Row(Map<String, String> values) {

		public String get(String column) {
			if (!values.containsKey(column)) {
				throw new IllegalArgumentException("Coluna inexistente no seed: " + column);
			}
			String value = values.get(column);
			return value == null || value.isBlank() ? null : value.trim();
		}

		public String require(String column) {
			String value = get(column);
			if (value == null) {
				throw new IllegalStateException("Coluna obrigatória vazia no seed: " + column + " em " + values);
			}
			return value;
		}

		/** Valores separados por "|". */
		public List<String> list(String column) {
			String value = get(column);
			return value == null ? List.of() : List.of(value.split("\\|"));
		}
	}

	public static List<Row> read(String name) {
		var resource = new ClassPathResource("seed/" + name);
		try (var reader = new BufferedReader(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
			List<String> lines = reader.lines().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
			String[] header = lines.getFirst().split(SEPARATOR, -1);
			List<Row> rows = new ArrayList<>();
			for (String line : lines.subList(1, lines.size())) {
				String[] cells = line.split(SEPARATOR, -1);
				Map<String, String> values = new LinkedHashMap<>();
				for (int i = 0; i < header.length; i++) {
					values.put(header[i].trim(), i < cells.length ? cells[i] : null);
				}
				rows.add(new Row(values));
			}
			return rows;
		} catch (IOException e) {
			throw new UncheckedIOException("Não foi possível ler o seed " + name, e);
		}
	}
}
