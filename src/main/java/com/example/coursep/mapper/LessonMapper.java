package com.example.coursep.mapper;

import com.example.coursep.dto.request.LessonRequestDto;
import com.example.coursep.dto.response.LessonResponseDto;
import com.example.coursep.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LessonMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "studentLessons", ignore = true)
    Lesson mapToLesson(LessonRequestDto lessonRequestDto);

    LessonResponseDto mapToLessonResponseDto(Lesson lesson);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "studentLessons", ignore = true)
    void updateLesson(@MappingTarget Lesson lesson, LessonRequestDto lessonRequestDto);
}
