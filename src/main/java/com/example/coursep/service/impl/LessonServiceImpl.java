package com.example.coursep.service.impl;

import com.example.coursep.dto.request.LessonRequestDto;
import com.example.coursep.dto.response.LessonResponseDto;
import com.example.coursep.entity.Lesson;
import com.example.coursep.exception.NotFoundException;
import com.example.coursep.mapper.LessonMapper;
import com.example.coursep.repository.LessonRepository;
import com.example.coursep.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final LessonMapper lessonMapper;

    @Override
    public LessonResponseDto createLesson(LessonRequestDto lessonRequestDto) {
        Lesson lesson = lessonMapper.mapToLesson(lessonRequestDto);
        Lesson saved = lessonRepository.save(lesson);
        return lessonMapper.mapToLessonResponseDto(saved);
    }

    @Override
    @Cacheable(value = "lessons", key = "#id")
    @Transactional(readOnly = true)
    public LessonResponseDto getLessonById(Long id) {
        Lesson lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Lesson not found with id: " + id));
        return lessonMapper.mapToLessonResponseDto(lesson);
    }

    @Override
    @Cacheable(value = "lessons")
    @Transactional(readOnly = true)
    public List<LessonResponseDto> getAllLessons() {
        return lessonRepository.findAll()
                .stream()
                .map(lessonMapper::mapToLessonResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public LessonResponseDto updateLesson(Long id, LessonRequestDto lessonRequestDto) {
        Lesson existing = lessonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Lesson not found with id: " + id));
        lessonMapper.updateLesson(existing, lessonRequestDto);
        Lesson updated = lessonRepository.save(existing);
        return lessonMapper.mapToLessonResponseDto(updated);
    }

}
