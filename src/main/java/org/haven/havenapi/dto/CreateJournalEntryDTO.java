package org.haven.havenapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateJournalEntryDTO(@NotBlank String content) {
}
