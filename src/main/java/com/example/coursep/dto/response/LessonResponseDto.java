package com.example.coursep.dto.response;

import lombok.Data;

@Data
public class LessonResponseDto {
    private Long id;
    private String name;
    private int lessonHour;
    private boolean active;
    private String createdAt;
    private String updatedAt;
}
