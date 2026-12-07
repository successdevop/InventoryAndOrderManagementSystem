package com.sioms.interfaces.repository;

import com.sioms.models.identity.Employee;
import com.sioms.repository.BaseRepo;

import java.util.Optional;
import java.util.UUID;


public interface EmployeeInterface extends BaseRepoInterface<Employee, UUID> {
    Optional<Employee> findEmployeeByEmail(String email);
    Optional<Employee> findEmployeeByPhoneNumber(String phoneNumber);
}