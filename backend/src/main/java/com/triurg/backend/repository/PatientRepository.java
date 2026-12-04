package com.triurg.backend.repository;

import com.triurg.backend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByDocument(String document);

    boolean existsByDocument(String document);
}
