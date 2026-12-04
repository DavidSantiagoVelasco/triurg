package com.triurg.backend.service;

import com.triurg.backend.entity.EmergencyAttention;
import com.triurg.backend.entity.Patient;
import com.triurg.backend.entity.VitalSigns;
import com.triurg.backend.enums.AttentionStatus;
import com.triurg.backend.enums.TriageLevel;
import com.triurg.backend.repository.EmergencyAttentionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class EmergencyAttentionService {

    private final EmergencyAttentionRepository attentionRepository;
    private final PatientService patientService;

    public EmergencyAttentionService(EmergencyAttentionRepository attentionRepository, PatientService patientService) {
        this.attentionRepository = attentionRepository;
        this.patientService = patientService;
    }

    @Transactional
    public EmergencyAttention createAttention(String document, String name, Integer age, TriageLevel triageLevel, String observations, Integer heartRate, Integer respiratoryRate, String bloodPressure, BigDecimal temperature, BigDecimal oxygenSaturation) {
        Patient patient = patientService.findOrCreatePatient(document, name);

        EmergencyAttention attention = new EmergencyAttention();
        attention.setPatient(patient);
        attention.setArrivalTime(OffsetDateTime.now());
        attention.setAge(age);
        attention.setTriageLevel(triageLevel);
        attention.setStatus(AttentionStatus.WAITING);
        attention.setObservations(observations);

        VitalSigns vitalSigns = new VitalSigns();
        vitalSigns.setAttention(attention);
        vitalSigns.setHeartRate(heartRate);
        vitalSigns.setRespiratoryRate(respiratoryRate);
        vitalSigns.setBloodPressure(bloodPressure);
        vitalSigns.setTemperature(temperature);
        vitalSigns.setOxygenSaturation(oxygenSaturation);

        attention.setVitalSigns(vitalSigns);

        return attentionRepository.save(attention);
    }
}
