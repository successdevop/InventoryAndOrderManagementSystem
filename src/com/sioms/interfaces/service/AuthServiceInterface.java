package com.sioms.interfaces.service;

import com.sioms.dto.employee.EmployeeCreateRequestDTO;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.exceptions.AppExceptionHandler;
import com.sioms.models.identity.Employee;

import java.io.IOException;

public interface AuthServiceInterface{
    EmployeeResponseDTO registerEmployee(EmployeeCreateRequestDTO employeeCreateRequestDTO)
            throws AppExceptionHandler, IOException;

    Employee login(String email, String password);

    void logout();

    void resetPassword(String password);

    void forgotPassword(String email, String phoneNumber);
}