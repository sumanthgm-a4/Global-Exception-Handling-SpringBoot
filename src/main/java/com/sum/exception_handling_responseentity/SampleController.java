package com.sum.exception_handling_responseentity;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sum.exception_handling_responseentity.exception.SampleExceptionOne;

@RestController
public class SampleController {

    @GetMapping("/exception-one")
    public ResponseEntity<?> testExceptionOne() {
        throw new SampleExceptionOne("SampleExceptionOne thrown successfully");
    }

    @GetMapping("/exception-two")
    public ResponseEntity<?> testExceptionTwo() {
        throw new SampleExceptionOne("SampleExceptionTwo thrown successfully");
    }

    @GetMapping("/exception")
    public ResponseEntity<?> testExceptionGeneric() {
        throw new SampleExceptionOne("Generic Exception thrown successfully");
    }
}
