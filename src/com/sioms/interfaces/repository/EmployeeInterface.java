package com.sioms.interfaces.repository;

import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.models.identity.Employee;
import com.sioms.repository.BaseRepo;

import java.util.Optional;
import java.util.UUID;


public interface EmployeeInterface extends BaseRepoInterface<Employee, UUID> {
    Optional<EmployeeResponseDTO> findEmployeeByEmail(String email);
    Optional<EmployeeResponseDTO> findEmployeeByPhoneNumber(String phoneNumber);
}