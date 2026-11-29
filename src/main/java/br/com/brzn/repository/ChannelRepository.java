package br.com.brzn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.brzn.model.Channel;

public interface ChannelRepository extends JpaRepository<Channel, Long> {

	Optional<Channel> findBySlug(String slug);
}
