package com.techtrack.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String, String>> handleException(MethodArgumentNotValidException ex) {
        HashMap<String,String> errors = new HashMap<String, String>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            errors.put(error.getObjectName(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<HashMap<String, String>> handleException(ConstraintViolationException ex) {
        HashMap<String,String> errors = new HashMap<String, String>();
        ex.getConstraintViolations().forEach((error) -> {
            errors.put(error.getPropertyPath().toString(), error.getMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(FunctieNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleFunctionNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Function not found!!"));
    }

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleDepartamentNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "The department was not found!!"));
    }

    @ExceptionHandler(DepartamentNameNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleDepartmentNameNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "The name was not found!!"));
    }

    @ExceptionHandler(AngajatNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleAngajatException(
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "The employee was not found!!"));
    }

    @ExceptionHandler(AngajatNumeNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleFunctieNameNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "The name was not found!!"));
    }

    @ExceptionHandler(AngajatFullNameNotFoundException.class)
    public ResponseEntity<Map<String, String>> handelAngajatFullNameNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "No employee with such a first and last name was found!!"));
    }

    @ExceptionHandler(LocationNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleLocationNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Location not found!!"));
    }

    @ExceptionHandler(EchipamentTipNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEchipamentTipNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "This type of equipment does not exist!!"));
    }

    @ExceptionHandler(EchipamentModelNotFoundException.class)
    public ResponseEntity<Map<String, String>> handelEchipamentModelNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "This equipment model does not exist!!"));
    }

    @ExceptionHandler(EchipamentStareNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEchipamentStareNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "The equipment with such a status was not found!!"));
    }

    @ExceptionHandler(MentenantaStatusNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleMentenantaStatusNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "The status for this maintenance was not found!!"));
    }

    @ExceptionHandler(MentenantaNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleMentenantaNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Maintenance not found!!"));
    }


    @ExceptionHandler(TransferNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleTransferNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Transfer not found!!"));
    }

    @ExceptionHandler(EchipamentNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEchioantNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Equipment not found!!"));
    }


}
