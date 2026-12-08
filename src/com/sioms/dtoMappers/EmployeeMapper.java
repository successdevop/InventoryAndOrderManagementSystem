package com.sioms.dtoMappers;

import com.sioms.dto.employee.EmployeeCreateRequestDTO;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.models.identity.Employee;

public class EmployeeMapper{
    public static EmployeeCreateRequestDTO toEmployeeCreateRequestDto(Employee employee){
        if(employee == null){
            return null;
        }

        return new EmployeeCreateRequestDTO(
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getAddress(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getPasswordHash()
        );
    }

    public static EmployeeResponseDTO toEmployeeResponseDTO(Employee employee){
        if (employee == null){
            return null;
        }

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
}