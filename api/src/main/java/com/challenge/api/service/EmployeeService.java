package com.challenge.api.service;

import com.challenge.api.exception.EmployeeNotFoundException;
import com.challenge.api.model.Employee;
import com.challenge.api.model.MockEmployee;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

/**
 * Service layer for managing Employee instances.
 */
@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        // Pre-populate some mock employees
        employees.add(new MockEmployee("James", "Holden", "Manager", 120000, 30));
        employees.add(new MockEmployee("Naomi", "Nagata", "Engineer", 100000, 29));
        employees.add(new MockEmployee("Amos", "Burton", "Mechanic", 90000, 35));
        employees.add(new MockEmployee("Alex", "Kamal", "Pilot", 950000, 40));
    }

    /**
     * Return all employees.
     *
     * @return list of Employee
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Return a single employee by UUID.
     *
     * @param uuid Employee UUID
     * @return Employee if found
     * @throws IllegalArgumentException if no employee exists with the given UUID
     */
    public Employee getEmployeeByUuid(UUID uuid) {
        return employees.stream()
                .filter(e -> e.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with UUID: " + uuid));
    }

    /**
     * Create a new employee and add it to the list.
     *
     * @param firstName first name
     * @param lastName last name
     * @param jobTitle job title
     * @param salary salary
     * @param age age
     * @return newly created Employee
     */
    public Employee createEmployee(String firstName, String lastName, String jobTitle, Integer salary, Integer age) {
        MockEmployee employee = new MockEmployee(firstName, lastName, jobTitle, salary, age);
        employees.add(employee);
        return employee;
    }
}
