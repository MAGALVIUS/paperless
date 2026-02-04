package com.magalvius.paperless.domain.model;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Core Domain Model for the DMS.
 * This class is decoupled from any infrastructure (No JPA annotations).
 */

@Data
@Builder
public class Document {
    private Long id;
    private String title;
    private String  originalFileName;
    private String storagePath; // Final location in the NAS
    private Long fileSize;
    private String fingerprint;
    private LocalDateTime createdAt;
    private Map<String, String> metadata; // For tags and orthophoto specific data

}
