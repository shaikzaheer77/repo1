package com.example.demo.service;

import com.example.demo.model.Employee2;
import com.example.demo.repository.Employee2Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Employee2Service {

    @Autowired
    private Employee2Repository employee2Repository;

    public Employee2 saveEmployee(Employee2 employee) {
        return employee2Repository.save(employee);
    }

    public List<Employee2> getAllEmployees() {
        return employee2Repository.findAll();
    }

    public Optional<Employee2> getEmployeeById(Long id) {
        return employee2Repository.findById(id);
    }

    public void deleteEmployee(Long id) {
        employee2Repository.deleteById(id);
    }


    public Employee2 updateEmployee(Long id, Employee2 updatedEmployee) {
        Employee2 employee = employee2Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(updatedEmployee.getName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setSalary(updatedEmployee.getSalary());
        employee.setLocation(updatedEmployee.getLocation());

        return employee2Repository.save(employee);
    }


    public List<Employee2> getEmployeesByDepartment(String department) {
        return employee2Repository.findByDepartment(department);
    }

    public List<Employee2> getEmployeesWithHighSalary(Double salary) {
        return employee2Repository.findHighSalary(salary);
    }
    
    public List<Employee2> getEmployeesWithLowestSalary(Double salary) {
        return employee2Repository.findlowestsalary(salary);
    }

    public List<Employee2> searchEmployeesByName(String keyword) {
        return employee2Repository.searchByName(keyword);
    }

    public List<Employee2> getEmployeesByLocationNative(String location) {
        return employee2Repository.findByLocationNative(location);
    }

    public List<Employee2> searchEmployeesByEmail(String keyword) {
        return employee2Repository.searchByEmail(keyword);
    }
    
    public long countByDepartment(String dept) {
        return employee2Repository.countByDepartment(dept);
    }
    
    public Employee2 findHighestSalaryEmployee() {
        return employee2Repository.findHighestSalaryEmployee();
    }
    
    public Employee2 findLowestSalaryEmployee() {
        return employee2Repository.findLowestSalaryEmployee();
    }
    
    public Double getAverageSalary(String department) {
        return employee2Repository.findAverageSalary(department);
    }

    
    public Double findAverageSalary() {
        return employee2Repository.findAverageSalary();
    }

    public List<Employee2> findAllSortedBySalaryDesc() {
        return employee2Repository.findAllSortedBySalaryDesc();
    }
    
    public List<Employee2> findEmployeesInSalaryRange(Double min, Double max) {
        return employee2Repository.findEmployeesInSalaryRange(min, max);
    }
}
