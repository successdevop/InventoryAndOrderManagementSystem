package com.sioms.service;

import com.sioms.enums.EmployeeRole;
import com.sioms.exceptions.AppExceptionHandler;
import com.sioms.interfaces.repository.EmployeeInterface;
import com.sioms.interfaces.service.AuthServiceInterface;
import com.sioms.models.baseModels.TimestampData;
import com.sioms.models.identity.Employee;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static com.sioms.utility.AuthUtil.hashPassword;
import static com.sioms.utility.Utils.generateID;

public class AuthServiceImp implements AuthServiceInterface {
    private final EmployeeInterface employeeInterface;

    public AuthServiceImp(EmployeeInterface employeeInterface){
        this.employeeInterface = employeeInterface;
    }

    @Override
    public Employee registerEmployee(String email, String phoneNumber, String address, String firstName,
                                     String lastName, String passwordHash) throws AppExceptionHandler, IOException {
        Optional<Employee> employee = employeeInterface.findEmployeeByEmail(email);
        if(employee.isPresent()){
            throw new AppExceptionHandler("Employee already exist");
        }

        Optional<Employee> employeePhoneNumber = employeeInterface.findEmployeeByPhoneNumber(phoneNumber);
        if (employeePhoneNumber.isPresent()){
            throw new AppExceptionHandler("Phone Number already taken");
        }

        String hashedPassword = hashPassword(passwordHash);

        Employee newEmployee = new Employee(generateID(), email, phoneNumber, isActive, address, timestampData, firstName,
                lastName, EmployeeRole.ADMIN, hashedPassword, null);

        employeeInterface.save(newEmployee);

        return newEmployee;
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