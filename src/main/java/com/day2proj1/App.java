package com.day2proj1;

import java.util.ArrayList;
import java.util.List;

import com.day2proj1.interfaces.Taxable;
import com.day2proj1.models.Employee;
import com.day2proj1.models.FullTimeEmployee;
import com.day2proj1.models.PartTimeEmployee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        List<Taxable> employees=new ArrayList<>();
        employees.add(new FullTimeEmployee("Alice",50000));
        employees.add(new FullTimeEmployee("Bod",60000));
        employees.add(new FullTimeEmployee("David",55000));
        employees.add(new FullTimeEmployee("Eve",40000));
        employees.add(new FullTimeEmployee("Charlie",45000));
        

        employees.add(new PartTimeEmployee("Swathi",23,11));
        employees.add(new PartTimeEmployee("Rama",13,16));
        employees.add(new PartTimeEmployee("Sindhu",24,18));
        employees.add(new PartTimeEmployee("Subbu",16,26));
        employees.add(new PartTimeEmployee("Lakshmanan",26,23));

        for(Taxable emp:employees){
            System.out.println("Employee:"+((Employee)emp).getName());
            System.out.println("Tax Amount: $"+emp.calculateTax());
            System.out.println("**************************");
        }
    }
}
