package com.example.bai03_ss13.controller;

import com.example.bai03_ss13.service.exception.FlashSaleBusyException;
import com.example.bai03_ss13.service.exception.FlashSaleClosedException;
import com.example.bai03_ss13.service.exception.OutOfStockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class FlashSaleExceptionHandler {

    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<Map<String, String>> handleOutOfStock(OutOfStockException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(FlashSaleClosedException.class)
    public ResponseEntity<Map<String, String>> handleClosed(FlashSaleClosedException ex) {
        return ResponseEntity.status(HttpStatus.GONE)
                .body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(FlashSaleBusyException.class)
    public ResponseEntity<Map<String, String>> handleBusy(FlashSaleBusyException ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleInvalidInput(IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("message", ex.getMessage()));
    }
}

