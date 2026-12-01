package com.sioms.interfaces.repository;

import com.sioms.models.identity.Employee;

import java.util.Optional;


public interface EmployeeInterface{
    Optional<Employee> findEmployeeByEmail(String email);
    Optional<Employee> findEmployeeByPhoneNumber(String email);
}