package com.bai5.exception;

import com.bai5.dto.ErrorResponse;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(HighRiskException.class)
    public ResponseEntity<ErrorResponse>
    handleHighRisk(HighRiskException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(400, ex.getMessage()));
    }

    @ExceptionHandler(InvalidAddressException.class)
    public ResponseEntity<ErrorResponse>
    handleInvalidAddress(InvalidAddressException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(400, ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse>
    handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(400, ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>
    handleOther(Exception ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(400, "Lỗi hệ thống"));
    }
}