package org.haven.havenapi.dto;

import jakarta.validation.constraints.NotNull;
import org.haven.havenapi.model.Mood;

public record CreateMoodEntryDTO(@NotNull Mood mood, String note) {
}
