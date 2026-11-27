package org.generation.apich73.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.LinkedHashMap;

@RestControllerAdvice //Centraliza eventos de tipo HTTP en los controladores
public class ApiExceptionHandler {
    // Spring MVC: asocia un tipo de excepción con respuestas HTPP
    @ExceptionHandler(ProductNotFoundException.class)
    // Método público para controllar el 404
    public ResponseEntity<Map<String, String>> notFound(ProductNotFoundException e) {
        return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> invalid(MethodArgumentNotValidException e){
        Map<String, String> errors= new LinkedHashMap<>();

        e.getBindingResult().getFieldErrors().forEach( f -> errors.put(f.getField(), f.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }
}
