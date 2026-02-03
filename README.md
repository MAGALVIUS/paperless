Paperless — Document Management System (DMS)
****
Note: This project is under active development.
****

Paperless is a  backend solution built with Java 17 and Spring Boot designed to manage the lifecycle of digital documents.
This project focuses on demonstrating architecture, document versioning, and secure access control.

Key Features:
Metadata Management: Comprehensive storage of document information (type, size, author, and integrity hashes).
Version Control: Full history of file changes, allowing users to track, download, or restore previous versions.
JWT Security: Stateless authentication and authorization using JSON Web Tokens.
Organizational Hierarchy: Logical document organization through a nested folder structure.
Audit Logging: Automated immutable records for critical operations (Upload, Download, Deletion).

Tech Stack:
Language: Java 17
Framework: Spring Boot 4.x
Persistence: Spring Data JPA / Hibernate
Database: PostgreSQL
Security: Spring Security + JWT
Documentation: SpringDoc OpenAPI (Swagger)
Build Tool: Maven

System Architecture:
The project implements a clear separation between the application logic and physical storage:
Metadata Layer (PostgreSQL): Manages the logical structure, permissions, and version history.
Storage Layer: An abstract interface for physical file handling (Local Filesystem or Cloud Storage like S3).

src/main/java/com/magalvius/paperless
├─ config/             # Bean and Security configurations
├─ controller/         # REST Endpoints (API)
├─ dto/                # Data Transfer Objects (Request/Response)
├─ model/              # JPA Entities (User, Document, Version, Audit)
├─ repository/         # Data Access Layer
├─ service/            # Business Logic & Storage Management
└─ security/           # Authentication logic and JWT filters