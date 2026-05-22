package com.day2proj1.models;

import com.day2proj1.interfaces.Taxable;

public class PartTimeEmployee extends Employee implements Taxable{
    private double hoursWorked;
    private double hourlyRate;
    public PartTimeEmployee(String name, double hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public Double calculateSalary(){
        return hoursWorked*hourlyRate;
    }
    @Override
    public double calculateTax(){
        return calculateSalary()*0.05;
    }

}
