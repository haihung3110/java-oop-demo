package com.example.oop;

import java.util.List;

// Service class: xử lý logic liên quan tới Employee
public class EmployeeService {

    // Polymorphism:
    // List<Employee> có thể chứa FullTimeEmployee, PartTimeEmployee, Intern
    public void printAllEmployees(List<Employee> employees) {
        for (Employee employee : employees) {
            System.out.println("-----------------------------");
            employee.printInfo();
        }
    }

    public double calculateTotalSalary(List<Employee> employees) {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculateSalary();
        }

        return total;
    }

    public double rewardIncome(Employee employee) {
        return employee.rewardIncome();
    }

    public Employee findEmployeeById(List<Employee> employees, int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }
}
