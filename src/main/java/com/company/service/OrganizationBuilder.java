
package com.company.service;

import com.company.model.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class OrganizationBuilder {

    public Map<Integer, Employee> loadFromFile(String filePath) throws IOException {
        Map<Integer, Employee> employees = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String firstName = parts[1];
                String lastName = parts[2];
                double salary = Double.parseDouble(parts[3]);
                Integer managerId = parts.length > 4 && !parts[4].isBlank()
                        ? Integer.parseInt(parts[4])
                        : null;

                Employee employee = new Employee(id, firstName, lastName, salary, managerId);
                employees.put(id, employee);
            }
        }

        for (Employee employee : employees.values()) {
            if (employee.getManagerId() != null) {
                Employee manager = employees.get(employee.getManagerId());
                if (manager != null) {
                    manager.addSubordinate(employee);
                }
            }
        }

        return employees;
    }
}
