package com.triurg.backend.repository;

import com.triurg.backend.entity.EmergencyAttention;
import com.triurg.backend.enums.AttentionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyAttentionRepository extends JpaRepository<EmergencyAttention, Long> {

    List<EmergencyAttention> findByStatus(AttentionStatus status);

    List<EmergencyAttention> findByPatientId(Long patientId);
}
