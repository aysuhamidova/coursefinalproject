package com.example.coursep.service.impl;

import com.example.coursep.dto.request.LessonRequestDto;
import com.example.coursep.dto.response.LessonResponseDto;
import com.example.coursep.entity.Lesson;
import com.example.coursep.exception.NotFoundException;
import com.example.coursep.mapper.LessonMapper;
import com.example.coursep.repository.LessonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LessonServiceImplTest {

    @Mock
    private LessonRepository lessonRepository;

    @Mock
    private LessonMapper lessonMapper;

    @Mock
    private RedisTemplate<String, Object> redisTemplate;

    @Mock
    private ValueOperations<String, Object> valueOperations;

    @InjectMocks
    private LessonServiceImpl lessonServiceImpl;

    private Lesson lesson;
    private LessonRequestDto lessonRequestDto;
    private LessonResponseDto lessonResponseDto;

    @BeforeEach
    void setUp() {
        lessonRequestDto = new LessonRequestDto();
        lessonRequestDto.setName("Math");

        lesson = new Lesson();
        lesson.setId(1L);
        lesson.setName("Math");

        lessonResponseDto = new LessonResponseDto();
        lessonResponseDto.setId(1L);
        lessonResponseDto.setName("Math");
    }

    @Test
    void createLessonTest() {
        when(lessonMapper.mapToLesson(lessonRequestDto)).thenReturn(lesson);
        when(lessonRepository.save(lesson)).thenReturn(lesson);
        when(lessonMapper.mapToLessonResponseDto(lesson)).thenReturn(lessonResponseDto);

        LessonResponseDto result = lessonServiceImpl.createLesson(lessonRequestDto);

        assertNotNull(result);
        assertEquals(lessonResponseDto, result);

        verify(lessonMapper).mapToLesson(lessonRequestDto);
        verify(lessonRepository).save(lesson);
        verify(lessonMapper).mapToLessonResponseDto(lesson);
    }

    @Test
    void getLessonByIdNotFoundTest() {
        when(lessonRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(NotFoundException.class, () ->
                lessonServiceImpl.getLessonById(1L));

        assertEquals("Lesson not found with id: 1", exception.getMessage());
        verify(lessonRepository).findById(1L);
    }
}
