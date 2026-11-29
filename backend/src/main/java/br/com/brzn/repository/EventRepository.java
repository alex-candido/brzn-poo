package br.com.brzn.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.brzn.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

	@Query("""
			select distinct e from Event e
			join fetch e.competition c join fetch c.sport
			left join fetch e.homeCompetitor left join fetch e.awayCompetitor
			left join fetch e.channels
			where e.code = :code""")
	Optional<Event> findByCode(String code);

	/** Eventos que começam no período, com tudo o que o card precisa (RF02). */
	@Query("""
			select distinct e from Event e
			join fetch e.competition c join fetch c.sport
			left join fetch e.homeCompetitor left join fetch e.awayCompetitor
			left join fetch e.channels
			where e.startsAt >= :from and e.startsAt < :to
			order by e.startsAt""")
	List<Event> findWindow(Instant from, Instant to);

	boolean existsBySlug(String slug);

	Optional<Event> findFirstBySlug(String slug);
}
