package com.example.app.controller;

import com.example.app.dto.ApiMessageResponse;
import com.example.app.service.BadRequestException;
import com.example.app.service.NotFoundException;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiMessageResponse> notFound(NotFoundException ex) { return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiMessageResponse(ex.getMessage())); }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiMessageResponse> badRequest(BadRequestException ex) { return ResponseEntity.badRequest().body(new ApiMessageResponse(ex.getMessage())); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validation(MethodArgumentNotValidException ex) { Map<String,String> errors = new HashMap<>(); ex.getBindingResult().getFieldErrors().forEach(e -> errors.put(e.getField(), e.getDefaultMessage())); return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(errors); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiMessageResponse> generic(Exception ex) { return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiMessageResponse("Unexpected error: " + ex.getMessage())); }
}
