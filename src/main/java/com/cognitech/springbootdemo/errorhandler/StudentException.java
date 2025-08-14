package com.cognitech.springbootdemo.errorhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;

public class StudentException extends RuntimeException
{
    public StudentException(String message)
    {
        super(message);
    }

    public StudentException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public StudentException(Throwable cause)
    {
        super(cause);
    }

    public StudentException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
