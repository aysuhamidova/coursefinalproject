package com.example.coursep.exception.model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ErrorDetails {
    private int errorCode;
    private String errorMessage;
    private LocalDateTime timestamp;
}
