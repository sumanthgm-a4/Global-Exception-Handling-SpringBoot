package com.sum.exception_handling_responseentity.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sum.exception_handling_responseentity.exception.ErrorResponse;
import com.sum.exception_handling_responseentity.exception.SampleExceptionOne;
import com.sum.exception_handling_responseentity.exception.SampleExceptionTwo;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handles SampleExceptionOne
    @ExceptionHandler(SampleExceptionOne.class)
    public ResponseEntity<ErrorResponse> handleExceptionOne(SampleExceptionOne e) {
        ErrorResponse response = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.name());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Handles SampleExceptionTwo
    @ExceptionHandler(SampleExceptionTwo.class)
    public ResponseEntity<ErrorResponse> handleExceptionTwo(SampleExceptionTwo e) {
        ErrorResponse response = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.name());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Handles every other generic Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleExceptionGeneric(Exception e) {
        ErrorResponse response = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.name());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
