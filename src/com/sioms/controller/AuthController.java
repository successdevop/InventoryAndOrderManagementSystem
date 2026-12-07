package com.sioms.controller;

import com.sioms.exceptions.AppExceptionHandler;
import com.sioms.models.identity.Employee;
import com.sioms.service.AuthServiceImp;

import java.io.IOException;


public class AuthController{
    private final AuthServiceImp authServiceImp;

    public AuthController(AuthServiceImp authServiceImp){
        this.authServiceImp = authServiceImp;
    }

    public Employee registerEmployee(String email, String phoneNumber, String address, String firstName,
                                     String lastName, String passwordHash) throws IOException, AppExceptionHandler {
        return authServiceImp.registerEmployee(email, phoneNumber, address, firstName, lastName, passwordHash);
    }
}