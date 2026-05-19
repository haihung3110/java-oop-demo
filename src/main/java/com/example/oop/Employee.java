package com.example.oop;

// Abstract class: class cha, không tạo object trực tiếp từ class này
public abstract class Employee implements Payable {
    // Encapsulation: fields để private
    private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getter / Setter để kiểm soát truy cập dữ liệu
    public int getId() {
        return id;
    }

    // Method thường
    public void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    public abstract double getReward();

    // Abstract method: class con bắt buộc phải override
    public abstract String getRole();
}
