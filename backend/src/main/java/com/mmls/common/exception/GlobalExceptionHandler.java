package com.mmls.common.exception;

import com.mmls.defecttype.service.DefectTypeNotFoundException;
import com.mmls.lot.service.ProductionLotNotFoundException;
import com.mmls.module.service.ModuleNotFoundException;
import com.mmls.product.service.ProductNotFoundException;
import com.mmls.test.service.TestResultNotFoundException;
import com.mmls.test.service.TestResultValidationException;
import com.mmls.testtype.service.TestTypeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(ProductionLotNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductionLotNotFound(ProductionLotNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(TestTypeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTestTypeNotFound(TestTypeNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(DefectTypeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleDefectTypeNotFound(DefectTypeNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(ModuleNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleModuleNotFound(ModuleNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(TestResultNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTestResultNotFound(TestResultNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(TestResultValidationException.class)
    public ResponseEntity<ErrorResponse> handleTestResultValidation(TestResultValidationException exception) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return ResponseEntity.badRequest()
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        List<String> details = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        return ResponseEntity.badRequest()
                .body(ErrorResponse.of(status.value(), status.getReasonPhrase(), "Validation failed", details));
    }
}
