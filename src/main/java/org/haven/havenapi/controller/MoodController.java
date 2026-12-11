package org.haven.havenapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.haven.havenapi.config.AuthInterceptor;
import org.haven.havenapi.dto.CreateMoodEntryDTO;
import org.haven.havenapi.model.MoodEntry;
import org.haven.havenapi.service.MoodService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/moods")
public class MoodController {
    private final MoodService moodService;

    @PostMapping
    public ResponseEntity<MoodEntry> create(@RequestAttribute(AuthInterceptor.USER_ID) String userId, @Valid @RequestBody CreateMoodEntryDTO createMoodEntryDTO) throws SQLException {
        return ResponseEntity.status(HttpStatus.CREATED).body(moodService.recordMood(userId, createMoodEntryDTO));
    }

    @GetMapping
    public List<MoodEntry> getByDate(
            @RequestAttribute(AuthInterceptor.USER_ID) String userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) throws SQLException {
        return moodService.getDailyHistory(userId, date);
    }
}
