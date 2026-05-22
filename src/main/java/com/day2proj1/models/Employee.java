package com.day2proj1.models;

public abstract class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    
    public abstract Double calculateSalary();

}
