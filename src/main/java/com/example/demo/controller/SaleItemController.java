package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.SaleItemCreateDTO;
import com.example.demo.DTO.SaleItemDTO;
import com.example.demo.model.SaleItem;
import com.example.demo.service.SaleItemService;
import com.fasterxml.jackson.core.JsonProcessingException;

@RestController
@RequestMapping("/saleitems")
@CrossOrigin(origins = "http://localhost:3000")
public class SaleItemController {

    @Autowired
    private SaleItemService saleItemService;

//    @PostMapping("/sale/{saleId}")
//    public ResponseEntity<SaleItem> createSaleItem(
//            @RequestBody SaleItemDTO dto,
//            @PathVariable("saleId") Long saleId) {
//        SaleItem saved = saleItemService.createSaleItem(dto, saleId);
//        return ResponseEntity.ok(saved);
//    }

    @PostMapping("/saleitem/{saleId}")
    public ResponseEntity<SaleItem> createSaleItem(
            @RequestBody SaleItemCreateDTO dto,
            @PathVariable("saleId") Long saleId) throws JsonProcessingException {

        if (dto == null) {
            return ResponseEntity.badRequest().build();
        }

        SaleItem savedItems = saleItemService.createSaleItem(dto, saleId);
        return ResponseEntity.ok(savedItems);
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSaleItem(@PathVariable("id") Long id) {
        saleItemService.deleteSaleItem(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/bysale/{saleId}")
    public ResponseEntity<List<SaleItemDTO>> getSaleItemsBySaleId(@PathVariable("saleId") Long saleId) {
        return ResponseEntity.ok(saleItemService.getSaleItemsBySaleId(saleId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SaleItem> getSaleItem(@PathVariable Long id) {
        return saleItemService.getSaleItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
