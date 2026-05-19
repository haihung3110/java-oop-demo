package com.example.oop;

// Inheritance: Intern kế thừa Employee
public class Intern extends Employee {
    private double allowance;
    private double reward;

    public Intern(int id, String name, String department, double allowance) {
        super(id, name, department);
        this.allowance = allowance;
        this.reward = reward;
    }

    @Override
    public double calculateSalary() {
        return allowance;
    }

    @Override
    public double rewardIncome() { return reward; }

    @Override
    public double getReward() { return reward; }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Role: " + getRole());
        System.out.println("Allowance: $" + allowance);
    }
}
