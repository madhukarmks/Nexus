package com.nexushr.domain.dto;

import com.nexushr.domain.model.NotificationChannel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class NotificationDtos {

    private NotificationDtos() {
    }

    public record NotificationRequest(
            Long employeeId,
            @NotBlank String subject,
            @NotBlank String body,
            @NotNull NotificationChannel channel
    ) {
    }
}

