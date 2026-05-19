package baitap.oop;

public class Employee {
    private int id;
    private String name;
    private int age;
    private Department department;

    public Employee(int id, String name, int age, Department department) {
        this.id = id;
        setName(name);
        setAge(age);
        setDepartment(department);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Department department() {
        return department;
    }

    public void setName(String name) {
        if (name == null) {
            System.out.println("Invalid name. Name cannot be empty");
            return;
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 18 || age > 100) {
            System.out.println("Invalid age. Age must be between 18 and 100");
            return;
        }
        this.age = age;
    }

    public void setDepartment(Department department) {
        if (department == null) {
            System.out.println("Invalid department. Department cannot be null");
            return;
        }
        this.department = department;
    }

    public void printInfo() {
        System.out.println(
                "Employee ID: " + id
                        + ", Name: " + name
                        + ", Age: " + age
                        + ", ID Department: " + department.getId()
                        + ", Department: " + department.getName()
        );
    }
}
