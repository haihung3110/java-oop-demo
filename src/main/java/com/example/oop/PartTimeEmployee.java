package com.example.oop;

// Inheritance: PartTimeEmployee kế thừa Employee
public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int workingHours;
    private double reward;

    public PartTimeEmployee(
            int id,
            String name,
            String department,
            double hourlyRate,
            int workingHours,
            double reward
    ) {
        super(id, name, department);
        this.hourlyRate = hourlyRate;
        this.workingHours = workingHours;
        this.reward = reward;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * workingHours;
    }

    @Override
    public double rewardIncome() {
        return reward;
    }

    @Override
    public double getReward() {
        return reward;
    }

    @Override
    public String getRole() {
        return "Part-time Employee";
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Role: " + getRole());
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Total Salary: $" + calculateSalary());
    }
}
