package com.triurg.backend.repository;

import com.triurg.backend.entity.EmergencyAttention;
import com.triurg.backend.enums.AttentionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmergencyAttentionRepository extends JpaRepository<EmergencyAttention, Long> {

    List<EmergencyAttention> findByStatus(AttentionStatus status);

    List<EmergencyAttention> findByPatientId(Long patientId);

    @Query("""
            SELECT a
            FROM EmergencyAttention a
            WHERE a.status = :status
            ORDER BY
                CASE a.triageLevel
                    WHEN com.triurg.backend.enums.TriageLevel.LEVEL_1 THEN 1
                    WHEN com.triurg.backend.enums.TriageLevel.LEVEL_2 THEN 2
                    WHEN com.triurg.backend.enums.TriageLevel.LEVEL_3 THEN 3
                    WHEN com.triurg.backend.enums.TriageLevel.LEVEL_4 THEN 4
                    WHEN com.triurg.backend.enums.TriageLevel.LEVEL_5 THEN 5
                END ASC,
                a.arrivalTime ASC
            """)
    List<EmergencyAttention> findWaitingQueue(@Param("status") AttentionStatus status);
}
