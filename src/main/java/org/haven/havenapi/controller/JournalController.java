package org.haven.havenapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.haven.havenapi.config.AuthInterceptor;
import org.haven.havenapi.dto.CreateJournalEntryDTO;
import org.haven.havenapi.model.JournalEntry;
import org.haven.havenapi.service.JournalService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/journals")

public class JournalController {
    private final JournalService journalService;

    @PostMapping
    public ResponseEntity<JournalEntry> create(@RequestAttribute(AuthInterceptor.USER_ID) String userId, @Valid @RequestBody CreateJournalEntryDTO createJournalEntryDTO) throws SQLException {
        return ResponseEntity.status(HttpStatus.CREATED).body(journalService.addNote(userId, createJournalEntryDTO));
    }

    @GetMapping
    public List<JournalEntry> getByDate(@RequestAttribute(AuthInterceptor.USER_ID) String userId,
                                        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) throws SQLException {
        return journalService.getDailyLog(userId, date);
    }
}
