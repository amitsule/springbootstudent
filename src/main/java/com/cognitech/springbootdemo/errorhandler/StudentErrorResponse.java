package com.cognitech.springbootdemo.errorhandler;

import org.springframework.http.HttpStatus;

import java.time.LocalDate;

public record StudentErrorResponse(HttpStatus status, String message, LocalDate timestamp)
{
}
