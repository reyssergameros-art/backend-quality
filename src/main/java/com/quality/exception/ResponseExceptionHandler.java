package com.quality.exception;

import com.quality.exception.header.HeaderException;
import com.quality.exception.resource.ResourceNotFoundException;
import com.quality.exception.response.ErrorResponseBuilder;
import com.quality.exception.response.ResourceErrorResponseBuilder;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.stream.Collectors;

@ControllerAdvice
public class ResponseExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Generic handler for all HeaderException types.
     * Applies Open/Closed Principle (OCP) - handles all header exceptions polymorphically.
     */
    @ExceptionHandler(HeaderException.class)
    public ResponseEntity<com.quality.exception.response.ErrorResponse> handleHeaderException(
            HeaderException ex,
            HttpServletRequest request
    ) {
        com.quality.exception.response.ErrorResponse response = ErrorResponseBuilder.build(ex, request);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Generic handler for all ResourceNotFoundException types (404 errors).
     * Applies Open/Closed Principle (OCP) - handles all resource not found exceptions polymorphically.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<com.quality.exception.response.ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            HttpServletRequest request
    ) {
        com.quality.exception.response.ErrorResponse response = ResourceErrorResponseBuilder.build(ex, request);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomErrorResponse> handleAllException(ModelNotFoundException ex, WebRequest request) {
        CustomErrorResponse err = new CustomErrorResponse(LocalDateTime.now(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(err, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ModelNotFoundException.class)
    public org.springframework.web.ErrorResponse handleModelNotFoundException(ModelNotFoundException ex, WebRequest req) {
        return org.springframework.web.ErrorResponse.builder(ex, HttpStatus.NOT_FOUND, ex.getMessage())
                .title("Model not found")
                .type(URI.create(req.getContextPath()))
                .property("test", "value-test")
                .property("age", 32)
                .build();
    }

    @ExceptionHandler(SQLException.class)
    public ResponseEntity<CustomErrorResponse> handleSQLException(SQLException ex, WebRequest req) {
        CustomErrorResponse res = new CustomErrorResponse(LocalDateTime.now(), ex.getMessage(), req.getDescription(false));
        return new ResponseEntity<>(res, HttpStatus.CONFLICT);
    }


    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String msg = ex.getBindingResult().getAllErrors().stream().map(
                e -> {
                    assert e.getDefaultMessage() != null;
                    return Objects.requireNonNull(e.getCode()).concat(":").concat(e.getDefaultMessage());
                }
        ).collect(Collectors.joining());

        CustomErrorResponse err = new CustomErrorResponse(LocalDateTime.now(), msg, request.getDescription(false));
        return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
    }
}
