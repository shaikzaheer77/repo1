package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.PurchaseOrderDTO;
import com.example.demo.service.PurchaseOrderService;

@RestController
@RequestMapping("/purchaseorders")
@CrossOrigin(origins = "http://localhost:3000")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @PostMapping("/post")
    public PurchaseOrderDTO create(@RequestBody PurchaseOrderDTO dto) {
        return purchaseOrderService.create(dto);
    }

    @GetMapping
    public List<PurchaseOrderDTO> getAll() {
        return purchaseOrderService.getAll();
    }
    
    @PutMapping("/{id}")
    public PurchaseOrderDTO update(@PathVariable("id") Long id, @RequestBody PurchaseOrderDTO dto) {
        return purchaseOrderService.update(id, dto);
    }
    
    
    @GetMapping("/generate-invoice")
    public Map<String, String> generateInvoiceNumber() {
        String invoice = purchaseOrderService.generateNextInvoiceNumber();
        Map<String, String> response = new HashMap<>();
        response.put("invoice_no", invoice);
        return response;
    }


}
