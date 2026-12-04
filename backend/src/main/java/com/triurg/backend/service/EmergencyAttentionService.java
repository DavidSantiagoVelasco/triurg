package com.triurg.backend.service;

import com.triurg.backend.dto.response.EmergencyAttentionResponse;
import com.triurg.backend.entity.EmergencyAttention;
import com.triurg.backend.entity.Patient;
import com.triurg.backend.entity.VitalSigns;
import com.triurg.backend.enums.AttentionStatus;
import com.triurg.backend.enums.TriageLevel;
import com.triurg.backend.exception.InvalidAttentionStatusTransitionException;
import com.triurg.backend.repository.EmergencyAttentionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EmergencyAttentionService {

    private final EmergencyAttentionRepository attentionRepository;
    private final PatientService patientService;

    public EmergencyAttentionService(EmergencyAttentionRepository attentionRepository, PatientService patientService) {
        this.attentionRepository = attentionRepository;
        this.patientService = patientService;
    }

    @Transactional
    public EmergencyAttentionResponse createAttention(String document, String name, Integer age, TriageLevel triageLevel, String observations, Integer heartRate, Integer respiratoryRate, String bloodPressure, BigDecimal temperature, BigDecimal oxygenSaturation) {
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

        EmergencyAttention savedAttention = attentionRepository.save(attention);

        return mapToResponse(savedAttention);
    }

    @Transactional(readOnly = true)
    public Optional<EmergencyAttentionResponse> getAttentionById(Long id) {
        return attentionRepository.findById(id).map(this::mapToResponse);
    }

    private EmergencyAttentionResponse mapToResponse(EmergencyAttention attention) {
        EmergencyAttentionResponse response = new EmergencyAttentionResponse();

        response.setId(attention.getId());
        response.setPatientDocument(attention.getPatient().getDocument());
        response.setPatientName(attention.getPatient().getName());
        response.setAge(attention.getAge());
        response.setArrivalTime(attention.getArrivalTime());
        response.setTriageLevel(attention.getTriageLevel());
        response.setStatus(attention.getStatus());
        response.setObservations(attention.getObservations());

        VitalSigns vitalSigns = attention.getVitalSigns();

        response.setHeartRate(vitalSigns.getHeartRate());
        response.setRespiratoryRate(vitalSigns.getRespiratoryRate());
        response.setBloodPressure(vitalSigns.getBloodPressure());
        response.setTemperature(vitalSigns.getTemperature());
        response.setOxygenSaturation(vitalSigns.getOxygenSaturation());

        return response;
    }

    @Transactional(readOnly = true)
    public List<EmergencyAttentionResponse> getWaitingQueue() {
        return attentionRepository.findWaitingQueue(AttentionStatus.WAITING).stream().map(this::mapToResponse).toList();
    }

    @Transactional
    public EmergencyAttentionResponse updateAttentionStatus(Long id, AttentionStatus newStatus) {
        EmergencyAttention attention = attentionRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Emergency attention not found with ID: " + id));

        AttentionStatus currentStatus = attention.getStatus();

        boolean validTransition = switch (currentStatus) {
            case WAITING -> newStatus == AttentionStatus.IN_CARE || newStatus == AttentionStatus.LEFT_WITHOUT_CARE;

            case IN_CARE -> newStatus == AttentionStatus.DISCHARGED;

            case DISCHARGED, LEFT_WITHOUT_CARE -> false;
        };

        if (!validTransition) {
            throw new InvalidAttentionStatusTransitionException("Cannot change attention status from " + currentStatus + " to " + newStatus);
        }

        attention.setStatus(newStatus);

        return mapToResponse(attention);
    }
}
