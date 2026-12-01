package com.sioms;


import com.sioms.enums.EmployeeRole;
import com.sioms.models.baseModels.TimestampData;
import com.sioms.models.identity.Employee;

import java.io.*;
import java.time.LocalDateTime;
import java.util.UUID;

public class Main{
    public static void main(String[] args) {
//        UUID id = UUID.randomUUID();
//        String email = "successraphael28@gmail.com";
//        String phoneNo = "08139111114";
//        boolean isActive = true;
//        String address = "2 coker street, Ikorodu Lagos state, Nigeria";
//        String firstName = "Success";
//        String lastName = "Raphael";
//        EmployeeRole employeeRole = EmployeeRole.ADMIN;
//        String passwordHash = "123@/.com";
//        TimestampData timestampData = new TimestampData();
//
////        System.out.println(id);
////        System.out.println(address);
////        System.out.println(timestampData);
////        System.out.println(employeeRole);
//
//        Employee employee = new Employee(
//                id, email, phoneNo, isActive, address, timestampData, firstName, lastName, employeeRole,
//                passwordHash, null
//        );
////        System.out.println(employee);
//
//        try(FileOutputStream fileOutputStream = new FileOutputStream("employee.ser");
//        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)){
//            objectOutputStream.writeObject(employee);
//            System.out.println("Employee serialized successfully");
//        }catch (IOException ex){
//            ex.printStackTrace();
//        }

//        try(FileInputStream fileInputStream = new FileInputStream("employee.ser");
//        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)){
//            Employee employee = (Employee) objectInputStream.readObject();
//            System.out.println(employee);
//            UUID id = employee.getId();
//            String address = employee.getAddress();
//            LocalDateTime timestampData = employee.getTimestampData().getCreatedAt();
//            EmployeeRole role = employee.getEmployeeRole();
//            System.out.println(id+", "+address+", "+timestampData+", "+role);
//        }catch(IOException | ClassNotFoundException e){
//            e.printStackTrace();
//        }

        String currentDirectory = System.getProperty("user.dir");
        System.out.println(currentDirectory);
    }
}