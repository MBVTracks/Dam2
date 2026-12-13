package org.example.springloginregistroactivmb.errors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlers {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> notFoundException(NotFoundException nfe) {
        ApiError apiError = new ApiError(nfe.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<ApiError> invalidPasswordException(InvalidPasswordException ipe) {
        ApiError apiError = new ApiError(ipe.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiError);
    }

    @ExceptionHandler(NotActivatedException.class)
    public ResponseEntity<ApiError> notActivatedException(NotActivatedException nae) {
        ApiError apiError = new ApiError(nae.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(apiError);
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<ApiError> userAlreadyExistsException(UserAlreadyExistException uaee) {
        ApiError apiError = new ApiError(uaee.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(apiError);
    }

    @ExceptionHandler(FieldFilledException.class)
    public ResponseEntity<ApiError> fieldFillerException(FieldFilledException ffe) {
        ApiError apiError = new ApiError(ffe.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }
}
