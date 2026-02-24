
package com.company.service;

import com.company.model.Employee;

import java.util.Map;

public class SalaryAnalyzer {

    public void analyze(Map<Integer, Employee> employees) {
        for (Employee employee : employees.values()) {
            if (employee.getSubordinates().isEmpty()) {
                continue;
            }

            double average = employee.getSubordinates().stream()
                    .mapToDouble(Employee::getSalary)
                    .average()
                    .orElse(0);

            double minAllowed = average * 1.2;
            double maxAllowed = average * 1.5;

            if (employee.getSalary() < minAllowed) {
                System.out.printf("%s earns %.2f less than required.%n",
                        employee.getFullName(),
                        minAllowed - employee.getSalary());
            } else if (employee.getSalary() > maxAllowed) {
                System.out.printf("%s earns %.2f more than allowed.%n",
                        employee.getFullName(),
                        employee.getSalary() - maxAllowed);
            }
        }
    }
}
