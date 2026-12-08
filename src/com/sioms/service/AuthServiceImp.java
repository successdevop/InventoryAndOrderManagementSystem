package com.sioms.service;

import com.sioms.dto.employee.EmployeeCreateRequestDTO;
import com.sioms.dto.employee.EmployeeResponseDTO;
import com.sioms.dtoMappers.EmployeeMapper;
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
    public EmployeeResponseDTO registerEmployee(EmployeeCreateRequestDTO employeeCreateRequestDTO) throws AppExceptionHandler, IOException {
        Optional<EmployeeResponseDTO> employee = employeeInterface.findEmployeeByEmail(employeeCreateRequestDTO.email());
        if(employee.isPresent()){
            throw new AppExceptionHandler("Employee already exist");
        }

        Optional<EmployeeResponseDTO> employeePhoneNumber = employeeInterface.findEmployeeByPhoneNumber(employeeCreateRequestDTO.phoneNumber());
        if (employeePhoneNumber.isPresent()){
            throw new AppExceptionHandler("Phone Number already taken");
        }

        String hashedPassword = hashPassword(employeeCreateRequestDTO.password());

        Employee newEmployee = EmployeeMapper.toEntity(employeeCreateRequestDTO, generateID(), true,
                new TimestampData(), EmployeeRole.ADMIN, hashedPassword, null);

        employeeInterface.save(newEmployee);

        return EmployeeMapper.toEmployeeResponseDTO(newEmployee);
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