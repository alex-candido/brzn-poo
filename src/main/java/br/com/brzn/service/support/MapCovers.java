package br.com.brzn.service.support;

import java.util.ArrayList;
import java.util.List;

import br.com.brzn.dto.MapCover;

/**
 * Monta a capa de mapa de um local (tiles raster do CARTO Light, com a atribuição
 * "© OpenStreetMap © CARTO" na própria capa). Projeção Web Mercator: a coordenada vira o tile
 * (x, y) no zoom {@link #ZOOM}, e o deslocamento em pixels centraliza o ponto.
 */
public final class MapCovers {

	public static final int ZOOM = 16;
	private static final int TILE = 256;
	private static final String URL = "https://%s.basemaps.cartocdn.com/light_all/%d/%d/%d@2x.png";
	private static final String[] SUBDOMAINS = { "a", "b", "c", "d" };

	private MapCovers() {
	}

	public static MapCover around(double latitude, double longitude) {
		double n = Math.pow(2, ZOOM);
		double x = (longitude + 180) / 360 * n;
		double latRad = Math.toRadians(latitude);
		double y = (1 - Math.log(Math.tan(latRad) + 1 / Math.cos(latRad)) / Math.PI) / 2 * n;

		int firstColumn = (int) Math.floor(x) - 1;
		int firstRow = (y - Math.floor(y)) < 0.5 ? (int) Math.floor(y) - 1 : (int) Math.floor(y);

		List<String> tiles = new ArrayList<>(6);
		for (int row = 0; row < 2; row++) {
			for (int column = 0; column < 3; column++) {
				int tx = firstColumn + column;
				int ty = firstRow + row;
				tiles.add(URL.formatted(SUBDOMAINS[Math.floorMod(tx + ty, SUBDOMAINS.length)], ZOOM, tx, ty));
			}
		}
		return new MapCover(tiles, (int) Math.round((x - firstColumn) * TILE), (int) Math.round((y - firstRow) * TILE));
	}
}
