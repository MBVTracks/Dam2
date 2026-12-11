package com.example.hospitalcrud.ui.error;

import com.example.hospitalcrud.domain.error.DUPLICATED_USERNAME;
import com.example.hospitalcrud.domain.error.FOREIGN_KEY;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(DUPLICATED_USERNAME.class)
    public ResponseEntity<String> duplicatedUserName(DUPLICATED_USERNAME duplicatedUsername) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(duplicatedUsername.getMessage());
    }

    @ExceptionHandler(FOREIGN_KEY.class)
    public ResponseEntity<String> foreignKeyException(FOREIGN_KEY foreignKey) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(foreignKey.getMessage());
    }
}
