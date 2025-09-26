package com.example.demo.service;

import com.example.demo.model.Pay;
import com.example.demo.DTO.EarningdetailsDto;
import com.example.demo.DTO.EmployeeResponseDto;
import com.example.demo.DTO.EmployeecreateDto;
import com.example.demo.DTO.PayDto;
import com.example.demo.model.Earningdetails;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee createEmployee(EmployeecreateDto employeedto) {
        Employee employee = new Employee();

        employee.setEmployeeName(employeedto.getEmployeeName());
        employee.setDepartment(employeedto.getDepartment());
        employee.setLocation(employeedto.getLocation());
        employee.setBankName(employeedto.getBankName());
        employee.setBankAcNo(employeedto.getBankAcNo());
        employee.setUanNo(employeedto.getUanNo());

        List<Pay> pays = new ArrayList<>();
        for (PayDto payslip : employeedto.getPayslips()) {
            Pay pay = new Pay();
            pay.setMonth(payslip.getMonth());
            pay.setYear(payslip.getYear());

            EarningdetailsDto earningsDto = payslip.getEarnings();
            if (earningsDto != null) {
                Earningdetails earnings = new Earningdetails();

                earnings.setBasicPay(earningsDto.getBasicPay());
                earnings.setHouseRentAllowance(earningsDto.getHouseRentAllowance());
                earnings.setMealAllowance(earningsDto.getMealAllowance());
                earnings.setNoOfNightShiftUnits(earningsDto.getNoOfNightShiftUnits());
                earnings.setShiftAllowancepershift(earningsDto.getShiftAllowancepershift());
                earnings.setNoOfOvertimeUnits(earningsDto.getNoOfOvertimeUnits());
                earnings.setOvertimeAllowanceperhour(earningsDto.getOvertimeAllowanceperhour());
                earnings.setPfEmployeeCount(earningsDto.getPfEmployeeCount());
                earnings.setEsi(earningsDto.getEsi());

                double shiftAllowance = earnings.getShiftAllowancepershift() * earnings.getNoOfNightShiftUnits();
                double overtimeAllowance = earnings.getOvertimeAllowanceperhour() * earnings.getNoOfOvertimeUnits();
                double grossEarnings = earnings.getBasicPay()
                        + earnings.getHouseRentAllowance()
                        + earnings.getMealAllowance()
                        + shiftAllowance
                        + overtimeAllowance;

                double grossDeduction = earnings.getPfEmployeeCount() + earnings.getEsi();
                double subTotal = grossEarnings - grossDeduction;

                earnings.setShiftAllowance(shiftAllowance);
                earnings.setOvertimeAllowance(overtimeAllowance);

                pay.setEarningdetails(earnings);
                earnings.setPay(pay);

                pay.setGrossearnings(grossEarnings);
                pay.setGrossdeduction(grossDeduction);
                pay.setSubTotal(subTotal);
            }

            pay.setEmployee(employee);
            pays.add(pay);
        }

        employee.setPayslips(pays);
        return employeeRepository.save(employee);
    }
    public EmployeeResponseDto mapToDto(Employee employee) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(employee.getId());
        dto.setEmployeeName(employee.getEmployeeName());
        dto.setDepartment(employee.getDepartment());
        dto.setBankName(employee.getBankName());
        dto.setBankAcNo(employee.getBankAcNo());
        dto.setUanNo(employee.getUanNo());
        dto.setLocation(employee.getLocation());

        List<PayDto> payDtos = new ArrayList<>();
        for (Pay payslip : employee.getPayslips()) {
            PayDto payDto = new PayDto();
            payDto.setId(payslip.getId());
            payDto.setMonth(payslip.getMonth());
            payDto.setYear(payslip.getYear());

            payDto.setGrossearnings(payslip.getGrossearnings());
            payDto.setGrossdeduction(payslip.getGrossdeduction());
            payDto.setSubTotal(payslip.getSubTotal());

            Earningdetails earnings = payslip.getEarningdetails();
            if (earnings != null) {
                EarningdetailsDto earningsDto = new EarningdetailsDto();
                earningsDto.setBasicPay(earnings.getBasicPay());
                earningsDto.setHouseRentAllowance(earnings.getHouseRentAllowance());
                earningsDto.setMealAllowance(earnings.getMealAllowance());
                earningsDto.setNoOfNightShiftUnits(earnings.getNoOfNightShiftUnits());
                earningsDto.setShiftAllowancepershift(earnings.getShiftAllowancepershift());
                earningsDto.setNoOfOvertimeUnits(earnings.getNoOfOvertimeUnits());
                earningsDto.setOvertimeAllowanceperhour(earnings.getOvertimeAllowanceperhour());
                earningsDto.setPfEmployeeCount(earnings.getPfEmployeeCount());
                earningsDto.setEsi(earnings.getEsi());

                earningsDto.setShiftAllowance(earnings.getShiftAllowance());
                earningsDto.setOvertimeAllowance(earnings.getOvertimeAllowance());

                payDto.setEarnings(earningsDto);
            }

            payDtos.add(payDto);
        }

        dto.setPayslips(payDtos);
        return dto;
    }
    
    public Employee addPayslipToEmployee(Long employeeId, PayDto payDto) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Pay newPay = new Pay();
        newPay.setMonth(payDto.getMonth());
        newPay.setYear(payDto.getYear());

        EarningdetailsDto earningsDto = payDto.getEarnings();
        if (earningsDto != null) {
            Earningdetails earnings = new Earningdetails();

            earnings.setBasicPay(earningsDto.getBasicPay());
            earnings.setHouseRentAllowance(earningsDto.getHouseRentAllowance());
            earnings.setMealAllowance(earningsDto.getMealAllowance());
            earnings.setNoOfNightShiftUnits(earningsDto.getNoOfNightShiftUnits());
            earnings.setShiftAllowancepershift(earningsDto.getShiftAllowancepershift());
            earnings.setNoOfOvertimeUnits(earningsDto.getNoOfOvertimeUnits());
            earnings.setOvertimeAllowanceperhour(earningsDto.getOvertimeAllowanceperhour());
            earnings.setPfEmployeeCount(earningsDto.getPfEmployeeCount());
            earnings.setEsi(earningsDto.getEsi());

            double shiftAllowance = earnings.getShiftAllowancepershift() * earnings.getNoOfNightShiftUnits();
            double overtimeAllowance = earnings.getOvertimeAllowanceperhour() * earnings.getNoOfOvertimeUnits();
            double grossEarnings = earnings.getBasicPay()
                    + earnings.getHouseRentAllowance()
                    + earnings.getMealAllowance()
                    + shiftAllowance
                    + overtimeAllowance;
            double grossDeduction = earnings.getPfEmployeeCount() + earnings.getEsi();
            double subTotal = grossEarnings - grossDeduction;

            earnings.setShiftAllowance(shiftAllowance);
            earnings.setOvertimeAllowance(overtimeAllowance);
            newPay.setEarningdetails(earnings);
            earnings.setPay(newPay);

            newPay.setGrossearnings(grossEarnings);
            newPay.setGrossdeduction(grossDeduction);
            newPay.setSubTotal(subTotal);
        }

        newPay.setEmployee(employee);
        employee.getPayslips().add(newPay);
        return employeeRepository.save(employee);
    }
    
    public PayDto getEmployeePayslipByMonth(Long employeeId, String month, int year) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        
        for (Pay payslip : employee.getPayslips()) {
            if (payslip.getMonth().equalsIgnoreCase(month) && payslip.getYear() == year) {
                PayDto payDto = new PayDto();
                payDto.setId(payslip.getId());
                payDto.setMonth(payslip.getMonth());
                payDto.setYear(payslip.getYear());
                payDto.setGrossearnings(payslip.getGrossearnings());
                payDto.setGrossdeduction(payslip.getGrossdeduction());
                payDto.setSubTotal(payslip.getSubTotal());
                
                Earningdetails earnings = payslip.getEarningdetails();
                if (earnings != null) {
                    EarningdetailsDto earningsDto = new EarningdetailsDto();
                    earningsDto.setBasicPay(earnings.getBasicPay());
                    earningsDto.setHouseRentAllowance(earnings.getHouseRentAllowance());
                    earningsDto.setMealAllowance(earnings.getMealAllowance());
                    earningsDto.setNoOfNightShiftUnits(earnings.getNoOfNightShiftUnits());
                    earningsDto.setShiftAllowancepershift(earnings.getShiftAllowancepershift());
                    earningsDto.setNoOfOvertimeUnits(earnings.getNoOfOvertimeUnits());
                    earningsDto.setOvertimeAllowanceperhour(earnings.getOvertimeAllowanceperhour());
                    earningsDto.setPfEmployeeCount(earnings.getPfEmployeeCount());
                    earningsDto.setEsi(earnings.getEsi());
                    earningsDto.setShiftAllowance(earnings.getShiftAllowance());
                    earningsDto.setOvertimeAllowance(earnings.getOvertimeAllowance());
                    
                    payDto.setEarnings(earningsDto);
                }
                return payDto;
            }
        }
        throw new RuntimeException("Payslip not found for month: " + month + " and year: " + year);
    }
    public PayDto updatePayslip(Long employeeId, Long payslipId, PayDto payDto) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Pay payToUpdate = employee.getPayslips().stream()
                .filter(p -> p.getId().equals(payslipId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payslip not found"));


        payToUpdate.setMonth(payDto.getMonth());
        payToUpdate.setYear(payDto.getYear());

        if (payDto.getEarnings() != null) {
            Earningdetails earnings = payToUpdate.getEarningdetails();
            if (earnings == null) {
                earnings = new Earningdetails();
                payToUpdate.setEarningdetails(earnings);
                earnings.setPay(payToUpdate);
            }

            EarningdetailsDto earningsDto = payDto.getEarnings();
            earnings.setBasicPay(earningsDto.getBasicPay());
            earnings.setHouseRentAllowance(earningsDto.getHouseRentAllowance());
            earnings.setMealAllowance(earningsDto.getMealAllowance());
            earnings.setNoOfNightShiftUnits(earningsDto.getNoOfNightShiftUnits());
            earnings.setShiftAllowancepershift(earningsDto.getShiftAllowancepershift());
            earnings.setNoOfOvertimeUnits(earningsDto.getNoOfOvertimeUnits());
            earnings.setOvertimeAllowanceperhour(earningsDto.getOvertimeAllowanceperhour());
            earnings.setPfEmployeeCount(earningsDto.getPfEmployeeCount());
            earnings.setEsi(earningsDto.getEsi());

            double shiftAllowance = earnings.getShiftAllowancepershift() * earnings.getNoOfNightShiftUnits();
            double overtimeAllowance = earnings.getOvertimeAllowanceperhour() * earnings.getNoOfOvertimeUnits();
            double grossEarnings = earnings.getBasicPay() + earnings.getHouseRentAllowance() + 
                                 earnings.getMealAllowance() + shiftAllowance + overtimeAllowance;
            double grossDeduction = earnings.getPfEmployeeCount() + earnings.getEsi();
            
            earnings.setShiftAllowance(shiftAllowance);
            earnings.setOvertimeAllowance(overtimeAllowance);
            payToUpdate.setGrossearnings(grossEarnings);
            payToUpdate.setGrossdeduction(grossDeduction);
            payToUpdate.setSubTotal(grossEarnings - grossDeduction);
        }

        employeeRepository.save(employee);
        return convertPayToDto(payToUpdate);
    }


    private PayDto convertPayToDto(Pay pay) {
        PayDto payDto = new PayDto();
        payDto.setId(pay.getId());
        payDto.setMonth(pay.getMonth());
        payDto.setYear(pay.getYear());
        payDto.setGrossearnings(pay.getGrossearnings());
        payDto.setGrossdeduction(pay.getGrossdeduction());
        payDto.setSubTotal(pay.getSubTotal());
        
        if (pay.getEarningdetails() != null) {
            Earningdetails earnings = pay.getEarningdetails();
            EarningdetailsDto earningsDto = new EarningdetailsDto();

            earningsDto.setBasicPay(earnings.getBasicPay());
            earningsDto.setHouseRentAllowance(earnings.getHouseRentAllowance());
            earningsDto.setMealAllowance(earnings.getMealAllowance());
            earningsDto.setPfEmployeeCount(earnings.getPfEmployeeCount());
            earningsDto.setEsi(earnings.getEsi());
            earningsDto.setShiftAllowancepershift(earnings.getShiftAllowancepershift());
            earningsDto.setOvertimeAllowanceperhour(earnings.getOvertimeAllowanceperhour());
            earningsDto.setNoOfNightShiftUnits(earnings.getNoOfNightShiftUnits());
            earningsDto.setNoOfOvertimeUnits(earnings.getNoOfOvertimeUnits());
            earningsDto.setShiftAllowance(earnings.getShiftAllowance());
            earningsDto.setOvertimeAllowance(earnings.getOvertimeAllowance());

            payDto.setEarnings(earningsDto);
        }

        return payDto;
    }
//    public Employee updateEmployeebyId(Long id, EmployeecreateDto employeedto) {
//        Employee employee = employeeRepository.findById(employeedto.getId())
//            .orElseThrow(() -> new RuntimeException("Employee not found"));
//
//        employee.setEmployeeName(employeedto.getEmployeeName());
//        employee.setDepartment(employeedto.getDepartment());
//        employee.setBankName(employeedto.getBankName());
//        employee.setBankAcNo(employeedto.getBankAcNo());
//        employee.setUanNo(employeedto.getUanNo());
//        employee.setLocation(employeedto.getLocation());
//
//        return employeeRepository.save(employee);
//    }
    public EmployeeResponseDto updateEmployeebyId(Long id, EmployeecreateDto employeedto) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setEmployeeName(employeedto.getEmployeeName());
        employee.setDepartment(employeedto.getDepartment());
        employee.setBankName(employeedto.getBankName());
        employee.setBankAcNo(employeedto.getBankAcNo());
        employee.setUanNo(employeedto.getUanNo());
        employee.setLocation(employeedto.getLocation());
        Employee updated = employeeRepository.save(employee);

        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(updated.getId());
        dto.setEmployeeName(updated.getEmployeeName());
    

        return dto;
    }

    
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    
    public List<EmployeeResponseDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponseDto> employeeDtos = new ArrayList<>();
        
        for (Employee employee : employees) {
            EmployeeResponseDto dto = mapToDto(employee);
            employeeDtos.add(dto);
        }
        
        return employeeDtos;
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}