package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.PurchaseItemDTO;
import com.example.demo.model.Products;
import com.example.demo.model.PurchaseItem;
import com.example.demo.model.PurchaseItem.UnitChoices;
import com.example.demo.model.PurchaseOrder;
import com.example.demo.model.Supplier;
import com.example.demo.repository.ProductsRepository;
import com.example.demo.repository.PurchaseItemRepository;
import com.example.demo.repository.PurchaseOrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class PurchaseItemService {

    @Autowired
    private PurchaseItemRepository purchaseItemRepository;

    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;



    public PurchaseItemDTO create(PurchaseItemDTO dto, Long purchaseOrderId) {

        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(dto);
            System.out.println(" DEBUG: Full incoming DTO JSON = " + json);
        } catch (Exception e) {
            System.out.println(" Error while printing DTO JSON: " + e.getMessage());
        }

        PurchaseItem item = mapDTOToEntity(dto, purchaseOrderId);

        Supplier supplier = item.getPurchaseOrder().getSupplier();
        Products product = item.getProduct();

        if (supplier == null || product == null) {
            throw new RuntimeException("Supplier or Product not found");
        }

        final String myState = "Andhra Pradesh"; 
        String supplierState = supplier.getState() != null ? supplier.getState() : "";

        boolean isInterState = !supplierState.equalsIgnoreCase(myState);

        BigDecimal cgstPercent = BigDecimal.valueOf(product.getCgstPercent());
        BigDecimal sgstPercent = BigDecimal.valueOf(product.getSgstPercent());
        BigDecimal igstPercent = BigDecimal.valueOf(product.getIgstPercent());

        BigDecimal quantity = BigDecimal.valueOf(item.getQuantity());
        BigDecimal rate = item.getPurchaseRate() != null ? item.getPurchaseRate() : BigDecimal.ZERO;

        BigDecimal baseAmount;
        BigDecimal cgstAmount = BigDecimal.ZERO;
        BigDecimal sgstAmount = BigDecimal.ZERO;
        BigDecimal igstAmount = BigDecimal.ZERO;
        BigDecimal totalTax;
        BigDecimal totalAmount;
        BigDecimal discountAmount = BigDecimal.ZERO;

        BigDecimal discountPercent = BigDecimal.valueOf(product.getDiscountPercent());

        if (product.getIsTaxInclusive()) {

            if (isInterState) {
                BigDecimal divisor = BigDecimal.valueOf(100).add(igstPercent);
                baseAmount = rate.multiply(quantity).multiply(BigDecimal.valueOf(100)).divide(divisor, 2, RoundingMode.HALF_UP);
                igstAmount = baseAmount.multiply(igstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            } else {
                BigDecimal totalGst = cgstPercent.add(sgstPercent);
                BigDecimal divisor = BigDecimal.valueOf(100).add(totalGst);
                baseAmount = rate.multiply(quantity).multiply(BigDecimal.valueOf(100)).divide(divisor, 2, RoundingMode.HALF_UP);
                cgstAmount = baseAmount.multiply(cgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                sgstAmount = baseAmount.multiply(sgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            }

            discountAmount = baseAmount.multiply(discountPercent)
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

            totalTax = cgstAmount.add(sgstAmount).add(igstAmount);
            totalAmount = baseAmount.add(totalTax).subtract(discountAmount);
        } else {
  
            baseAmount = rate.multiply(quantity);

            discountAmount = baseAmount.multiply(discountPercent)
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

            BigDecimal discountedAmount = baseAmount.subtract(discountAmount);

            if (isInterState) {
                igstAmount = discountedAmount.multiply(igstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            } else {
                cgstAmount = discountedAmount.multiply(cgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                sgstAmount = discountedAmount.multiply(sgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            }

            totalTax = cgstAmount.add(sgstAmount).add(igstAmount);
            totalAmount = discountedAmount.add(totalTax);
        }


        item.setCgst_percentage(cgstPercent);
        item.setSgst_percentage(sgstPercent);
        item.setIgst_percentage(igstPercent);
        item.setDiscount_percentage(discountPercent);

        item.setCgstAmount(cgstAmount);
        System.out.println("CgstAmount = " + cgstAmount );
        item.setSgstAmount(sgstAmount);
        System.out.println("SgstAmount = " + sgstAmount );
        item.setIgstAmount(igstAmount);
        System.out.println("IgstAmount = " + igstAmount );
        item.setDiscount_amount(discountAmount);
        item.setItemtotal(totalAmount);
        System.out.println("Itemtotal = " + totalAmount );


   

        PurchaseItem savedItem = purchaseItemRepository.save(item);

        return toDTO(savedItem);
    }


    



    public PurchaseItem update(Long id, PurchaseItemDTO dto) {
        PurchaseItem existing = purchaseItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        Products product = existing.getProduct();
        int oldQty = existing.getQuantity() + existing.getFreeQuantity();
        product.setQuantity_available(product.getQuantity_available() - oldQty);

        existing.setQuantity(dto.getQuantity());
        existing.setFreeQuantity(dto.getFree_quantity());
        existing.setPurchaseRate(dto.getPurchase_rate());
        existing.setMrp(dto.getMrp());
        existing.setUnit(getUnitSafe(dto.getMain_unit()));
        existing.setHsnCode(dto.getHsn_code());
        existing.setBatchNo(dto.getBatch_no());
        existing.setCgstPercentage(dto.getCgst_percentage());
        existing.setSgstPercentage(dto.getSgst_percentage());
        existing.setIgstPercentage(dto.getIgst_percentage());
        existing.setMfgDate(dto.getMfg_date());
        existing.setExpDate(dto.getExp_date());
        existing.setDiscountPercentage(dto.getDiscount_percentage());
        existing.setDiscountAmount(calculateDiscountAmount(dto.getPurchase_rate(), dto.getDiscount_percentage()));

        PurchaseItem updated = purchaseItemRepository.save(existing);

        int newQty = dto.getQuantity() + dto.getFree_quantity();
        product.setQuantity_available(product.getQuantity_available() + newQty);
        productsRepository.save(product);

        return updated;
    }

    @Transactional
    public void delete(Long purchaseItemId) {
        PurchaseItem existingItem = purchaseItemRepository.findById(purchaseItemId)
                .orElseThrow(() -> new RuntimeException("Item not found: " + purchaseItemId));

        PurchaseOrder existingOrder = existingItem.getPurchaseOrder();
        Products product = existingItem.getProduct();
        Supplier supplier = existingOrder.getSupplier();

        String myState = "Andhra Pradesh";
        String supplierState = supplier.getState() != null ? supplier.getState() : "";
        boolean isInterState = !supplierState.equalsIgnoreCase(myState);
        boolean isTaxInclusive = product.getIsTaxInclusive();

        BigDecimal quantity = BigDecimal.valueOf(existingItem.getQuantity());
        BigDecimal rate = existingItem.getPurchaseRate();

        BigDecimal cgstPercent = BigDecimal.valueOf(product.getCgstPercent());
        BigDecimal sgstPercent = BigDecimal.valueOf(product.getSgstPercent());
        BigDecimal igstPercent = BigDecimal.valueOf(product.getIgstPercent());
        BigDecimal discountPercent = BigDecimal.valueOf(product.getDiscountPercent());

        BigDecimal baseAmount;
        BigDecimal cgstAmount = BigDecimal.ZERO;
        BigDecimal sgstAmount = BigDecimal.ZERO;
        BigDecimal igstAmount = BigDecimal.ZERO;
        BigDecimal discountAmount = BigDecimal.ZERO;

        if (isTaxInclusive) {
            if (isInterState) {
                BigDecimal divisor = BigDecimal.valueOf(100).add(igstPercent);
                baseAmount = rate.multiply(quantity).multiply(BigDecimal.valueOf(100))
                        .divide(divisor, 2, RoundingMode.HALF_UP);
                igstAmount = baseAmount.multiply(igstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            } else {
                BigDecimal totalGST = cgstPercent.add(sgstPercent);
                BigDecimal divisor = BigDecimal.valueOf(100).add(totalGST);
                baseAmount = rate.multiply(quantity).multiply(BigDecimal.valueOf(100))
                        .divide(divisor, 2, RoundingMode.HALF_UP);
                cgstAmount = baseAmount.multiply(cgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                sgstAmount = baseAmount.multiply(sgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            }
        } else {
            baseAmount = rate.multiply(quantity);
            if (isInterState) {
                igstAmount = baseAmount.multiply(igstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            } else {
                cgstAmount = baseAmount.multiply(cgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                sgstAmount = baseAmount.multiply(sgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            }
        }

        discountAmount = baseAmount.multiply(discountPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal totalGST = cgstAmount.add(sgstAmount).add(igstAmount);
        BigDecimal itemTotal = baseAmount.add(totalGST).subtract(discountAmount);
        System.out.println("itemTotal = " + baseAmount +" "+ totalGST + "  " + discountAmount);

        existingOrder.setSubTotal(existingOrder.getSubTotal().subtract(baseAmount));
        existingOrder.setTotalGst(existingOrder.getTotalGst().subtract(totalGST));
        existingOrder.setBillDiscount(existingOrder.getBillDiscount().subtract(discountAmount));
        System.out.println("BillDiscount = " + existingOrder.getBillDiscount()); 
        System.out.println("discountAmount = " + discountAmount); 
        existingOrder.setTotalAmount(existingOrder.getTotalAmount().subtract(itemTotal));
        
        System.out.println("TotalAmount = " + existingOrder.getTotalAmount()); 
        System.out.println("discountAmount = " + itemTotal); 

      
        BigDecimal roundedTotal = existingOrder.getTotalAmount().setScale(2, RoundingMode.HALF_UP);
        existingOrder.setTotalAmount(roundedTotal);

    
        purchaseOrderRepository.save(existingOrder);
        purchaseItemRepository.deleteById(purchaseItemId);
    }


    
    
    
  

    public List<PurchaseItemDTO> getAll() {
        return purchaseItemRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    public List<PurchaseItemDTO> getByPurchaseOrderId(Long orderId) {
        return purchaseItemRepository.findAll()
                .stream()
                .filter(i -> i.getPurchaseOrder().getId().equals(orderId))
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    public PurchaseItem mapDTOToEntity(PurchaseItemDTO dto, Long purchaseOrderId) {
        PurchaseItem item = new PurchaseItem();

        Long productId = dto.getProduct();
        if (productId == null) throw new IllegalArgumentException("Product ID is missing");

        Products product = productsRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));
        item.setProduct(product);

        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + purchaseOrderId));
        item.setPurchaseOrder(purchaseOrder);

        item.setQuantity(dto.getQuantity());
        int freeQty = (dto.getFree_quantity() != null) ? dto.getFree_quantity() : 0;

        item.setPurchaseRate(dto.getPurchase_rate());
        int mrp = (dto.getMrp() != null) ? dto.getMrp() : 0;
        item.setUnit(getUnitSafe(dto.getMain_unit()));
        item.setHsnCode(dto.getHsn_code());
        item.setBatchNo(dto.getBatch_no());
        item.setCgstPercentage(dto.getCgst_percentage());
        item.setSgstPercentage(dto.getSgst_percentage());
        item.setIgstPercentage(dto.getIgst_percentage());
        item.setMfgDate(dto.getMfg_date());
        item.setExpDate(dto.getExp_date());
        return item;
    }


    public PurchaseItemDTO toDTO(PurchaseItem item) {
        PurchaseItemDTO dto = new PurchaseItemDTO();

        dto.setId(item.getId());

        if (item.getProduct() != null) {
            dto.setProduct(item.getProduct().getId());                    // product ID
            dto.setProduct_name(item.getProduct().getName());             // product name for frontend
        } else {
            dto.setProduct(null);
            dto.setProduct_name("Unknown");
        }

        dto.setPurchase_rate(item.getPurchaseRate());
        dto.setQuantity(item.getQuantity());
        dto.setFree_quantity(item.getFreeQuantity());
        dto.setDiscount_amount(item.getDiscountAmount());
        dto.setDiscount_percentage(item.getDiscountPercentage());
        dto.setCgst_percentage(item.getCgstPercentage());
        dto.setSgst_percentage(item.getSgstPercentage());
        dto.setIgst_percentage(item.getIgstPercentage());
        dto.setHsn_code(item.getHsnCode());
        dto.setBatch_no(item.getBatchNo());
        dto.setMfg_date(item.getMfgDate());
        dto.setExp_date(item.getExpDate());
        dto.setItemTotal(item.getItemtotal());
        

        return dto;
    }


    private BigDecimal calculateDiscountAmount(BigDecimal rate, BigDecimal percentage) {
        if (rate != null && percentage != null && percentage.compareTo(BigDecimal.ZERO) > 0) {
            return rate.multiply(percentage).divide(BigDecimal.valueOf(100));
        }
        return BigDecimal.ZERO;
    }


    private UnitChoices getUnitSafe(String unit) {
        if (unit == null) return null;
        try {

            if (unit.matches("\\d+")) {
                int index = Integer.parseInt(unit) - 1;
                UnitChoices[] values = UnitChoices.values();
                if (index >= 0 && index < values.length) {
                    return values[index];
                }
            }
  
            return UnitChoices.valueOf(unit.toUpperCase());

        } catch (Exception e) {
            throw new RuntimeException("Invalid unit: " + unit);
        }
    }


    public PurchaseItem save(PurchaseItem item) {
        return purchaseItemRepository.save(item);
    }
}

//public PurchaseItemDTO create(PurchaseItemDTO dto, Long purchaseOrderId) {
//
//  try {
//      ObjectMapper mapper = new ObjectMapper();
//      String json = mapper.writeValueAsString(dto);
//      System.out.println(" DEBUG: Full incoming DTO JSON = " + json);
//  } catch (Exception e) {
//      System.out.println(" Error while printing DTO JSON: " + e.getMessage());
//  }
//
//
//  PurchaseItem item = mapDTOToEntity(dto, purchaseOrderId);
//
//
//  Supplier supplier = item.getPurchaseOrder().getSupplier();
//  Products product = item.getProduct();
//
//  if (supplier == null || product == null) {
//      throw new RuntimeException("Supplier or Product not found");
//  }
//
//  final String myState = "Andhra Pradesh"; //  Your own business state
//  String supplierState = supplier.getState() != null ? supplier.getState() : "";
//
//  boolean isInterState = !supplierState.equalsIgnoreCase(myState);
//
//  BigDecimal cgstPercent = BigDecimal.valueOf(product.getCgstPercent());
//  BigDecimal sgstPercent = BigDecimal.valueOf(product.getSgstPercent());
//  BigDecimal igstPercent = BigDecimal.valueOf(product.getIgstPercent());
//
//  int totalQty = item.getQuantity() + item.getFreeQuantity();
//  BigDecimal quantity = BigDecimal.valueOf(item.getQuantity());
//  BigDecimal rate = item.getPurchaseRate() != null ? item.getPurchaseRate() : BigDecimal.ZERO;
//
//  BigDecimal baseAmount;
//  BigDecimal cgstAmount = BigDecimal.ZERO;
//  BigDecimal sgstAmount = BigDecimal.ZERO;
//  BigDecimal igstAmount = BigDecimal.ZERO;
//  BigDecimal totalTax;
//  BigDecimal totalAmount;
//
//  if (product.getIsTaxInclusive()) {
//  	
//      if (isInterState) {
//          BigDecimal divisor = BigDecimal.valueOf(100).add(igstPercent);
//          baseAmount = rate.multiply(quantity).multiply(BigDecimal.valueOf(100)).divide(divisor, 2, RoundingMode.HALF_UP);
//          igstAmount = baseAmount.multiply(igstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//      } else {
//          BigDecimal totalGst = cgstPercent.add(sgstPercent);
//          BigDecimal divisor = BigDecimal.valueOf(100).add(totalGst);
//          baseAmount = rate.multiply(quantity).multiply(BigDecimal.valueOf(100)).divide(divisor, 2, RoundingMode.HALF_UP);
//          cgstAmount = baseAmount.multiply(cgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//          sgstAmount = baseAmount.multiply(sgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//      }
//  } else {
//
//      baseAmount = rate.multiply(quantity);
//      if (isInterState) {
//          igstAmount = baseAmount.multiply(igstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//      } else {
//          cgstAmount = baseAmount.multiply(cgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//          sgstAmount = baseAmount.multiply(sgstPercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//      }
//  }
//
//  BigDecimal discountPercent = BigDecimal.valueOf(product.getDiscountPercent());
//  
//  BigDecimal discountAmount = baseAmount.multiply(discountPercent)
//          .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//  
//
//  totalTax = cgstAmount.add(sgstAmount).add(igstAmount);
//  
//  totalAmount = baseAmount.add(totalTax).subtract(discountAmount);
//  System.out.println("discountAmount = "+discountAmount );
//
//  System.out.println("TotalAmount 1 == "+totalAmount );
//
// 
//
//  item.setCgst_percentage(cgstPercent);
//  item.setSgst_percentage(sgstPercent);
//  item.setIgst_percentage(igstPercent);
//  item.setDiscount_percentage(discountPercent);
//
//  item.setCgstAmount(cgstAmount);
//  item.setSgstAmount(sgstAmount);
//  item.setIgstAmount(igstAmount);
//  item.setDiscount_amount(discountAmount);
//
//  item.setItemtotal(totalAmount);
//
//  System.out.println("Saving Item Total: " + item.getItemtotal());
//
//  PurchaseItem savedItem = purchaseItemRepository.save(item);
//
//  return toDTO(savedItem);
//}
//public List<PurchaseItemDTO> deletebyId(Long id,Long purchaseid){
//
//PurchaseOrder purchase = purchaseOrderRepository.findById(purchaseid)
//		.orElseThrow(() -> new RuntimeException("PurchaseOrder not found   ="  + purchase));               
//
//
//PurchaseItem purchaseitem = purchaseItemRepository.findById(purchaseid)
//		.orElseThrow(() -> new RuntimeException("PurchaseItem Not Found   = " +purchaseitem ));
//
//
//
// int quantity = purchaseitem.getQuantity();
// BigDecimal purchaserate = purchaseitem.getPurchase_rate();
// BigDecimal cgstpercentage = purchaseitem.getCgst_percentage();
// BigDecimal sgstpercentage = purchaseitem.getSgst_percentage();
// BigDecimal igstpercentage = purchaseitem.getIgst_percentage();
// BigDecimal discountamount = purchaseitem.getDiscount_amount();
//
// 
// BigDecimal purchasetotal = purchase.getTotalAmount();
// 
// 
// BigDecimal pitemtotal = (quantity*purchaserate
// 
//
//
//
//return purchaseItemRepository.deleteAll(null);
//}
//
