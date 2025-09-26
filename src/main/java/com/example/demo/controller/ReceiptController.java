package com.example.demo.controller;

import com.example.demo.model.Receipt;
import com.example.demo.DTO.CartItemDTO;
import com.example.demo.DTO.ReceiptDTO;
import com.example.demo.DTO.ReceiptResponseDTO;
import com.example.demo.model.CartItem;
import com.example.demo.service.ReceiptService;

import com.example.demo.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.PageAttributes.MediaType;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/receipts")
public class ReceiptController {

    @Autowired
    private ReceiptService receiptService;
    
    @Autowired
    private ReceiptRepository receiptRepository;
    
    @Autowired
    private ItemsRepository itemsRepository;
    
    @PostMapping("/create")
    public Receipt createReceipt(@RequestBody ReceiptDTO receiptDTO) {
        return receiptService.createReceiptFromDTO(receiptDTO);
    }
    
    @PostMapping("/createItem/{receiptId}")
    public CartItem createItem(@PathVariable("receiptId") Long receiptId, @RequestBody CartItemDTO cartitemdto) {
        CartItem createdItem = receiptService.createItem(receiptId, cartitemdto);
        return createdItem;
   }
    
    @PutMapping("/updateitem/{receiptId}/{cartitemId}")
    public CartItem createItem(@PathVariable("receiptId") Long receiptId, Long cartitemId, @RequestBody CartItemDTO cartitemdto) {
        CartItem createdItem = receiptService.updatecartitem(receiptId, cartitemId, cartitemdto);
        return createdItem;
   }



    @GetMapping
    public List<ReceiptResponseDTO> getAllReceipts() {
        return receiptService.getAllReceipts();
    }

    @GetMapping("/{id}")
    public Optional<Receipt> getReceiptById(@PathVariable("id") Long id) {
        return receiptService.getReceiptById(id);
    }
    
    @PutMapping("/update/{id}")
    public Receipt updateReceipt(@PathVariable("id") Long id, @RequestBody ReceiptDTO receiptDTO) {
		return receiptService.updateReceipt(receiptDTO);	
    }
    


    @DeleteMapping("/{id}")
    public void deleteReceipt(@PathVariable("id") Long id) {
        receiptService.deleteReceipt(id);
    }
}

