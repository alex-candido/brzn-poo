package br.com.brzn.model.support;

import java.time.Instant;

/**
 * Comportamento de "arquivar em vez de apagar" (D15), como um concern sem campos: a entidade só
 * declara {@code archivedAt} e ganha {@link #isArchived()} e {@link #archive()}.
 */
public interface Archivable {

	Instant getArchivedAt();

	void setArchivedAt(Instant archivedAt);

	default boolean isArchived() {
		return getArchivedAt() != null;
	}

	/** Arquiva agora. Não faz nada se já estiver arquivada. */
	default void archive() {
		if (!isArchived()) {
			setArchivedAt(Instant.now());
		}
	}
}
