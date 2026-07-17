package com.enterprise.hms.emergency.service.repository;

import com.enterprise.hms.emergency.service.domain.entity.Triage;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TriageRepository extends JpaRepository<Triage, UUID> {
    
    // Performance optimized custom query example
    @Query("SELECT e FROM Triage e WHERE e.status = :status")
    List<Triage> findByStatus(@Param("status") String status);
}
