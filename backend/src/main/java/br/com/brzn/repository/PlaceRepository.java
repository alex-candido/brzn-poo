package br.com.brzn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.brzn.model.Place;

public interface PlaceRepository extends JpaRepository<Place, Long> {
}
