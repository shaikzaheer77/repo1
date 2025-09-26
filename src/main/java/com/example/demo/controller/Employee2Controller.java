package com.example.demo.controller;

import com.example.demo.model.Employee2;
import com.example.demo.service.Employee2Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees2")
public class Employee2Controller {

	@Autowired
	private Employee2Service employee2Service;

	 @PostMapping("/post")
	 public Employee2 createEmployee(@RequestBody Employee2 employee) {
		 return employee2Service.saveEmployee(employee);
	 }    
    
    @GetMapping
    public List<Employee2> getAllEmployees() {
        return employee2Service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Optional<Employee2> getEmployeeById(@PathVariable("id") Long id) {
        return employee2Service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee2 updateEmployee(@PathVariable("id") Long id, @RequestBody Employee2 employee) {
        return employee2Service.updateEmployee(id, employee);
    }                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable("id") Long id) {
        employee2Service.deleteEmployee(id);
    }

    @GetMapping("/department/{department}")
    public List<Employee2> getByDepartment(@PathVariable("department") String department) {
        return employee2Service.getEmployeesByDepartment(department);
    }

   @GetMapping("/salary")
   public List<Employee2> getEmployeesWithSalaryGreaterThan(@RequestParam("value") Double salaryGreaterThan) {
       return employee2Service.getEmployeesWithHighSalary(salaryGreaterThan);
    }

    @GetMapping("/lowersalary")
    public List<Employee2> getEmployeesWithSalaryLowewthan(@RequestParam("value") Double SalaryLowewthan) {
        return employee2Service.getEmployeesWithLowestSalary(SalaryLowewthan);
    }

    @GetMapping("/searchName/{keyword}")
    public List<Employee2> searchByName(@PathVariable("keyword") String keyword) {
        return employee2Service.searchEmployeesByName(keyword);
    }


    @GetMapping("/locationNative/{location}")
    public List<Employee2> getByLocationNative(@PathVariable("location") String location) {
        return employee2Service.getEmployeesByLocationNative(location);
    }
    
    @GetMapping("/searchemail/{keyword}")
    public List<Employee2> searchByEmail(@PathVariable("keyword") String keyword) {
        return employee2Service.searchEmployeesByEmail(keyword);
    }
    
    @GetMapping("/countbydepartment")
    public String countByDept(@RequestParam("dept") String dept) {
        long count =  employee2Service.countByDepartment(dept);
        return "Total Employees : " + count;
    }
    
    @GetMapping("/salary/max-salary")
    public String  getHighestSalaryEmployee() {
        Employee2 emp1 =  employee2Service.findHighestSalaryEmployee();
        return "*****Employee with Highest Salary***** \n"+ "Employee Name : " + emp1.getName() +"\n" + "Salary:"+ emp1.getSalary() +"\n"+ "Department:" + emp1.getDepartment();
        
    }

    @GetMapping("/salary/min-salary")
    public String findLowestSalaryEmployee() {
	Employee2 emp1 = employee2Service.findLowestSalaryEmployee();
	return "*****Employee with Lowest Salary*****\n"+ "Employee Name"+ emp1.getName() +"\n"+"Salary : "+ emp1.getSalary()+"\n"+ "Department :" + emp1.getDepartment();
}
    
    
    @GetMapping("/salary/average")
    public String getAverageSalary(@RequestParam("dept") String dept) {
        Double avgSalary = employee2Service.getAverageSalary(dept);
        return "Average Salary in " + dept +"\n"+ " Department: " + avgSalary;
    }

    @GetMapping("salary/average-salary")
    
    public String getAverageSalary() {
       Double average =  employee2Service.findAverageSalary();
       return "Average Salary \n" + average;
    }
    

    @GetMapping("/sort-salary-desc")
    public List<Employee2> sortSalaryDesc() {
        return employee2Service.findAllSortedBySalaryDesc();
    }

    @GetMapping("/salary-range")
    public List<Employee2> getSalaryInRange(@RequestParam("min") Double min, @RequestParam("max") Double max) {
        return employee2Service.findEmployeesInSalaryRange(min, max);
    }
}