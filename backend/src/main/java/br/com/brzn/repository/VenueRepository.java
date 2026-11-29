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
	 * Filtros da busca pública, comuns à listagem e à contagem. Todos opcionais (nulo = sem filtro):
	 * tipo, evento no catálogo de exibição (RF05), comodidades (todas exigidas, RF07), área visível do
	 * mapa ("Buscar nesta área") e um local a excluir (bares próximos de um bar).
	 * O bar precisa estar dentro de uma região ativa (a {@code regionId}, ou qualquer uma se nulo):
	 * bares de cidades que a plataforma não atende não aparecem.
	 */
	String PUBLIC_FILTERS = """
			from venue v
			join place p on p.id = v.place_id
			where v.status = 'APPROVED'
			  and v.archived_at is null
			  and (cast(:excludeId as bigint) is null or v.id <> cast(:excludeId as bigint))
			  and exists (select 1 from region r
			              where r.active
			                and (cast(:regionId as bigint) is null or r.id = cast(:regionId as bigint))
			                and ST_DWithin(p.location, r.center, r.radius_km * 1000))
			  and (cast(:type as varchar) is null or v.type = cast(:type as varchar))
			  and (cast(:eventId as bigint) is null
			       or exists (select 1 from screening s where s.venue_id = v.id and s.event_id = cast(:eventId as bigint)))
			  and (:amenityCount = 0
			       or (select count(distinct a.slug) from venue_amenity va join amenity a on a.id = va.amenity_id
			           where va.venue_id = v.id and a.slug = any(string_to_array(cast(:amenities as text), ','))) = :amenityCount)
			  and (cast(:swLat as double precision) is null
			       or ST_Intersects(p.location::geometry, ST_MakeEnvelope(cast(:swLng as double precision), cast(:swLat as double precision),
			                                                              cast(:neLng as double precision), cast(:neLat as double precision), 4326)))
			""";

	/** Locais públicos do mais perto ao mais longe da origem (PostGIS), paginados. */
	@Query(nativeQuery = true, value = """
			select v.id as venue_id,
			       ST_Distance(p.location, ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography) / 1000 as distance_km
			""" + PUBLIC_FILTERS + """
			order by distance_km
			limit :limit offset :offset""")
	List<VenueDistance> searchPublic(double lat, double lng, String type, Long eventId, String amenities,
			int amenityCount, Double swLat, Double swLng, Double neLat, Double neLng, Long excludeId, Long regionId,
			int limit, int offset);

	/** Quantos locais a busca encontra (para "N locais" e "Ver mais"). */
	@Query(nativeQuery = true, value = "select count(*) " + PUBLIC_FILTERS)
	long countPublic(String type, Long eventId, String amenities, int amenityCount, Double swLat, Double swLng,
			Double neLat, Double neLng, Long excludeId, Long regionId);
}
