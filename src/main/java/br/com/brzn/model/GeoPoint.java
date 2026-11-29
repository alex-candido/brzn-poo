package br.com.brzn.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Coordenada WGS84 (latitude, longitude). Faz parte do {@link Address} (composição).
 *
 * <p>A distância é calculada em Java com a fórmula de Haversine; no BRZN real isso é feito pelo PostGIS.
 */
@Embeddable
public class GeoPoint {

	/** Raio médio da Terra, em km. */
	public static final double EARTH_RADIUS_KM = 6371.0;

	@Column(nullable = false)
	private double latitude;

	@Column(nullable = false)
	private double longitude;

	protected GeoPoint() {
		// exigido pelo JPA
	}

	public GeoPoint(double latitude, double longitude) {
		if (latitude < -90 || latitude > 90) {
			throw new IllegalArgumentException("Latitude fora do intervalo [-90, 90]: " + latitude);
		}
		if (longitude < -180 || longitude > 180) {
			throw new IllegalArgumentException("Longitude fora do intervalo [-180, 180]: " + longitude);
		}
		this.latitude = latitude;
		this.longitude = longitude;
	}

	/** Distância em km entre dois pontos sobre a superfície da Terra (Haversine). */
	public static double distanceKm(GeoPoint a, GeoPoint b) {
		double dLat = Math.toRadians(b.latitude - a.latitude);
		double dLng = Math.toRadians(b.longitude - a.longitude);
		double h = Math.pow(Math.sin(dLat / 2), 2)
				+ Math.cos(Math.toRadians(a.latitude)) * Math.cos(Math.toRadians(b.latitude))
						* Math.pow(Math.sin(dLng / 2), 2);
		return 2 * EARTH_RADIUS_KM * Math.asin(Math.sqrt(h));
	}

	public double getLatitude() { return latitude; }
	public double getLongitude() { return longitude; }
}
