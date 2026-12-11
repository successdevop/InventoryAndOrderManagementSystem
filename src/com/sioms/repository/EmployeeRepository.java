package com.sioms.repository;

import com.sioms.data.DatabaseEngine;
import com.sioms.data.DatabaseTable;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.dtoMappers.EmployeeMapper;
import com.sioms.interfaces.repository.EmployeeInterface;
import com.sioms.models.identity.Employee;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;


public class EmployeeRepository extends BaseRepo<Employee, UUID> implements EmployeeInterface {

    protected EmployeeRepository(Function<Employee, UUID> idExtractor) {
        super(idExtractor);
    }

    @Override
    public Optional<EmployeeResponseDTO> findEmployeeByEmail(String email) {

        if(email == null || email.isBlank() || super.getStorage().isEmpty())
            return Optional.empty();

        return super.getStorage().values()
                .stream()
                .filter(emp -> email.equals(emp.getEmail()))
                .findFirst()
                .map(EmployeeMapper::toEmployeeResponseDTO);
    }

    @Override
    public Optional<EmployeeResponseDTO> findEmployeeByPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || super.getStorage().isEmpty())
            return Optional.empty();

        return super.getStorage().values()
                .stream()
                .filter(emp -> phoneNumber.equals(emp.getPhoneNumber()))
                .findFirst()
                .map(EmployeeMapper::toEmployeeResponseDTO);
    }
}