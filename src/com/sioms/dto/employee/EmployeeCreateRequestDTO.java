package com.sioms.dto.employee;


public record EmployeeCreateRequestDTO(String email, String phoneNumber, String address, String firstName,
                                       String lastName, String passwordHash){}
