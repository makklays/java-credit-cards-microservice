package com.techmatrix18.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.OffsetDateTime;

/**
 * Entity class representing the idempotency keys for API requests.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @since 09.12.2026
 * @version 0.0.1
 */

@Table("idempotency_keys")
public class IdempotencyKeys implements Persistable<String> {

    @Id
    @Column("idempotency_key")
    private String idempotencyKey;

    @Column("request_path")
    private String requestPath;

    @Column("request_payload_hash")
    private String requestPayloadHash;

    @Column("status")
    private String status;

    @Column("response_code")
    private Integer responseCode;

    @Column("response_body")
    private String responseBody;

    @Column("created_at")
    private OffsetDateTime createdAt;

    @Column("expires_at")
    private OffsetDateTime expiresAt;

    @Transient
    private boolean isNew = false;

    @Override
    public String getId() {
        return this.idempotencyKey;
    }

    @Override
    public boolean isNew() {
        return this.isNew;
    }

    public void setNew(boolean isNew) {
        this.isNew = isNew;
    }

    // Getters and Setters

    public String getIdempotencyKey() { return idempotencyKey; }

    public void setIdempotencyKey(String idempotencyKey) { this.idempotencyKey = idempotencyKey; }

    public String getRequestPath() { return requestPath; }

    public void setRequestPath(String requestPath) { this.requestPath = requestPath; }

    public String getRequestPayloadHash() { return requestPayloadHash; }

    public void setRequestPayloadHash(String requestPayloadHash) { this.requestPayloadHash = requestPayloadHash; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public Integer getResponseCode() { return responseCode; }

    public void setResponseCode(Integer responseCode) { this.responseCode = responseCode; }

    public String getResponseBody() { return responseBody; }

    public void setResponseBody(String responseBody) { this.responseBody = responseBody; }

    public OffsetDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getExpiresAt() { return expiresAt; }

    public void setExpiresAt(OffsetDateTime expiresAt) { this.expiresAt = expiresAt; }
}

