package br.com.brzn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.brzn.model.Sport;

public interface SportRepository extends JpaRepository<Sport, Long> {

	Optional<Sport> findBySlug(String slug);

	/** Abas do painel, na ordem definida pela operação (RN04). */
	List<Sport> findAllByVisibleTrueOrderByDisplayOrderAsc();
}
