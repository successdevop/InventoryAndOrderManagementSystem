package com.sioms.dtoMappers;

import com.sioms.dto.employee.EmployeeCreateRequestDTO;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.enums.EmployeeRole;
import com.sioms.models.baseModels.TimestampData;
import com.sioms.models.identity.Employee;

import java.time.LocalDateTime;
import java.util.UUID;


public class EmployeeMapper{

    public static EmployeeResponseDTO toEmployeeResponseDTO(Employee employee){
        if (employee == null) return null;

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getAddress(),
                employee.getTimestampData(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmployeeRole(),
                employee.getLastLoginAt()
        );
    }

    public static Employee toEntity(EmployeeCreateRequestDTO employeeCreateRequestDTO, UUID id, boolean isActive,
                                    TimestampData timestampData, EmployeeRole role, String hashedPassword, LocalDateTime lastLoginAt){
        if (employeeCreateRequestDTO == null) return null;

        return new Employee(
                id,
                employeeCreateRequestDTO.email(),
                employeeCreateRequestDTO.phoneNumber(),
                isActive,
                employeeCreateRequestDTO.address(),
                timestampData,
                employeeCreateRequestDTO.firstName(),
                employeeCreateRequestDTO.lastName(),
                role,
                hashedPassword,
                lastLoginAt
        );
    }
}