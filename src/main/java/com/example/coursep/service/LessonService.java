package com.example.coursep.service;


import com.example.coursep.dto.request.LessonRequestDto;
import com.example.coursep.dto.response.LessonResponseDto;

import java.util.List;

public interface LessonService {
    LessonResponseDto createLesson(LessonRequestDto lessonRequestDto);
    LessonResponseDto updateLesson(Long id, LessonRequestDto lessonRequestDto);
    LessonResponseDto getLessonById(Long id);
    List<LessonResponseDto> getAllLessons();
}
