package com.cognitech.springbootdemo.errorhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;

@ControllerAdvice
public class StudentExceptionHandler
{
    //---------------------------------------------------------------------------------------------
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleStudentException(StudentException studentException)
    {
        StudentErrorResponse error = new StudentErrorResponse(HttpStatus.NOT_FOUND, studentException.getMessage(), LocalDate.now());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    //---------------------------------------------------------------------------------------------
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleAllExceptions(Exception exception)
    {
        StudentErrorResponse error = new StudentErrorResponse(HttpStatus.BAD_REQUEST, exception.getMessage(), LocalDate.now());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
