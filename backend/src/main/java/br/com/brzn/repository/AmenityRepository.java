package br.com.brzn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.brzn.model.Amenity;

public interface AmenityRepository extends JpaRepository<Amenity, Long> {

	Optional<Amenity> findBySlug(String slug);

	List<Amenity> findAllByOrderByNameAsc();
}
