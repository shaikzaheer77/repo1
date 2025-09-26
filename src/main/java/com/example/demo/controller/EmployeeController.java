package com.example.demo.controller;

import com.example.demo.DTO.EmployeeResponseDto;
import com.example.demo.DTO.EmployeecreateDto;
import com.example.demo.DTO.PayDto;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    public EmployeeResponseDto createEmployee(@RequestBody EmployeecreateDto employeeCreateDto) {
        Employee employee = employeeService.createEmployee(employeeCreateDto);
        return employeeService.mapToDto(employee);
    }


    @PostMapping("/{employeeId}/payslips")
    public Employee addPayslip(@PathVariable("employeeId") Long employeeId, @RequestBody PayDto payDto) {
        return employeeService.addPayslipToEmployee(employeeId, payDto);
    }
  
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable("id") Long id) {
        employeeService.deleteEmployee(id);
    }

    @GetMapping
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    
    @GetMapping("/{employeeId}/payslips/{month}/{year}")
    public PayDto getEmployeePayslipByMonth(
            @PathVariable("employeeId") Long employeeId,
            @PathVariable("month") String month,
            @PathVariable("year") int year) {
        return employeeService.getEmployeePayslipByMonth(employeeId, month, year);
    }
  
    @PutMapping("/{employeeId}/payslips/{payslipId}")
    public PayDto updatePayslip(
            @PathVariable("employeeId") Long employeeId,  // Add parameter name
            @PathVariable("payslipId") Long payslipId,   // Add parameter name
            @RequestBody PayDto payDto) {
        return employeeService.updatePayslip(employeeId, payslipId, payDto);
    }

    @PutMapping("/update/{id}")
    public EmployeeResponseDto updateEmployee(@PathVariable("id") Long id, @RequestBody EmployeecreateDto employeedto) {
        return employeeService.updateEmployeebyId(id, employeedto);
    }

    
    @GetMapping("/{id}")
    public EmployeeResponseDto getEmployeeById(@PathVariable("id") Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return employeeService.mapToDto(employee);
    }

}
