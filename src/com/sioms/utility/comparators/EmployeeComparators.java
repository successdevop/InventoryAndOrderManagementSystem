package com.sioms.utility.comparators;

import com.sioms.models.identity.Employee;

import java.util.Comparator;


public class EmployeeComparators{
    public static Comparator<Employee> BY_EMAIL =
            Comparator.comparing(Employee::getFirstName,
                    Comparator.nullsLast(Comparator.naturalOrder()));

    public static Comparator<Employee> BY_PHONE_NUMBER =
            Comparator.comparing(Employee::getPhoneNumber);

    public static Comparator<Employee> BY_ROLE =
            Comparator.comparing(Employee::getEmployeeRole);
}