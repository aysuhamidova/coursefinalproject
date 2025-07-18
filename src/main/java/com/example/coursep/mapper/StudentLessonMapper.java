package com.example.coursep.mapper;

import com.example.coursep.dto.response.StudentLessonResponseDto;
import com.example.coursep.entity.StudentLesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentLessonMapper {
    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "lesson.id", target = "lessonId")
    StudentLessonResponseDto mapToStudentLessonResponseDto(StudentLesson studentLesson);
}
