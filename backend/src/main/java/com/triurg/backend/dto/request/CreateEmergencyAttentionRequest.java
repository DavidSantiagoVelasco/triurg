
package com.triurg.backend.dto.request;

import com.triurg.backend.enums.TriageLevel;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class CreateEmergencyAttentionRequest {

    @NotBlank(message = "Patient document is required")
    @Size(max = 30, message = "Document cannot exceed 30 characters")
    private String document;

    @NotBlank(message = "Patient name is required")
    @Size(max = 150, message = "Name cannot exceed 150 characters")
    private String name;

    @NotNull(message = "Patient age is required")
    @PositiveOrZero(message = "Age cannot be negative")
    private Integer age;

    @NotNull(message = "Triage level is required")
    private TriageLevel triageLevel;

    @Size(max = 2000, message = "Observations cannot exceed 2000 characters")
    private String observations;

    @NotNull(message = "Heart rate is required")
    @Positive(message = "Heart rate must be greater than zero")
    private Integer heartRate;

    @NotNull(message = "Respiratory rate is required")
    @Positive(message = "Respiratory rate must be greater than zero")
    private Integer respiratoryRate;

    @NotBlank(message = "Blood pressure is required")
    @Size(max = 15, message = "Blood pressure cannot exceed 15 characters")
    private String bloodPressure;

    @NotNull(message = "Temperature is required")
    @Digits(integer = 2, fraction = 1, message = "Temperature must have at most one decimal place")
    private BigDecimal temperature;

    @NotNull(message = "Oxygen saturation is required")
    @DecimalMin(value = "0.0", message = "Oxygen saturation cannot be below 0")
    @DecimalMax(value = "100.0", message = "Oxygen saturation cannot exceed 100")
    @Digits(integer = 3, fraction = 2, message = "Oxygen saturation must have at most two decimal places")
    private BigDecimal oxygenSaturation;

    public CreateEmergencyAttentionRequest() {
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public TriageLevel getTriageLevel() {
        return triageLevel;
    }

    public void setTriageLevel(TriageLevel triageLevel) {
        this.triageLevel = triageLevel;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public Integer getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(Integer heartRate) {
        this.heartRate = heartRate;
    }

    public Integer getRespiratoryRate() {
        return respiratoryRate;
    }

    public void setRespiratoryRate(Integer respiratoryRate) {
        this.respiratoryRate = respiratoryRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public BigDecimal getTemperature() {
        return temperature;
    }

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
    }

    public BigDecimal getOxygenSaturation() {
        return oxygenSaturation;
    }

    public void setOxygenSaturation(BigDecimal oxygenSaturation) {
        this.oxygenSaturation = oxygenSaturation;
    }
}
