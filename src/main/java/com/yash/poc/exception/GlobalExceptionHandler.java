package com.yash.poc.exception;

import com.yash.poc.dto.response.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Handle generic exception

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGlobalException(Exception ex) {
        ErrorResponseDto error = new ErrorResponseDto(ex.getMessage(), "Internal Server Error");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(PocServiceException.class)
    public ResponseEntity<ErrorResponseDto> handlePocServiceException(PocServiceException ex) {
        ErrorResponseDto error = new ErrorResponseDto(ex.getMessage(), "Business Error");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
