package com.example.demo.controller;

import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.SaleCalculationDTO;
import com.example.demo.DTO.SaleCreateDTO;
import com.example.demo.DTO.SaleDTO;
import com.example.demo.DTO.SaleResponseDTO;
import com.example.demo.model.Sale;
import com.example.demo.repository.SaleRepository;
import com.example.demo.service.ReceiptPdfGenerator;
import com.example.demo.service.SaleService;
import com.fasterxml.jackson.core.JsonProcessingException;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;
    
    @Autowired
    private SaleRepository salerepository;
    
    @Autowired
    private ReceiptPdfGenerator receiptPdfGenerator;


//    @PostMapping("/post")
//    public ResponseEntity<Sale> createSale(@RequestBody SaleDTO saleDTO) {
//        Sale savedSale = saleService.createSaleFromDTO(saleDTO);
//        return new ResponseEntity<>(savedSale, HttpStatus.CREATED);
//    }
    
    @PostMapping("/post")
    public ResponseEntity<SaleResponseDTO> createSale(@RequestBody SaleCreateDTO saleDTO) throws JsonProcessingException {
        SaleResponseDTO response = saleService.createSaleFromDTO(saleDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    
    @PostMapping("/calc_total/{id}")
    public Sale calculateTotals(
            @PathVariable("id") Long saleid,
            @RequestBody SaleCalculationDTO dto) throws JsonProcessingException { 
    	return saleService.calculatetotals(dto, saleid);
    }
    
    
//    @PostMapping("/calc_total/{id}")
//    public Sale calculateTotals(
//            @PathVariable("id") Long saleid,
//            @RequestBody SaleCalculationDTO dto) {
//        return saleService.calculatetotals(dto, saleid);
//    }
        
    
    @GetMapping("/getbyId/{id}")
    public ResponseEntity<SaleDTO> getSaleById(@PathVariable("id") Long id) {
        SaleDTO dto = saleService.getSaleDTOById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build(); // returns 404 if not found
        }
    }
//    @PatchMapping("/update/{id}")
//    public ResponseEntity<Sale> updateSale(@PathVariable("id") Long id, @RequestBody SaleDTO dto) {
//        System.out.println("PATCH update called for Sale id: " + id);
//        try {
//            Sale updatedSale = saleService.updateSale(id, dto);
//            return ResponseEntity.ok(updatedSale);
//        } catch (RuntimeException e) {
//            System.err.println("Error updating Sale: " + e.getMessage());
//            return ResponseEntity.notFound().build();
//        }
//    }
//    
    
    
    @GetMapping("/download-pdf/{invoiceNumber}")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable("invoiceNumber") String invoiceNumber) {
        Sale sale = salerepository.findByInvoiceNumber(invoiceNumber)
            .orElseThrow(() -> new RuntimeException("Sale not found for invoice: " + invoiceNumber));


        receiptPdfGenerator.generateReceiptPdf(sale);
        byte[] pdfBytes = ReceiptPdfGenerator.getReceiptPdfBytesByInvoiceNumber(invoiceNumber);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);

 
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"Invoice_" + invoiceNumber + ".pdf\"");

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }



    @GetMapping("/getinvoice_number")
    public Map<String, String> getNextInvoiceNumber() {
        String nextInvoice = saleService.generateNextInvoiceNumber();
        Map<String, String> response = new HashMap<>();
        response.put("invoice_no", nextInvoice);
        return response;
    }
} // <--- closing brace here
