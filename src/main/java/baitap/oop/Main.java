package baitap.oop;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Department info
        Department dev = new Department(1, "Dev");
        Department qa = new Department(2, "");
        dev.printInfo();
        qa.printInfo();

        // Employee
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Hung", 18, qa));
        System.out.println("Employee List");
        printEmployees(employees);
    }

    public static void printEmployees(ArrayList<Employee> employees) {
        for (Employee employee: employees) {
            employee.printInfo();
        }
    }
}
