package org.example;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Employee {
    private int employeeID;
    private String name;
    private int hoursWorked;
    private double payRate;


    public Employee(int employeeID, String name, int hoursWorked, double payRate) {
        this.employeeID = employeeID;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;

    }

    public int getEmployeeID() {
        return employeeID;
    }

    public String getName() {
        return name;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }
    public double getPayRate(){
        return payRate;
    }
    public double getGrossPay(){
        return hoursWorked * payRate;
    }
}


