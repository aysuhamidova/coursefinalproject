package com.example.coursep.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class LessonRequestDto {
    @NotBlank(message = "name can not be empty null")
    @Size(min = 3,max = 50 , message = "name's length must be between 3 and 50")
    private String name;

    @Max(5)
    @Min(1)
    private int lessonHour;

    private boolean active;

}
