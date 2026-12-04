package com.triurg.backend.service;

import com.triurg.backend.entity.Patient;
import com.triurg.backend.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Patient findOrCreatePatient(String document, String name) {

        String normalizedDocument = document.trim();
        String normalizedName = name.trim();

        return patientRepository.findByDocument(normalizedDocument).orElseGet(() -> {
            Patient patient = new Patient(normalizedDocument, normalizedName);

            return patientRepository.save(patient);
        });
    }
}
