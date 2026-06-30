package com.rahul.sdet.aut.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

/**
 * Core domain entity representing a single test data record managed by the portal.
 * This is the entity exercised end-to-end by the automation framework:
 *  - Created/edited through the Thymeleaf UI (Playwright tests)
 *  - Created/edited through the REST API (REST Assured tests)
 *  - Verified directly at the database layer (JDBC/JPA validation tests)
 */
@Entity
@Table(name = "test_records")
public class TestRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Record name is required")
    @Size(min = 3, max = 100, message = "Record name must be between 3 and 100 characters")
    @Column(nullable = false, length = 100)
    private String recordName;

    @NotBlank(message = "Status is required")
    @Column(nullable = false, length = 20)
    private String status; // PENDING, VALIDATED, REJECTED, ARCHIVED

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private String owner;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @Version
    private Long version; // optimistic locking - demonstrates concurrency-safe updates

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
        if (this.status == null) {
            this.status = "PENDING";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public TestRecord() {
    }

    public TestRecord(String recordName, String status, String description, String owner) {
        this.recordName = recordName;
        this.status = status;
        this.description = description;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordName() {
        return recordName;
    }

    public void setRecordName(String recordName) {
        this.recordName = recordName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Long getVersion() {
        return version;
    }
}
