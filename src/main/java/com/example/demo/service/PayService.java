package com.example.demo.service;

import com.example.demo.model.Pay;
import com.example.demo.repository.EarningdetailsRepository;
import com.example.demo.repository.PayRepository;



import com.example.demo.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PayService {

    @Autowired
    private PayRepository payRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EarningdetailsRepository earningdetailsRepository;

//    @Transactional
//    public Pay createPay(PayDto payDto) {
// 
//        Employee employee = employeeRepository.findByEmployeeCode(payDto.getEmployeeCode())
//                .orElseThrow(() -> new RuntimeException("Employee not found"));
//
//      
//        Pay pay = new Pay();
//        pay.setEmployee(employee);
//        pay.setMonth(payDto.getMonth());
//        pay.setYear(payDto.getYear());
//        pay.setEmployeeName(employee.getName());
//        pay.setDepartment(employee.getDepartment());
//        pay.setBankName(employee.getBankName());
//        pay.setBankAcNo(employee.getBankAcNo());
//        pay.setUanNo(employee.getUanNo());
//        pay.setLocation(employee.getLocation());
//
//        EarningdetailsDto earningdetailsDto = payDto.getEarnings();
//        Earningdetails earningdetails = new Earningdetails();
//        earningdetails.setBasicPay(earningdetailsDto.getBasicPay());
//        earningdetails.setHouseRentAllowance(earningdetailsDto.getHouseRentAllowance());
//        earningdetails.setMealAllowance(earningdetailsDto.getMealAllowance());
//        earningdetails.setPfEmployeeCount(earningdetailsDto.getPfEmployeeCount());
//        earningdetails.setEsi(earningdetailsDto.getEsi());
//        earningdetails.setShiftAllowance(earningdetailsDto.getShiftAllowance());
//        earningdetails.setOvertimeAllowance(earningdetailsDto.getOvertimeAllowance());
//        earningdetails.setNoOfNightShiftUnits(earningdetailsDto.getNoOfNightShiftUnits());
//        earningdetails.setNoOfOvertimeUnits(earningdetailsDto.getNoOfOvertimeUnits());
//
// 
//        double totalShift = earningdetails.getShiftAllowance() * earningdetails.getNoOfNightShiftUnits();
//        double totalOvertime = earningdetails.getOvertimeAllowance() * earningdetails.getNoOfOvertimeUnits();
//
//        double grossEarnings = earningdetails.getBasicPay() + earningdetails.getHouseRentAllowance()
//                + earningdetails.getMealAllowance() + totalShift + totalOvertime;
//        double grossDeduction = earningdetails.getPfEmployeeCount() + earningdetails.getEsi();
//        double subTotal = grossEarnings - grossDeduction;
//
//        pay.setGrossearnings(grossEarnings);
//        pay.setGrossdeduction(grossDeduction);
//        pay.setSubTotal(subTotal);
//        pay = payRepository.save(pay);
//
//
//        earningdetails.setPay(pay);
//        earningdetailsRepository.save(earningdetails);
//
//   
//        pay.setEarningdetails(earningdetails);
//
//        return payRepository.save(pay);
//    }

    public List<Pay> getAllPayslips() {
        return payRepository.findAll();
    }

    public void deletepayslip(Long id) {
    	payRepository.deleteById(id);
    }
    
    public Optional<Pay> findById(Long employeeCode)  {
        return payRepository.findById(employeeCode);
    }
//    public Optional<Pay> getPaySlipByEmployeeAndMonth(Long employeeCode, String month, int year) {
//        return payRepository.findByEmployee_EmployeeCodeAndMonthAndYear(employeeCode, month, year);
//    }
   

}


