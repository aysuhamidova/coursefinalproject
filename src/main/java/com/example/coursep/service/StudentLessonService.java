package com.example.coursep.service;

import com.example.coursep.dto.request.StudentLessonRequestDto;
import com.example.coursep.dto.response.StudentLessonResponseDto;

import java.util.List;

public interface StudentLessonService {
    StudentLessonResponseDto assignStudentToLesson(StudentLessonRequestDto requestDto);
    List<StudentLessonResponseDto> getAllStudentLessons();
}
