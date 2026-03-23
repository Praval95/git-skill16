package com.example.sra;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Map<String, String> handle(Exception e) {
        return Map.of("error", e.getMessage());
    }
}
