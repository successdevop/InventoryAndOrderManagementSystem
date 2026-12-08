package com.sioms.repository;

import com.sioms.data.DatabaseTables;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.dtoMappers.EmployeeMapper;
import com.sioms.interfaces.repository.EmployeeInterface;
import com.sioms.models.identity.Employee;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;


public class EmployeeRepository extends BaseRepo<Employee, UUID> implements EmployeeInterface {
    private final ConcurrentHashMap<UUID, Employee> storage = new DatabaseTables<UUID, Employee>().getStorage();

    public EmployeeRepository(Function<Employee, UUID> idExtractor, ConcurrentHashMap<UUID, Employee> storage) {
        super(idExtractor, storage);
    }

    @Override
    public Optional<EmployeeResponseDTO> findEmployeeByEmail(String email) {
        if(email == null || email.isBlank() || storage.isEmpty())
            return Optional.empty();

        return storage.values()
                .stream()
                .filter(emp -> email.equals(emp.getEmail()))
                .findFirst()
                .map(EmployeeMapper::toEmployeeResponseDTO);
    }

    @Override
    public Optional<EmployeeResponseDTO> findEmployeeByPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || storage.isEmpty())
            return Optional.empty();

        return storage.values()
                .stream()
                .filter(emp -> phoneNumber.equals(emp.getPhoneNumber()))
                .findFirst()
                .map(EmployeeMapper::toEmployeeResponseDTO);
    }
}