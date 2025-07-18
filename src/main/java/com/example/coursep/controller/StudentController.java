package com.example.coursep.controller;

import com.example.coursep.dto.request.StudentRequestDto;
import com.example.coursep.dto.response.StudentResponseDto;
import com.example.coursep.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent (
            @Valid @RequestBody StudentRequestDto studentRequestDto
    ) {
        StudentResponseDto studentResponseDto = studentService.createStudent(studentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent (
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDto studentRequestDto
    ) {
        StudentResponseDto studentResponseDto = studentService.updateStudent(id, studentRequestDto);
        return ResponseEntity.ok(studentResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById (
            @PathVariable Long id
    ) {
        StudentResponseDto studentResponseDto = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        List<StudentResponseDto> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }
}
