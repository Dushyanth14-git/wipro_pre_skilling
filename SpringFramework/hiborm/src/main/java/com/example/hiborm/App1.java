package com.example.hiborm;

import com.example.hiborm.model.Employee;
import com.example.hiborm.util.HibernateUtil;
import java.util.List;

public class App1 {
    public static void main(String[] args) {

        System.out.println("--- Starting Native SQL Operations ---");
        NativeSqlOperations nativeOps = new NativeSqlOperations();
        
        // Native SQL CRUD Operations
        Employee emp1 = new Employee("Alex", "alex@example.com");
        nativeOps.createEmployee(emp1);
        
        System.out.println("Reading employee with ID: " + emp1.getId() + " from native SQL: " + nativeOps.readEmployeeById(emp1.getId()));

        List<Employee> nativeEmpList = nativeOps.readAllEmployees();
        System.out.println("All employees using Native SQL: " + nativeEmpList);

        emp1.setName("Alexander");
        nativeOps.updateEmployee(emp1);

        nativeOps.deleteEmployee(emp1.getId());
        
        System.out.println("\n--- Starting HQL Operations ---");
        HqlOperations hqlOps = new HqlOperations();

        // HQL CRUD Operations
        Employee emp2 = new Employee("Beth", "beth@example.com");
        hqlOps.createEmployee(emp2);

        System.out.println("Reading employee with ID: " + emp2.getId() + " from HQL: " + hqlOps.readEmployeeById(emp2.getId()));

        List<Employee> hqlEmpList = hqlOps.readAllEmployees();
        System.out.println("All employees using HQL: " + hqlEmpList);

        emp2.setName("Bethany");
        hqlOps.updateEmployee(emp2);

        hqlOps.deleteEmployee(emp2.getId());

        // Close the SessionFactory
        HibernateUtil.close();
    }
}