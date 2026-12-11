package org.haven.havenapi.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.haven.havenapi.config.AuthInterceptor;
import org.haven.havenapi.dto.CreateFocusSessionDTO;
import org.haven.havenapi.model.FocusSession;
import org.haven.havenapi.service.FocusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/focus-sessions")
public class FocusController {
    private final FocusService focusService;

    @PostMapping
    public ResponseEntity<FocusSession> start(@RequestAttribute(AuthInterceptor.USER_ID) String userId,
                                              @Valid @RequestBody CreateFocusSessionDTO createFocusSessionDTO) throws SQLException {
        return ResponseEntity.status(HttpStatus.CREATED).body(focusService.startSession(userId, createFocusSessionDTO));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Void> complete(@PathVariable String id, @RequestAttribute(AuthInterceptor.USER_ID) String userId) throws SQLException {
        focusService.completeSession(id, userId);
        return ResponseEntity.noContent().build();
    }
}
