package com.example.moneymanager.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EditTimeExpiredException.class)
    public ResponseEntity<String> handleEditTime(EditTimeExpiredException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
