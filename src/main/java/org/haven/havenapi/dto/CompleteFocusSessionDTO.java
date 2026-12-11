package org.haven.havenapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CompleteFocusSessionDTO(@NotBlank String userId) {
}
