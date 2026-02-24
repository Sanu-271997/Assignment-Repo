
package com.company.service;

import com.company.model.Employee;

import java.util.Map;

public class ReportingAnalyzer {

    public void analyze(Map<Integer, Employee> employees) {
        for (Employee employee : employees.values()) {
            int depth = countManagers(employee, employees);

            if (depth > 4) {
                System.out.printf("%s has reporting line too long by %d level(s).%n",
                        employee.getFullName(),
                        depth - 4);
            }
        }
    }

    private int countManagers(Employee employee, Map<Integer, Employee> employees) {
        int count = 0;
        Integer managerId = employee.getManagerId();

        while (managerId != null) {
            count++;
            Employee manager = employees.get(managerId);
            managerId = manager != null ? manager.getManagerId() : null;
        }

        return count;
    }
}
