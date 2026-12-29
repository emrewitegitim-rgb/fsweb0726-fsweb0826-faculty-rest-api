package com.workintech.faculty.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class FacultyControllerAdvice {
    @ExceptionHandler(FacultyException.class)
    public ResponseEntity<FacultyErrorResponse> handleFacultyException(FacultyException facultyException){
        FacultyErrorResponse errorResponse = new FacultyErrorResponse(
                facultyException.getStatus().value(),
                facultyException.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity
                .status(facultyException.getStatus())
                .body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<FacultyErrorResponse> handleGeneralException(Exception ex) {
        FacultyErrorResponse errorResponse = new FacultyErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }

}
