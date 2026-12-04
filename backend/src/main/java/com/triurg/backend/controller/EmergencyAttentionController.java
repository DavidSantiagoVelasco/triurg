package com.triurg.backend.controller;

import com.triurg.backend.dto.request.CreateEmergencyAttentionRequest;
import com.triurg.backend.dto.request.UpdateAttentionStatusRequest;
import com.triurg.backend.dto.response.EmergencyAttentionResponse;
import com.triurg.backend.service.EmergencyAttentionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attentions")
public class EmergencyAttentionController {

    private final EmergencyAttentionService attentionService;

    public EmergencyAttentionController(EmergencyAttentionService attentionService) {
        this.attentionService = attentionService;
    }

    @PostMapping
    public ResponseEntity<EmergencyAttentionResponse> createAttention(@Valid @RequestBody CreateEmergencyAttentionRequest request) {
        EmergencyAttentionResponse response = attentionService.createAttention(request.getDocument(), request.getName(), request.getAge(), request.getTriageLevel(), request.getObservations(), request.getHeartRate(), request.getRespiratoryRate(), request.getBloodPressure(), request.getTemperature(), request.getOxygenSaturation());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmergencyAttentionResponse> getAttentionById(@PathVariable Long id) {
        return attentionService.getAttentionById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/waiting")
    public ResponseEntity<List<EmergencyAttentionResponse>> getWaitingQueue() {
        return ResponseEntity.ok(attentionService.getWaitingQueue());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EmergencyAttentionResponse> updateAttentionStatus(@PathVariable Long id, @Valid @RequestBody UpdateAttentionStatusRequest request) {
        EmergencyAttentionResponse response = attentionService.updateAttentionStatus(id, request.getStatus());

        return ResponseEntity.ok(response);
    }
}
