package com.example.oop;

// Inheritance: FullTimeEmployee kế thừa Employee
public class FullTimeEmployee extends Employee {
    private double monthlySalary;
    private double bonus;
    private double reward;

    public FullTimeEmployee(
            int id,
            String name,
            String department,
            double monthlySalary,
            double bonus,
            double reward
    ) {
        super(id, name, department);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
        this.reward = reward;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary + bonus;
    }

    @Override
    public double rewardIncome() {return reward;}

    @Override
    public double getReward() {
        return reward;
    }

    @Override
    public String getRole() {
        return "Full-time Employee";
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Role: " + getRole());
        System.out.println("Monthly Salary: $" + monthlySalary);
        System.out.println("Bonus: $" + bonus);
        System.out.println("Total Salary: $" + calculateSalary());
    }
}
