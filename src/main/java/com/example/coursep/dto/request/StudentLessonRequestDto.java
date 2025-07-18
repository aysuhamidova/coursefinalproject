package com.example.coursep.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentLessonRequestDto {
    @NotNull
    private Long studentId;

    @NotNull
    private Long lessonId;
}
