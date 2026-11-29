package br.com.brzn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.brzn.model.Region;

public interface RegionRepository extends JpaRepository<Region, Long> {

	/** Um bairro da região, com o centro calculado a partir dos bares públicos dele. */
	interface NeighborhoodRow {
		String getName();
		Double getLatitude();
		Double getLongitude();
		Long getVenueCount();
	}

	/** Quantos bares públicos cada região ativa tem dentro do raio. */
	interface RegionCount {
		Long getRegionId();
		Long getVenueCount();
	}

	/** Bar público e visível (mesma regra da busca). */
	// com espaços nas pontas: os text blocks removem o espaço final antes da concatenação
	String PUBLIC_VENUE = " v.status = 'APPROVED' and v.archived_at is null ";

	Optional<Region> findBySlugAndActiveTrue(String slug);

	Optional<Region> findFirstByIsDefaultTrueAndActiveTrue();

	List<Region> findAllByActiveTrueOrderByNameAsc();

	@Query(nativeQuery = true, value = """
			select p.neighborhood as name,
			       avg(ST_Y(p.location::geometry)) as latitude,
			       avg(ST_X(p.location::geometry)) as longitude,
			       count(*) as venue_count
			from venue v
			join place p on p.id = v.place_id
			join region r on r.id = :regionId
			where """ + PUBLIC_VENUE + """
			  and p.neighborhood is not null
			  and ST_DWithin(p.location, r.center, r.radius_km * 1000)
			group by p.neighborhood
			order by p.neighborhood""")
	List<NeighborhoodRow> neighborhoods(long regionId);

	@Query(nativeQuery = true, value = """
			select r.id as region_id, count(v.id) as venue_count
			from region r
			left join place p on ST_DWithin(p.location, r.center, r.radius_km * 1000)
			left join venue v on v.place_id = p.id and """ + PUBLIC_VENUE + """
			where r.active
			group by r.id""")
	List<RegionCount> countVenues();

	/** A região ativa que contém o ponto (a de centro mais próximo, se houver sobreposição). */
	@Query(nativeQuery = true, value = """
			select r.* from region r
			where r.active
			  and ST_DWithin(r.center, ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography, r.radius_km * 1000)
			order by ST_Distance(r.center, ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography)
			limit 1""")
	Optional<Region> findActiveContaining(double lat, double lng);
}
