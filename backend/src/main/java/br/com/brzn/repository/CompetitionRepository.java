package br.com.brzn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.brzn.model.Competition;
import br.com.brzn.model.Sport;

public interface CompetitionRepository extends JpaRepository<Competition, Long> {

	Optional<Competition> findBySportAndSlug(Sport sport, String slug);
}
