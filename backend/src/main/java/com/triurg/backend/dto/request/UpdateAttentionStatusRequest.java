package com.triurg.backend.dto.request;

import com.triurg.backend.enums.AttentionStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateAttentionStatusRequest {

    @NotNull(message = "New attention status is required")
    private AttentionStatus status;

    public UpdateAttentionStatusRequest() {
    }

    public AttentionStatus getStatus() {
        return status;
    }

    public void setStatus(AttentionStatus status) {
        this.status = status;
    }
}
