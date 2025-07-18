package com.example.coursep.service.impl;

import com.example.coursep.dto.request.StudentRequestDto;
import com.example.coursep.dto.response.StudentResponseDto;
import com.example.coursep.entity.Student;
import com.example.coursep.exception.NotFoundException;
import com.example.coursep.mapper.StudentMapper;
import com.example.coursep.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentMapper studentMapper;

    @Mock
    private RedisTemplate<String, Object> redisTemplate;

    @Mock
    private ValueOperations<String, Object> valueOperations;

    @InjectMocks
    private StudentServiceImpl studentServiceImpl;

    private Student student;
    private StudentRequestDto studentRequestDto;
    private StudentResponseDto studentResponseDto;

    @BeforeEach
    void setUp() {
        studentRequestDto = new StudentRequestDto();
        studentRequestDto.setName("Aysu");
        studentRequestDto.setSurname("Hamidova");

        student = new Student();
        student.setId(1L);
        student.setName("Aysu");
        student.setSurname("Hamidova");

        studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(1L);
        studentResponseDto.setName("Aysu");
        studentResponseDto.setSurname("Hamidova");
    }

    @Test
    void createStudentTest() {
        when(studentMapper.mapToStudent(studentRequestDto)).thenReturn(student);
        when(studentRepository.save(student)).thenReturn(student);
        when(studentMapper.mapToStudentResponseDto(student)).thenReturn(studentResponseDto);

        StudentResponseDto result = studentServiceImpl.createStudent(studentRequestDto);

        assertNotNull(result);
        assertEquals(studentResponseDto, result);

        verify(studentMapper).mapToStudent(studentRequestDto);
        verify(studentRepository).save(student);
        verify(studentMapper).mapToStudentResponseDto(student);
    }

    @Test
    void getStudentByIdFromDbTest() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.get("students::1")).thenReturn(null);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentMapper.mapToStudentResponseDto(student)).thenReturn(studentResponseDto);

        StudentResponseDto result = studentServiceImpl.getStudentById(1L);

        assertNotNull(result);
        assertEquals(studentResponseDto, result);

        verify(studentRepository).findById(1L);
        verify(studentMapper).mapToStudentResponseDto(student);
    }

    @Test
    void getStudentByIdNotFoundTest() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(NotFoundException.class, () ->
                studentServiceImpl.getStudentById(1L));

        assertEquals("Student not found with id: 1", exception.getMessage());
        verify(studentRepository).findById(1L);
    }

    @Test
    void getAllStudentsTest() {
        when(studentRepository.findAll()).thenReturn(List.of(student));
        when(studentMapper.mapToStudentResponseDto(student)).thenReturn(studentResponseDto);

        List<StudentResponseDto> result = studentServiceImpl.getAllStudents();

        assertNotNull(result);
        assertEquals(1, result.size());

        verify(studentRepository).findAll();
        verify(studentMapper).mapToStudentResponseDto(student);
    }

    @Test
    void updateStudentTest() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        doNothing().when(studentMapper).updateStudent(student, studentRequestDto);
        when(studentRepository.save(student)).thenReturn(student);
        when(studentMapper.mapToStudentResponseDto(student)).thenReturn(studentResponseDto);

        StudentResponseDto result = studentServiceImpl.updateStudent(1L, studentRequestDto);

        assertNotNull(result);
        assertEquals(studentResponseDto, result);

        verify(studentMapper).updateStudent(student, studentRequestDto);
        verify(studentRepository).save(student);
    }
}
