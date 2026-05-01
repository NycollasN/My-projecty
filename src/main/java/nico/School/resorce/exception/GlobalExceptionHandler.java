//package nico.School.resorce.exception;

import ch.qos.logback.core.status.Status;
import jakarta.servlet.http.HttpServletRequest;
import nico.School.services.Exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

// serve para evitar os try cath
/*@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<EstandardError> resouceNotFound(ResourceNotFoundException e, HttpServletRequest request);

HttpStatus status= HttpStatus.NOT_FOUND;
EstandardError err = new EstandardError(
        Instant.now(),
        status.value(),
        "Resouce not found"

)

}*/
