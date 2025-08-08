/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex2employee;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author passb
 */
public class EmployeeDatabaseBean {
    private final List<Employee> employeeList;

    public EmployeeDatabaseBean() {
        employeeList = new ArrayList<>();
    }

 
    public void addEmployee(Employee emp) {
        employeeList.add(emp);
    }

  
   public boolean removeEmployee(String id) {
    for (int i = 0; i < employeeList.size(); i++) {
        if (employeeList.get(i).getId().equals(id)) {
            employeeList.remove(i);
            return true;  
        }
    }
    return false; 
    }
   
    public List<Employee> findEmployeeByName(String name) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employeeList) {
            if (emp.getName().equalsIgnoreCase(name)) {
                result.add(emp);
            }
        }
        return result;
    }

   
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeList); 
    }
}