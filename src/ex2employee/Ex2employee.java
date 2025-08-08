/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex2employee;

import java.util.List;

/**
 *
 * @author passb
 */
public class Ex2employee {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        EmployeeDatabaseBean db = new EmployeeDatabaseBean();

        db.addEmployee(new Employee("1", "A", "T1", 25000, "HR"));
        db.addEmployee(new Employee("2", "B", "T2", 35000, "IT"));
        db.addEmployee(new Employee("3", "C", "T3", 30000, "Creative"));

        System.out.println("\nSeacrh:");
        List<Employee> foundEmployees = db.findEmployeeByName("A");
        for (Employee emp : foundEmployees) {
            System.out.println(emp);
        }

        // Remove
        db.removeEmployee("1");
        System.out.println("\nList:");
        for (Employee e : db.getAllEmployees()) {
            System.out.println(e);
        }
    }
}
