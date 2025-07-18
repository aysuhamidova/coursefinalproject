package com.example.coursep.service.impl;

import com.example.coursep.dto.request.StudentRequestDto;
import com.example.coursep.dto.response.StudentResponseDto;
import com.example.coursep.entity.Student;
import com.example.coursep.exception.NotFoundException;
import com.example.coursep.mapper.StudentMapper;
import com.example.coursep.repository.StudentRepository;
import com.example.coursep.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
        Student student = studentMapper.mapToStudent(studentRequestDto);
        Student saved = studentRepository.save(student);
        return studentMapper.mapToStudentResponseDto(saved);
    }

    @Override
    @Cacheable(value = "students", key = "#id")
    @Transactional(readOnly = true)
    public StudentResponseDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + id));
        return studentMapper.mapToStudentResponseDto(student);
    }

    @Override
    @Cacheable(value = "students")
    @Transactional(readOnly = true)
    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::mapToStudentResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto studentRequestDto) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + id));
        studentMapper.updateStudent(existing, studentRequestDto);
        Student updated = studentRepository.save(existing);
        return studentMapper.mapToStudentResponseDto(updated);
    }

}
