package com.example.coursep.exception.handler;

import com.example.coursep.exception.NotFoundException;
import com.example.coursep.exception.model.ErrorDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Locale;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorDetails> handleNotFoundException(NotFoundException ex, Locale locale) {
        String localizedMessage = messageSource.getMessage(ex.getMessageKey(), null, locale);

        ErrorDetails errorDetails = new ErrorDetails (
                HttpStatus.NOT_FOUND.value(),
                localizedMessage,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex, Locale locale) {
        String localizedMessage = messageSource.getMessage("internal.error", null, locale);

        ErrorDetails errorDetails = new ErrorDetails (
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                localizedMessage,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
