package com.pluralsight;

public class Employee {
    // 1. Private data members (attributes)
    private int employeeId;
    private String name;
    private double hoursWorked;
    private double payRate;

    // 2. Parameterized constructor
    public Employee(int employeeId, String name, double hoursWorked, double payRate) {
        this.employeeId = employeeId;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    }

    // 3. Getter for employeeId
    public int getEmployeeId() {
        return employeeId;
    }

    // 4. Getters and Setters for other attributes
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }

    // 5. getGrossPay() - calculates gross pay
    public double getGrossPay() {
        return hoursWorked * payRate;
    }
}
