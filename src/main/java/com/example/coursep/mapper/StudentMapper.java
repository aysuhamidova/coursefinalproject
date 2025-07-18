package com.example.coursep.mapper;

import com.example.coursep.dto.request.StudentRequestDto;
import com.example.coursep.dto.response.StudentResponseDto;
import com.example.coursep.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "studentLessons", ignore = true)
    Student mapToStudent(StudentRequestDto studentRequestDto);

    StudentResponseDto mapToStudentResponseDto(Student student);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "studentLessons", ignore = true)
    void updateStudent(@MappingTarget Student student, StudentRequestDto studentRequestDto);
}
