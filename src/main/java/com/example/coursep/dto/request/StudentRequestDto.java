package com.example.coursep.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRequestDto {
    @NotBlank(message = "name can not be empty null")
    @Size(min = 3,max = 50 , message = "name's length must be between 3 and 50")
    private String name;

    @NotBlank(message = "surname can not be empty and null")
    @Size(min = 3,max = 50 , message = "name's length must be between 3 and 50")
    private String surname;

    @Max(50)
    @Min(0)
    private byte age;
}
