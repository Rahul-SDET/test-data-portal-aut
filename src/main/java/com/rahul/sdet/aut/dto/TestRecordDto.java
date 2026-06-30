package com.rahul.sdet.aut.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

/**
 * API request/response shape for TestRecord. Kept deliberately separate from the
 * JPA entity so the public API contract doesn't break when the persistence model changes -
 * this separation is itself a common interview discussion point (API contract stability).
 */
public class TestRecordDto {

    private Long id;

    @NotBlank(message = "recordName is required")
    @Size(min = 3, max = 100)
    private String recordName;

    private String status;

    @Size(max = 500)
    private String description;

    @NotBlank(message = "owner is required")
    private String owner;

    private Instant createdAt;
    private Instant updatedAt;

    public TestRecordDto() {
    }

    public TestRecordDto(Long id, String recordName, String status, String description,
                          String owner, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.recordName = recordName;
        this.status = status;
        this.description = description;
        this.owner = owner;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
