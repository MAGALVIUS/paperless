package com.magalvius.paperless.application.ports.out;

import java.io.InputStream;

/**
 * Stores the file and returns the internal storage path/identifier.
 */
public interface FileStoragePort {
    String store(InputStream fileStream, String fileName);
    InputStream load(String storagePath);
    void delete(String storagePath);
}
