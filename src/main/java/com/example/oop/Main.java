package com.example.oop;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Object: tạo object từ các class cụ thể
        Employee fullTimeEmployee = new FullTimeEmployee(
                1,
                "Hung Phan",
                "QA Automation",
                2500,
                500,
                200

        );

        Employee partTimeEmployee = new PartTimeEmployee(
                2,
                "An Nguyen",
                "Backend",
                20,
                80,
                200
        );

        Employee intern = new Intern(
                3,
                "Linh Tran",
                "Mobile",
                600
        );

        Employee contract = new PartTimeEmployee(
                4,
                "Hung Phan",
                "QA",
                30,
                4,
                100
        );

        List<Employee> employees = new ArrayList<>();
        employees.add(fullTimeEmployee);
        employees.add(partTimeEmployee);
        employees.add(intern);

        EmployeeService employeeService = new EmployeeService();

        System.out.println("JAVA OOP DEMO");
        employeeService.printAllEmployees(employees);
        employeeService.findEmployeeById(employees, 1);

        System.out.println("=============================");
        double totalSalary = employeeService.calculateTotalSalary(employees);
        System.out.println("Total company salary: $" + totalSalary);

        System.out.println("=============================");
        double rewardIncome = employeeService.rewardIncome(contract);
        System.out.println("Reward cua nguoi hop dong: " + rewardIncome);

        System.out.println("=============================");
        Employee foundEmployee = employeeService.findEmployeeById(employees, 2);

        if (foundEmployee != null) {
            System.out.println("Found employee:");
            foundEmployee.printInfo();
        } else {
            System.out.println("Employee not found");
        }
    }
}
