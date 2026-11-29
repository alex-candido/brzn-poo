package br.com.brzn.model;

import java.time.Instant;

import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import br.com.brzn.model.support.BaseEntity;

// == Schema Information (mantido à mão a partir das migrations, como no BRZN) ==
//
// Table name: screening
//
//  id          bigint                    not null, primary key, identity
//  venue_id    bigint                    not null
//  event_id    bigint                    not null
//  created_at  timestamp with time zone  not null, default now()
//
// Indexes:
//  ix_screening_event: btree (event_id)
//  screening_pkey: UNIQUE btree (id)
//  uq_screening: UNIQUE btree (venue_id, event_id)
//
// Foreign keys:
//  screening_event_id_fkey: FOREIGN KEY (event_id) REFERENCES event(id)
//  screening_venue_id_fkey: FOREIGN KEY (venue_id) REFERENCES venue(id)
//
// == End of Schema Information ==
/**
 * Um evento no catálogo de exibição de um local: "o local X vai passar o evento Y". É o centro do
 * produto: dele saem a página "locais que vão passar este jogo" (RF05) e a programação do local (RF09).
 *
 * <p>O evento é da plataforma; a decisão de transmitir é da organização (DER, Parte A, seção A3).
 * A regra "só eventos visíveis que ainda não começaram" (RN23) fica no service.
 */
@Entity
@Table(name = "screening")
public class Screening extends BaseEntity {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "venue_id", nullable = false, updatable = false)
	private Venue venue;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "event_id", nullable = false, updatable = false)
	private Event event;

	@CreatedDate
	@Column(nullable = false, updatable = false)
	private Instant createdAt;

	protected Screening() {
		// exigido pelo JPA
	}

	public Screening(Venue venue, Event event) {
		this.venue = venue;
		this.event = event;
	}

	public Venue getVenue() { return venue; }
	public Event getEvent() { return event; }
	public Instant getCreatedAt() { return createdAt; }
}
