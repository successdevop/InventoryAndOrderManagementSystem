package com.sioms.service;

import com.sioms.interfaces.repository.EmployeeInterface;
import com.sioms.interfaces.service.AuthServiceInterface;
import com.sioms.models.identity.Employee;

public class AuthServiceImp implements AuthServiceInterface {
    private final EmployeeInterface employeeInterface;

    public AuthServiceImp(EmployeeInterface employeeInterface){
        this.employeeInterface = employeeInterface;
    }

    @Override
    public Employee registerEmployee() {
        return null;
    }

    @Override
    public Employee login(String email, String password) {
        return null;
    }

    @Override
    public void logout() {

    }

    @Override
    public void resetPassword(String password) {

    }

    @Override
    public void forgotPassword(String email, String phoneNumber) {

    }
}