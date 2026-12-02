package com.sioms.service;

import com.sioms.interfaces.repository.EmployeeInterface;


public class EmployeeService{
    private final EmployeeInterface employeeInterface;

    public EmployeeService(EmployeeInterface employeeInterface){
        this.employeeInterface = employeeInterface;
    }
}