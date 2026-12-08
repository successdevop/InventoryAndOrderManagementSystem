package com.sioms.controller;

import com.sioms.dto.employee.EmployeeCreateRequestDTO;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.exceptions.AppExceptionHandler;
import com.sioms.models.identity.Employee;
import com.sioms.service.AuthServiceImp;

import java.io.IOException;


public class AuthController{
    private final AuthServiceImp authServiceImp;

    public AuthController(AuthServiceImp authServiceImp){
        this.authServiceImp = authServiceImp;
    }

    public EmployeeResponseDTO registerEmployee(EmployeeCreateRequestDTO employeeCreateRequestDTO) throws IOException, AppExceptionHandler {
        return authServiceImp.registerEmployee(employeeCreateRequestDTO);
    }
}