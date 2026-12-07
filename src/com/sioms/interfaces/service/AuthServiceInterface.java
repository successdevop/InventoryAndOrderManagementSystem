package com.sioms.interfaces.service;

import com.sioms.exceptions.AppExceptionHandler;
import com.sioms.models.identity.Employee;

import java.io.IOException;

public interface AuthServiceInterface{
    Employee registerEmployee(String email, String phoneNumber, String address, String firstName,
                              String lastName, String passwordHash) throws AppExceptionHandler, IOException;
    Employee login(String email, String password);
    void logout();
    void resetPassword(String password);
    void forgotPassword(String email, String phoneNumber);
}