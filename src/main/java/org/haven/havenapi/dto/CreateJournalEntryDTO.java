package org.haven.havenapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateJournalEntryDTO(@NotBlank String userId, @NotBlank String content) {
}
