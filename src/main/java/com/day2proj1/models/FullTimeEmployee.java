package com.day2proj1.models;

import com.day2proj1.interfaces.Taxable;

public class FullTimeEmployee extends Employee implements Taxable{
    private double salary;

    public FullTimeEmployee(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    public Double calculateSalary(){
        return salary;
    }
    @Override
    public double calculateTax(){
        return salary*0.1;
    }
}
