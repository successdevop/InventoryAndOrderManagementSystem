package com.sioms.repository;

import com.sioms.data.DatabaseTables;
import com.sioms.interfaces.EmployeeInterface;
import com.sioms.models.identity.Employee;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;


public class EmployeeRepository extends BaseRepo<Employee, UUID> implements EmployeeInterface {
    private final ConcurrentHashMap<UUID, Employee> storage = new DatabaseTables<UUID, Employee>().getStorage();

    public EmployeeRepository(Function<Employee, UUID> idExtractor, ConcurrentHashMap<UUID, Employee> storage) {
        super(idExtractor, storage);
    }

    @Override
    public Optional<Employee> findEmployeeByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public Optional<Employee> findEmployeeByPhoneNumber(String email) {
        return Optional.empty();
    }
}