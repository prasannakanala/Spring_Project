package com.vilt.saraswati.exception;

<<<<<<< HEAD
//<<<<<<< HEAD
////<<<<<<< HEAD
//=======
//<<<<<<< HEAD
//=======
//
////>>>>>>> 4c3515bb54330d7ba7fbcd304c43b74d8f10427c
////>>>>>>> fda1772f8b32f0b5c659c6fc4331a210fe6aa313
=======

import java.util.HashMap;
import java.util.Map;

>>>>>>> fd5673e42c73cf0d43b9d865a1fa23ae7333c95d
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

<<<<<<< HEAD
//<<<<<<< HEAD
////=======
////>>>>>>> 5160205db44dfca78e3fb63c072e04fdec9cf780
//=======
//<<<<<<< HEAD
//=======
//
//>>>>>>> 4c3515bb54330d7ba7fbcd304c43b74d8f10427c
//>>>>>>> fda1772f8b32f0b5c659c6fc4331a210fe6aa313
import java.util.HashMap;
import java.util.Map;

=======
>>>>>>> fd5673e42c73cf0d43b9d865a1fa23ae7333c95d
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TournamentNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleTournamentNotFound(TournamentNotFoundException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Tournament Not Found");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TeamAlreadyAssignedException.class)
    public ResponseEntity<Map<String, String>> handleTeamAlreadyAssigned(TeamAlreadyAssignedException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Team Already Assigned");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(CancelledTournamentException.class)
    public ResponseEntity<Map<String, String>> handleCancelledTournament(CancelledTournamentException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Cannot change Status");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
    

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<String> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        String message = "Incorrect request method. Supported method(s): " + ex.getSupportedHttpMethods();
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(message);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneral(Exception ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Internal Server Error");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
