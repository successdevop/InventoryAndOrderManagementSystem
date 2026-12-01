package com.sioms.exceptions;

public class AppExceptionHandler extends Exception{

    public AppExceptionHandler(String message){
        super(message);
    }

    public AppExceptionHandler(String message, Throwable cause){
        super(message, cause);
    }
}