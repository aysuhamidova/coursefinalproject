package com.example.coursep.controller;

import com.example.coursep.dto.request.StudentLessonRequestDto;
import com.example.coursep.dto.response.StudentLessonResponseDto;
import com.example.coursep.service.StudentLessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student-lessons")
public class StudentLessonController {
    private final StudentLessonService studentLessonService;

    @PostMapping
    public ResponseEntity<StudentLessonResponseDto> assignStudentToLesson (
            @Valid @RequestBody StudentLessonRequestDto studentLessonRequestDto
    ) {
        StudentLessonResponseDto studentLessonResponseDto = studentLessonService.assignStudentToLesson(studentLessonRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentLessonResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<StudentLessonResponseDto>> getAllStudentLessons() {
        List<StudentLessonResponseDto> studentLessons = studentLessonService.getAllStudentLessons();
        return ResponseEntity.ok(studentLessons);
    }
}
