package com.example.coursep.service;

import com.example.coursep.dto.request.StudentRequestDto;
import com.example.coursep.dto.response.StudentResponseDto;

import java.util.List;

public interface StudentService {
    StudentResponseDto createStudent(StudentRequestDto requestDto);
    StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto);
    StudentResponseDto getStudentById(Long id);
    List<StudentResponseDto> getAllStudents();
}
