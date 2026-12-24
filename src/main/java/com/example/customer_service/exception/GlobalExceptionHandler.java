package com.example.customer_service.exception;

import com.example.customer_service.dto.response.ApiResp;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResp> handleValidationException(
            MethodArgumentNotValidException exception) {

        ApiResp response = ApiResp.builder()
                .transactionStatusCode(400)
                .transactionStatusDescription(
                        exception.getBindingResult()
                                .getFieldErrors()
                                .get(0)
                                .getDefaultMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    //catch invalid enum
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResp> handleInvalidRequest(
            HttpMessageNotReadableException exception) {

        ApiResp response = ApiResp.builder()
                .transactionStatusCode(400)
                .transactionStatusDescription("Invalid request")
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResp> handleResponseStatusException(
            ResponseStatusException exception) {

        ApiResp response = ApiResp.builder()
                .transactionStatusCode(401)
                .transactionStatusDescription("Customer not found")
                .build();

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

}
