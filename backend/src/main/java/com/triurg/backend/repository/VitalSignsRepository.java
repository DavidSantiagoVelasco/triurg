package com.triurg.backend.repository;

import com.triurg.backend.entity.VitalSigns;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VitalSignsRepository extends JpaRepository<VitalSigns, Long> {

    Optional<VitalSigns> findByAttentionId(Long attentionId);
}
