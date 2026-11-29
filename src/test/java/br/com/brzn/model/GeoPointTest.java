package br.com.brzn.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import org.junit.jupiter.api.Test;

class GeoPointTest {

	@Test
	void shouldMeasureOneDegreeOfLongitudeOnEquator() {
		assertThat(GeoPoint.distanceKm(new GeoPoint(0, 0), new GeoPoint(0, 1))).isCloseTo(111.195, within(0.01));
	}

	@Test
	void shouldReturnZeroForSamePoint() {
		assertThat(GeoPoint.distanceKm(new GeoPoint(-3.7, -38.5), new GeoPoint(-3.7, -38.5))).isZero();
	}

	@Test
	void shouldMeasureDistanceInsideFortaleza() {
		assertThat(GeoPoint.distanceKm(new GeoPoint(-3.7275, -38.5270), new GeoPoint(-3.7365, -38.4980)))
				.isCloseTo(3.37, within(0.05));
	}

	@Test
	void shouldRejectInvalidLatitude() {
		assertThatThrownBy(() -> new GeoPoint(91, 0)).isInstanceOf(IllegalArgumentException.class);
	}
}
