package com.magalvius.paperless.application.ports.out;

import com.magalvius.paperless.domain.model.Document;
import java.util.Optional;

/**
 * Port for persisting document metadata and managing database records.
 */
public interface DocumentRepositoryPort {
    Document save(Document document);
    Optional<Document> findById(Long id);
    Optional<Document> findByFingerprint(String fingerprint); // Crucial for deduplication
    boolean existsByFingerprint(String fingerprint);
}
