package com.jspiders.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
@MappedSuperclass
public class BaseEntity {
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;
    @UpdateTimestamp
    private LocalDate updatedAt;
    private LocalDate creeatedBy;
    private LocalDate upadtedBy;

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDate getCreeatedBy() {
        return creeatedBy;
    }

    public void setCreeatedBy(LocalDate creeatedBy) {
        this.creeatedBy = creeatedBy;
    }

    public LocalDate getUpadtedBy() {
        return upadtedBy;
    }

    public void setUpadtedBy(LocalDate upadtedBy) {
        this.upadtedBy = upadtedBy;
    }
}
