package com.sioms.interfaces.service;

import com.sioms.models.identity.Employee;

public interface AuthServiceInterface{
    Employee registerEmployee();
    Employee login(String email, String password);
    void logout();
    void resetPassword(String password);
    void forgotPassword(String email, String phoneNumber);
}