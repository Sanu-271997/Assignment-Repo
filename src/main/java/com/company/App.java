
package com.company;

import com.company.model.Employee;
import com.company.service.OrganizationBuilder;
import com.company.service.ReportingAnalyzer;
import com.company.service.SalaryAnalyzer;

import java.util.Map;

public class App {

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Please provide path to CSV file.");
            return;
        }

        OrganizationBuilder builder = new OrganizationBuilder();
        Map<Integer, Employee> employees = builder.loadFromFile(args[0]);

        System.out.println("Salary analysis:");
        new SalaryAnalyzer().analyze(employees);

        System.out.println("\nReporting line analysis:");
        new ReportingAnalyzer().analyze(employees);
    }
}
