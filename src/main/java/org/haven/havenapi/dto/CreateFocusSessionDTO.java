package org.haven.havenapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.time.DurationMax;
import org.hibernate.validator.constraints.time.DurationMin;

import java.time.Duration;

public record CreateFocusSessionDTO(
        @NotBlank String userId,
        @NotNull @DurationMin(seconds = 1) @DurationMax(hours = 24) Duration duration) {
}
