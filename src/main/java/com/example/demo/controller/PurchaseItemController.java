package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.PurchaseItemDTO;
import com.example.demo.DTO.PurchaseOrderDTO;
import com.example.demo.model.PurchaseItem;
import com.example.demo.service.PurchaseItemService;
import com.example.demo.service.PurchaseOrderService;
@RestController
@RequestMapping("/purchaseitems")
public class PurchaseItemController {

    @Autowired
    private PurchaseItemService purchaseItemService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    // ✅ Create purchase order along with items
    @PostMapping("/post")
    public PurchaseOrderDTO create(@RequestBody PurchaseOrderDTO dto) {
        return purchaseOrderService.create(dto);
    }

    // ✅ Add items to existing purchase order
//    @PostMapping("/{purchaseOrderId}")
//    public List<PurchaseItemDTO> addItemsToPurchaseOrder(
//            @PathVariable("purchaseOrderId") Long purchaseOrderId,
//            @RequestBody Map<String, List<PurchaseItemDTO>> payload) {
//
//        List<PurchaseItemDTO> items = payload.get("items");
//        if (items == null || items.isEmpty()) {
//            throw new IllegalArgumentException("No items found in request.");
//        }
//
//        return items.stream()
//                .map(dto -> purchaseItemService.create(dto, purchaseOrderId))
//                .collect(Collectors.toList());
//    }
    
    @PostMapping("/{purchaseOrderId}")
    public List<PurchaseItemDTO> addItemsToPurchaseOrder(
            @PathVariable("purchaseOrderId") Long purchaseOrderId,
            @RequestBody Map<String, List<PurchaseItemDTO>> payload) {

        List<PurchaseItemDTO> items = payload.get("items");
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("No items found in the request.");
        }

        List<PurchaseItemDTO> savedItems = new ArrayList<>();
        for (PurchaseItemDTO dto : items) {
            PurchaseItemDTO saved = purchaseItemService.create(dto, purchaseOrderId);
            savedItems.add(saved);
        }

        // 🔄 Recalculate totals after saving items
        purchaseOrderService.recalculateTotals(purchaseOrderId);

        return savedItems;
    }




    // ✅ Update item
    @PutMapping("/{id}")
    public PurchaseItem update(@PathVariable Long id,
                                @RequestBody PurchaseItemDTO dto) {
        return purchaseItemService.update(id, dto);
    }

    // ✅ Get all items
    @GetMapping
    public List<PurchaseItemDTO> getAll() {
        return purchaseItemService.getAll();
    }

    // ✅ Get by purchase order ID
    @GetMapping("/order/{purchaseOrderId}")
    public List<PurchaseItemDTO> getByOrder(@PathVariable("purchaseOrderId") Long purchaseOrderId) {
        return purchaseItemService.getByPurchaseOrderId(purchaseOrderId);
    }

    // ✅ Delete item
    @DeleteMapping("/deletebyId/{id}")
    public void delete(@PathVariable("id") Long purchaseitem) {
        purchaseItemService.delete(purchaseitem);
    }
}
