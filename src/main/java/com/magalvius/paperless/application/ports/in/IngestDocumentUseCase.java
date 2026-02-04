package com.magalvius.paperless.application.ports.in;

import com.magalvius.paperless.domain.model.Document;

import java.io.InputStream;

/**
 * Ingests a new document into the system.
 * * @param command The data structure containing the file stream and metadata.
 * @return The created Document domain object.
 */
public interface IngestDocumentUseCase {
    Document ingest(IngestCommand command);
    /**
     * Command object to encapsulate ingestion data.
     */
    record IngestCommand(
            String title,
            String fileName,
            String contentType,
            InputStream fileStream
    ) {}
}
