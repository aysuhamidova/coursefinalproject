package com.example.coursep.dto.response;

import lombok.Data;

@Data
public class StudentLessonResponseDto {
    private Long id;
    private Long studentId;
    private Long lessonId;
}
