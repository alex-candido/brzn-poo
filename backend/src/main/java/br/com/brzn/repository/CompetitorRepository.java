package br.com.brzn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.brzn.model.Competitor;
import br.com.brzn.model.Sport;

public interface CompetitorRepository extends JpaRepository<Competitor, Long> {

	Optional<Competitor> findBySportAndSlug(Sport sport, String slug);
}
