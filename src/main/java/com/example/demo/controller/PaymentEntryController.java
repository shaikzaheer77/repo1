//package com.example.demo.controller;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.demo.DTO.PaymentEntryDTO;
//import com.example.demo.model.PaymentEntry;
//import com.example.demo.service.PaymentEntryService;
//
//
//@RestController
//@RequestMapping("/paymententry")
//public class PaymentEntryController {
//
//
//    @Autowired
//    private PaymentEntryService paymententryservice;
//
//    // ADD PaymentEntry
//    @PostMapping("/post")
//    public PaymentEntryDTO createPaymentEntry(@RequestBody PaymentEntry paymententry) {
//        return paymententryservice.createPaymentEntry(paymententry);
//    }
//
//    // GET PaymentEntry BY ID
//    @GetMapping("/getbyId/{id}")
//    public PaymentEntryDTO getPaymentEntryById(@PathVariable("id") Long id) {
//        return paymententryservice.getPaymentEntrybyId(id)
//                .orElseThrow(() -> new RuntimeException("PaymentEntry not found with ID: " + id));
//    }
//
//    // GET ALL PaymentEntries
//    @GetMapping("/all")
//    public List<PaymentEntryDTO> getAllPaymentEntries() {
//        return paymententryservice.getallPaymentEntry();
//    }
//
//    // DELETE PaymentEntry BY ID
//    @DeleteMapping("/deletebyId/{id}")
//    public void deleteById(@PathVariable("id") Long id) {
//        paymententryservice.deletePaymentEntrybyId(id);
//    }
//
//    // UPDATE PaymentEntry BY ID
//    @PutMapping("/update/{id}")
//    public PaymentEntryDTO updatePaymentEntry(@RequestBody PaymentEntry paymententry, @PathVariable("id") Long id) {
//        return paymententryservice.updatePaymentEntry(paymententry, id);
//    }
//}
