package com.togithub.authorizationusersrestapi.ExceptionHandler;

import com.togithub.authorizationusersrestapi.Exceptions.FatalAuthorizationRole;
import com.togithub.authorizationusersrestapi.Exceptions.FatalFoundUserByUserName;
import com.togithub.authorizationusersrestapi.Exceptions.FatalLoginUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(HttpMessageNotReadableException ex) {
        Map<String, String> errors = new HashMap<>();
        log.info(ex.getMessage());
        errors.put("details", "The request body is empty");

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        log.info(ex.getMessage());
        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FatalFoundUserByUserName.class)
    public ResponseEntity<Map<String, String>> FatalFoundUserByUserName(FatalFoundUserByUserName ex) {
        Map<String, String> errors = new HashMap<>();
        log.info(ex.getMessage());
        errors.put("details", "User is not found");
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FatalLoginUser.class)
    public ResponseEntity<Map<String, String>> FatalLoginUser(FatalLoginUser ex) {
        Map<String, String> errors = new HashMap<>();
        log.info(ex.getMessage());
        errors.put("details", "Invalid username or password");
        return new ResponseEntity<>(errors, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(FatalAuthorizationRole.class)
    public ResponseEntity<Map<String, String>> FatalAuthorizationRole(FatalAuthorizationRole ex) {
        Map<String, String> errors = new HashMap<>();
        log.info(ex.getMessage());
        errors.put("details", "Wrong role");
        return new ResponseEntity<>(errors, HttpStatus.FORBIDDEN);
    }
}
