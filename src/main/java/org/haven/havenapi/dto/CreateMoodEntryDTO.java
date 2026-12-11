package org.haven.havenapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.haven.havenapi.model.Mood;

public record CreateMoodEntryDTO(@NotBlank String userId, @NotNull Mood mood, String note) {
}
