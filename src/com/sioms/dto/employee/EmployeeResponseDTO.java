package com.sioms.dto.employee;

import com.sioms.enums.EmployeeRole;
import com.sioms.models.baseModels.TimestampData;

import java.time.LocalDateTime;
import java.util.UUID;


public record EmployeeResponseDTO(UUID id, String email, String phoneNumber, String address, TimestampData timestampData,
                                  String firstName, String lastName, EmployeeRole employeeRole, LocalDateTime lastLoginAt){}