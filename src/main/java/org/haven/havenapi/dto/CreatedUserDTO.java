package org.haven.havenapi.dto;

import org.haven.havenapi.model.User;

/** The token is only ever shown here; the server keeps its hash. */
public record CreatedUserDTO(User user, String token) {
}
