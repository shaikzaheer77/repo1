package com.example.demo.controller;

import com.example.demo.DTO.PayDto;
import com.example.demo.model.Pay;
import com.example.demo.service.PayService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pay")
public class PayController {

    @Autowired
    private PayService payService;

//    @PostMapping
//    public Pay createPayslip(@RequestBody PayDto payDto) {
//        return payService.createPayslip(payDto);
//    }
    @GetMapping("/all")
    public List<Pay> getAllPayslips() {
        return payService.getAllPayslips();
    }



    @DeleteMapping("/{id}")
    public void  deletepayslip(@PathVariable("id") Long id) {
    	payService.deletepayslip(id);
    }
    
    @GetMapping("/employeecode/{employeeCode}")
    public Optional<Pay> getPaybyId(@PathVariable("employeeCode") Long employeeCode) {
    	return payService.findById(employeeCode);
    }
}

//    @GetMapping("/{employeeCode}/payslips/{year}/{month}")
//    public ResponseEntity<Pay> getPaySlipByEmployeeAndMonth(
//    @PathVariable("employeeCode") Long employeeCode,
//    @PathVariable("month") String month,
//    @PathVariable("year") int year) {
//        
//        Optional<Pay> payslip = payService.getPaySlipByEmployeeAndMonth(employeeCode, month, year);
//        return payslip.map(ResponseEntity::ok)
//                      .orElse(ResponseEntity.notFound().build());
//    }
//}
