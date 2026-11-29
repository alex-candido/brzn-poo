package br.com.brzn.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.brzn.model.Venue;

public interface VenueRepository extends JpaRepository<Venue, Long> {

	/** Distância de um local até a origem da busca, em km. */
	interface VenueDistance {
		Long getVenueId();
		Double getDistanceKm();
	}

	@Query("""
			select distinct v from Venue v
			join fetch v.place left join fetch v.amenities
			where v.slug = :slug""")
	Optional<Venue> findBySlug(String slug);

	@Query("""
			select distinct v from Venue v
			join fetch v.place left join fetch v.amenities
			where v.id in :ids""")
	List<Venue> findAllWithPlaceAndAmenities(Collection<Long> ids);

	/**
	 * Locais públicos (aprovados e não arquivados, RN20), do mais perto ao mais longe da origem
	 * (PostGIS). O tipo e o evento são filtros opcionais: o evento restringe aos locais que o têm
	 * no catálogo de exibição (RF05).
	 */
	@Query(nativeQuery = true, value = """
			select v.id as venue_id,
			       ST_Distance(p.location, ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography) / 1000 as distance_km
			from venue v
			join place p on p.id = v.place_id
			where v.status = 'APPROVED'
			  and v.archived_at is null
			  and (cast(:type as varchar) is null or v.type = cast(:type as varchar))
			  and (cast(:eventId as bigint) is null
			       or exists (select 1 from screening s where s.venue_id = v.id and s.event_id = cast(:eventId as bigint)))
			order by distance_km""")
	List<VenueDistance> searchPublic(double lat, double lng, String type, Long eventId);
}
