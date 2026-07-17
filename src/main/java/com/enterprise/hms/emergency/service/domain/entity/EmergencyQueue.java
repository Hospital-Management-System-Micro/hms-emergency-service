package com.enterprise.hms.emergency.service.domain.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.util.UUID;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "emergencyqueues")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class EmergencyQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID patientId;
    private Integer triageScore; // Emergency Severity Index (ESI)
    private String chiefComplaint;
    private java.time.LocalDateTime arrivalTime;

    private String status = "ACTIVE";

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    @Version
    private Long version;
}
