package com.example.coursep.dto.response;

import lombok.Data;

@Data
public class StudentResponseDto {
    private Long id;
    private String name;
    private String surname;
    private byte age;
    private String createdAt;
    private String updatedAt;
}
