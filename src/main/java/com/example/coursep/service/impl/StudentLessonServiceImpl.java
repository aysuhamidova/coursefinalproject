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
import com.example.coursep.service.StudentLessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentLessonServiceImpl implements StudentLessonService {

    private final StudentLessonRepository studentLessonRepository;
    private final StudentRepository studentRepository;
    private final LessonRepository lessonRepository;
    private final StudentLessonMapper studentLessonMapper;

    @Override
    public StudentLessonResponseDto assignStudentToLesson(StudentLessonRequestDto requestDto) {
        Student student = studentRepository.findById(requestDto.getStudentId())
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + requestDto.getStudentId()));

        Lesson lesson = lessonRepository.findById(requestDto.getLessonId())
                .orElseThrow(() -> new NotFoundException("Lesson not found with id: " + requestDto.getLessonId()));

        StudentLesson studentLesson = new StudentLesson();
        studentLesson.setStudent(student);
        studentLesson.setLesson(lesson);

        StudentLesson saved = studentLessonRepository.save(studentLesson);
        return studentLessonMapper.mapToStudentLessonResponseDto(saved);
    }

    @Override
    public List<StudentLessonResponseDto> getAllStudentLessons() {
        return studentLessonRepository.findAll()
                .stream()
                .map(studentLessonMapper::mapToStudentLessonResponseDto)
                .collect(Collectors.toList());
    }
}
