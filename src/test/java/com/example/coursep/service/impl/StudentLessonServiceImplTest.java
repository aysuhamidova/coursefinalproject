package com.example.coursep.service.impl;

import com.example.coursep.dto.request.StudentLessonRequestDto;
import com.example.coursep.dto.response.StudentLessonResponseDto;
import com.example.coursep.entity.Lesson;
import com.example.coursep.entity.Student;
import com.example.coursep.entity.StudentLesson;
import com.example.coursep.exception.NotFoundException;
import com.example.coursep.mapper.StudentLessonMapper;
import com.example.coursep.repository.LessonRepository;
import com.example.coursep.repository.StudentLessonRepository;
import com.example.coursep.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentLessonServiceImplTest {

    @Mock
    private StudentLessonRepository studentLessonRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private LessonRepository lessonRepository;

    @Mock
    private StudentLessonMapper studentLessonMapper;

    @InjectMocks
    private StudentLessonServiceImpl studentLessonServiceImpl;

    private Student student;
    private Lesson lesson;
    private StudentLesson studentLesson;
    private StudentLessonRequestDto requestDto;
    private StudentLessonResponseDto responseDto;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setName("Aysu");

        lesson = new Lesson();
        lesson.setId(1L);
        lesson.setName("Math");

        studentLesson = new StudentLesson();
        studentLesson.setId(1L);
        studentLesson.setStudent(student);
        studentLesson.setLesson(lesson);

        requestDto = new StudentLessonRequestDto();
        requestDto.setStudentId(1L);
        requestDto.setLessonId(1L);

        responseDto = new StudentLessonResponseDto();
        responseDto.setId(1L);
    }

    @Test
    void assignStudentToLessonSuccessTest() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(lessonRepository.findById(1L)).thenReturn(Optional.of(lesson));
        when(studentLessonRepository.save(any(StudentLesson.class))).thenReturn(studentLesson);
        when(studentLessonMapper.mapToStudentLessonResponseDto(studentLesson)).thenReturn(responseDto);

        StudentLessonResponseDto result = studentLessonServiceImpl.assignStudentToLesson(requestDto);

        assertNotNull(result);
        assertEquals(responseDto, result);

        verify(studentRepository).findById(1L);
        verify(lessonRepository).findById(1L);
        verify(studentLessonRepository).save(any(StudentLesson.class));
        verify(studentLessonMapper).mapToStudentLessonResponseDto(studentLesson);
    }

    @Test
    void assignStudentToLessonStudentNotFoundTest() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(NotFoundException.class, () ->
                studentLessonServiceImpl.assignStudentToLesson(requestDto));

        assertEquals("Student not found with id: 1", exception.getMessage());

        verify(studentRepository).findById(1L);
        verify(lessonRepository, never()).findById(any());
        verify(studentLessonRepository, never()).save(any());
    }

    @Test
    void assignStudentToLessonLessonNotFoundTest() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(lessonRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(NotFoundException.class, () ->
                studentLessonServiceImpl.assignStudentToLesson(requestDto));

        assertEquals("Lesson not found with id: 1", exception.getMessage());

        verify(studentRepository).findById(1L);
        verify(lessonRepository).findById(1L);
        verify(studentLessonRepository, never()).save(any());
    }

    @Test
    void getAllStudentLessonsTest() {
        when(studentLessonRepository.findAll()).thenReturn(List.of(studentLesson));
        when(studentLessonMapper.mapToStudentLessonResponseDto(studentLesson)).thenReturn(responseDto);

        List<StudentLessonResponseDto> result = studentLessonServiceImpl.getAllStudentLessons();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(responseDto, result.get(0));

        verify(studentLessonRepository).findAll();
        verify(studentLessonMapper).mapToStudentLessonResponseDto(studentLesson);
    }
}
