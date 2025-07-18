package com.example.coursep.controller;

import com.example.coursep.dto.request.LessonRequestDto;
import com.example.coursep.dto.response.LessonResponseDto;
import com.example.coursep.service.LessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/lessons")
public class LessonController {
    private final LessonService lessonService;

    @PostMapping
    public ResponseEntity<LessonResponseDto> createLesson (
            @Valid @RequestBody LessonRequestDto lessonRequestDto) {
        LessonResponseDto lessonResponseDto = lessonService.createLesson(lessonRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(lessonResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LessonResponseDto> updateLesson (
            @PathVariable Long id,
            @Valid @RequestBody LessonRequestDto lessonRequestDto
    ) {
        LessonResponseDto lessonResponseDto = lessonService.updateLesson(id, lessonRequestDto);
        return ResponseEntity.ok(lessonResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LessonResponseDto> getLessonById (
            @PathVariable Long id
    ) {
        LessonResponseDto lessonResponseDto = lessonService.getLessonById(id);
        return ResponseEntity.ok(lessonResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<LessonResponseDto>> getAllLessons() {
        List<LessonResponseDto> lessons = lessonService.getAllLessons();
        return ResponseEntity.ok(lessons);
    }
}
