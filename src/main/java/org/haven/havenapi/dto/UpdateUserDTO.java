package org.haven.havenapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.haven.havenapi.model.User;

public record UpdateUserDTO(
        @NotBlank @Size(max = 120) String userName,
        @Min(15) @Max(90) int age,
        @NotNull User.Gender gender) {
}
