package com.example.demo.exception;

import com.example.demo.dto.ErrorResponse;
import com.example.demo.exception.DatabaseConstraint.ConstraintMessageMapper;
import com.example.demo.exception.business.BusinessException;
import com.example.demo.exception.business.ResourceNotFoundException;
import com.example.demo.exception.errorType.ErrorType;
import com.example.demo.exception.technical.DatabaseException;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {

        Map<String, String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (oldVal, newVal) -> oldVal
                ));

        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        "VALIDATION_ERROR",
                        "Validation failed",
                        ErrorType.VALIDATION,
                        errors
                )
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(
                        ex.getCode(),
                        ex.getMessage(),
                        ErrorType.BUSINESS,
                        null
                )
        );
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(BusinessException ex) {
        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        ex.getCode(),
                        ex.getMessage(),
                        ErrorType.BUSINESS,
                        null
                )
        );
    }
    //DataIntegrityViolationException
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrity(DataIntegrityViolationException ex) {
        String rootCause = ex.getRootCause() != null ? ex.getRootCause().getMessage() : "";

        // ค้นหา Message จาก Map โดยใช้ชื่อ Constraint ที่เจอใน Error Message
        String message = ConstraintMessageMapper.getMessage(rootCause);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                        new ErrorResponse(
                                "DB_CONFLICT",
                                message,
                                ErrorType.DATABASE,
                                null
                        )
                );
    }

    //for manual exception database exception
    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ErrorResponse> handleDatabase(DatabaseException ex) {
        log.error("Database error: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ErrorResponse(
                        "DATABASE_ERROR",
                        "Internal server error",
                        ErrorType.TECHNICAL,
                        null
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnknown(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ErrorResponse(
                        "UNKNOWN_ERROR",
                        "Unexpected error",
                        ErrorType.TECHNICAL,
                        null
                )
        );
    }
}
