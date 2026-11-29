package br.com.brzn.repository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.brzn.model.Event;
import br.com.brzn.model.Screening;
import br.com.brzn.model.Venue;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

	boolean existsByVenueAndEvent(Venue venue, Event event);

	Optional<Screening> findByVenueAndEvent(Venue venue, Event event);

	/** Catálogo de exibição dos locais a partir de um instante, em ordem de horário (RF09). */
	@Query("""
			select s from Screening s
			join fetch s.event e join fetch e.competition c join fetch c.sport
			left join fetch e.homeCompetitor left join fetch e.awayCompetitor
			where s.venue in :venues and e.startsAt >= :from
			order by e.startsAt""")
	List<Screening> findUpcoming(Collection<Venue> venues, Instant from);

	/** Esportes dos eventos que o local já colocou no catálogo ("Esportes favoritos"). */
	@Query("""
			select distinct sp.name from Screening s
			join s.event e join e.competition c join c.sport sp
			where s.venue = :venue
			order by sp.name""")
	List<String> findSportNamesByVenue(Venue venue);
}
