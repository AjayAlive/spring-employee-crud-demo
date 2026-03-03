package com.javatech.employee.advise;

import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHandlerAdvise {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    public Map<String, String> handleUserNotFoundException(UserNotFoundException userNotFoundException){
        Map<String, String> errorMap = new HashMap<>();
        errorMap.put("Error Message: ",userNotFoundException.getMessage());
        return errorMap;
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(CityNotFoundException.class)
    public Map<String, String> handleCityNotFoundException(CityNotFoundException cityNotFoundException){
        Map<String, String> errorMap = new HashMap<>();
        errorMap.put("Error Message: ",cityNotFoundException.getMessage());
        return errorMap;
    }
}
