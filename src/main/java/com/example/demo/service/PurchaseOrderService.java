


package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.PurchaseItemDTO;
import com.example.demo.DTO.PurchaseOrderDTO;
import com.example.demo.DTO.SupplierDTO;
import com.example.demo.model.PurchaseItem;
import com.example.demo.model.PurchaseOrder;
import com.example.demo.model.Supplier;
import com.example.demo.repository.PurchaseItemRepository;
import com.example.demo.repository.PurchaseOrderRepository;
import com.example.demo.repository.SupplierRepository;

import jakarta.transaction.Transactional;

@Service
public class PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private PurchaseItemService purchaseItemService;

    @Autowired
    private PurchaseItemRepository purchaseitemrepository;

    public String generateNextInvoiceNumber() {
        LocalDate today = LocalDate.now();
        String prefix = "INV-" + today.getYear() + "-";
        String lastInvoice = purchaseOrderRepository.findLastInvoiceNo(prefix + "%");

        int nextNumber = 1;
        if (lastInvoice != null && lastInvoice.startsWith(prefix)) {
            String numberPart = lastInvoice.substring(prefix.length());
            try {
                nextNumber = Integer.parseInt(numberPart) + 1;
            } catch (NumberFormatException e) {
                nextNumber = 1;
            }
        }

        return prefix + String.format("%06d", nextNumber);
    }

    private BigDecimal safe(BigDecimal val) {
        return val != null ? val : BigDecimal.ZERO;
    }
          
    
         //  MAIN METHOD
    @Transactional
    public PurchaseOrderDTO create(PurchaseOrderDTO dto) {
        LocalDate today = LocalDate.now();

        PurchaseOrder order = new PurchaseOrder();
        order.setInvoiceDate(today);
        System.out.println("Date :" + today);
        order.setInvoice_no(generateNextInvoiceNumber());

        Supplier supplier = supplierRepository.findById(dto.getSupplier())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        order.setSupplier(supplier);

        order.setReferenceNo1(dto.getReferenceNo1());
        order.setReferenceNo2(dto.getReferenceNo2());
        order.setSupplierInvoiceno(dto.getSupplierInvoiceno());
        order.setSupplierInvoiceDate(dto.getSupplierInvoiceDate());
        order.setRemarks(dto.getRemarks());
        order.setHnsCode(dto.getHnsCode());

        order = purchaseOrderRepository.saveAndFlush(order); // Save first to generate ID

        List<PurchaseItemDTO> savedItems = new ArrayList<>();
        for (PurchaseItemDTO itemDTO : dto.getItems()) {
            PurchaseItemDTO saved = purchaseItemService.create(itemDTO, order.getId());
            savedItems.add(saved);
            
        }

        order.setFreight_charges(safe(dto.getFreight_charges()));
        order.setBillDiscount(safe(dto.getBillDiscount()));
        order.setRoundOff(safe(dto.getRoundOff()));
        order.setTotalPaid(safe(dto.getTotal_paid()));

        order.setPreviousDue(safe(dto.getPreviousDue()));

        recalculateTotals(order.getId());

        PurchaseOrder updated = purchaseOrderRepository.findById(order.getId()).orElseThrow();

        return mapToDTO(updated);
    }

    public void recalculateTotals(Long purchaseOrderId) {
        PurchaseOrder order = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new RuntimeException("Purchase order not found"));

        List<PurchaseItem> items = purchaseitemrepository.findByPurchaseOrderId(purchaseOrderId);

        BigDecimal subTotal = BigDecimal.ZERO;
        BigDecimal totalCGST = BigDecimal.ZERO;
        BigDecimal totalSGST = BigDecimal.ZERO;
        BigDecimal totalIGST = BigDecimal.ZERO;
        BigDecimal totalDiscount = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        BigDecimal freightcharges = BigDecimal.ZERO;;

        
        for (PurchaseItem item : items) {
            BigDecimal qty = BigDecimal.valueOf(item.getQuantity());
            BigDecimal price = safe(item.getPurchaseRate());

            subTotal = subTotal.add(price.multiply(qty));
            totalCGST = totalCGST.add(safe(item.getCgstAmount()));
            totalSGST = totalSGST.add(safe(item.getSgstAmount()));
            totalIGST = totalIGST.add(safe(item.getIgstAmount()));
            totalDiscount = totalDiscount.add(safe(item.getDiscount_amount()));
            totalAmount = totalAmount.add(safe(item.getItemtotal()));
        }
       
        freightcharges = order.getFreight_charges();
        BigDecimal totalamount2 = totalAmount.add(freightcharges);
        
        
        order.setSubTotal(subTotal);
        order.setTotalGst(totalCGST.add(totalSGST).add(totalIGST));
        order.setBillDiscount(totalDiscount);

       
        BigDecimal roundOff = BigDecimal.ZERO;
        if (order.getRoundOff() != null) {
            roundOff = order.getRoundOff();
        }

        order.setTotalAmount(totalamount2.add(roundOff));

        BigDecimal paid = safe(order.getTotalPaid());
        order.setBalance(order.getTotalAmount().subtract(paid));

        purchaseOrderRepository.save(order);
        
        
        order.setPreviousDue(order.getSupplier().getOpening_balance());
        Supplier supplier = order.getSupplier();
        if (supplier != null) {
            BigDecimal oldDue = safe(supplier.getOpening_balance());
            supplier.setOpening_balance(oldDue.add(order.getBalance()));
            supplierRepository.save(supplier);
        }

    }

    public PurchaseOrderDTO update(Long id, PurchaseOrderDTO dto) {
        PurchaseOrder order = purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase order not found"));

        Supplier supplier = supplierRepository.findById(dto.getSupplier())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        order.setSupplier(supplier);

        order.setReferenceNo1(dto.getReferenceNo1());
        order.setReferenceNo2(dto.getReferenceNo2());
        order.setSupplierInvoiceno(dto.getSupplierInvoiceno());
        order.setSupplierInvoiceDate(dto.getSupplierInvoiceDate());
        order.setRemarks(dto.getRemarks());
        order.setHnsCode(dto.getHnsCode());
        order.setFreight_charges(safe(dto.getFreight_charges()));
        order.setBillDiscount(safe(dto.getBillDiscount()));
        order.setRoundOff(safe(dto.getRoundOff()));
        order.setTotalPaid(safe(dto.getTotal_paid()));
        order.setPreviousDue(safe(dto.getPreviousDue()));

        recalculateTotals(id);

        return mapToDTO(purchaseOrderRepository.findById(id).orElseThrow());
    }

    public List<PurchaseOrderDTO> getAll() {
        return purchaseOrderRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private PurchaseOrderDTO mapToDTO(PurchaseOrder order) {
        PurchaseOrderDTO dto = new PurchaseOrderDTO();
        dto.setId(order.getId());
        dto.setInvoiceNo(order.getInvoice_no());
        dto.setInvoiceDate(order.getInvoiceDate());
        dto.setSupplier(order.getSupplier().getId());
        dto.setSubTotal(order.getSubTotal());
        dto.setTotalGst(order.getTotalGst());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setBalance(order.getBalance());
        dto.setFreight_charges(order.getFreight_charges());
        dto.setBillDiscount(order.getBillDiscount());
        dto.setRoundOff(order.getRoundOff());
        dto.setTotal_paid(order.getTotalPaid());
        dto.setPreviousDue(order.getPreviousDue());
        dto.setSupplierDetails(mapToSupplierDTO(order.getSupplier()));
        return dto;
    }

    private SupplierDTO mapToSupplierDTO(Supplier supplier) {
        SupplierDTO dto = new SupplierDTO();
        dto.setId(supplier.getId());
        dto.setSupplier_name(supplier.getSupplier_name());
        dto.setContact(supplier.getContact());
        dto.setEmail(supplier.getEmail());
        dto.setAddress(supplier.getAddress());
        dto.setCity(supplier.getCity());
        dto.setState(supplier.getState());
        dto.setPostal_code(supplier.getPostal_code());
        dto.setGstin(supplier.getGstin());
        dto.setLicenseno(supplier.getLicenseno());
        dto.setPan(supplier.getPan());
        dto.setOpening_balance(supplier.getOpening_balance());
        dto.setCredit_limit(supplier.getCredit_limit());
        dto.setRemarks(supplier.getRemarks());
        dto.setAccount_name(supplier.getAccount_name());
        dto.setAccount_no(supplier.getAccount_no());
        dto.setBank(supplier.getBank());
        dto.setBranch(supplier.getBranch());
        dto.setIfsc_code(supplier.getIfsc_code());
        return dto;
    }
}

//public PurchaseOrderDTO recalculateTotals(Long purchaseOrderId) {
//PurchaseOrder order = purchaseOrderRepository.findById(purchaseOrderId)
//      .orElseThrow(() -> new RuntimeException("Purchase order not found"));
//
//List<PurchaseItem> items = purchaseitemrepository.findByPurchaseOrderId(purchaseOrderId);
//
//BigDecimal subTotal = BigDecimal.ZERO;
//BigDecimal totalCgst = BigDecimal.ZERO;
//BigDecimal totalSgst = BigDecimal.ZERO;
//BigDecimal totalIgst = BigDecimal.ZERO;
//
//String myAddress = "Andhra Pradesh";
//String supplierAddress = order.getSupplier().getState();
//boolean isInterState = !supplierAddress.equalsIgnoreCase(myAddress);
//
//for (PurchaseItem item : items) {
//  BigDecimal rate = safe(item.getPurchaseRate());
//  int qty = item.getQuantity();
//  BigDecimal discount = safe(item.getDiscountAmount());
//
//  BigDecimal total = rate.multiply(BigDecimal.valueOf(qty));
//  BigDecimal taxable = total.subtract(discount);
//
//  BigDecimal cgst = BigDecimal.ZERO;
//  BigDecimal sgst = BigDecimal.ZERO;
//  BigDecimal igst = BigDecimal.ZERO;
//
//  if (isInterState) {
//      if (item.getIgstPercentage() != null) {
//          igst = taxable.multiply(item.getIgstPercentage()
//                  .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
//          item.setIgstAmount(igst); 
//          totalIgst = totalIgst.add(igst);
//      }
//  } else {
//      if (item.getCgstPercentage() != null) {
//          cgst = taxable.multiply(item.getCgstPercentage()
//                  .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
//          item.setCgstAmount(cgst);
//          totalCgst = totalCgst.add(cgst);
//      }
//      if (item.getSgstPercentage() != null) {
//          sgst = taxable.multiply(item.getSgstPercentage()
//                  .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
//          item.setSgstAmount(sgst);
//          totalSgst = totalSgst.add(sgst);
//      }
//  }
//
//  subTotal = subTotal.add(taxable);
//}
//
//BigDecimal freight = safe(order.getFreightCharges());
//BigDecimal discount = safe(order.getBillDiscount());
//BigDecimal roundOff = safe(order.getRoundOff());
//BigDecimal paid = safe(order.getTotalPaid());
//BigDecimal previousDue = safe(order.getPreviousDue());
//
//BigDecimal gstTotal = totalCgst.add(totalSgst).add(totalIgst);
//BigDecimal totalAmount = subTotal.add(gstTotal).add(freight).subtract(discount).add(roundOff);
//BigDecimal balance = totalAmount.subtract(paid);
//
//order.setSubTotal(subTotal);
//order.setTotalGst(gstTotal);
//order.setTotalAmount(totalAmount);
//order.setBalance(balance);
//
//purchaseOrderRepository.save(order);
//
//PurchaseOrderDTO dto = new PurchaseOrderDTO();
//dto.setId(order.getId());
//dto.setInvoiceDate(order.getInvoiceDate());
//dto.setSupplier(order.getSupplier().getId());
//dto.setSubTotal(subTotal);
//dto.setTotalGst(gstTotal);
//dto.setTotalAmount(totalAmount);
//dto.setBalance(balance);
//dto.setFreightCharges(freight);
//dto.setBillDiscount(discount);
//dto.setRoundOff(roundOff);
//dto.setTotalPaid(paid);
//dto.setPreviousDue(previousDue);
//
//return dto;
//}

//public void recalculateTotals(Long purchaseOrderId) {
//  PurchaseOrder order = purchaseOrderRepository.findById(purchaseOrderId)
//          .orElseThrow(() -> new RuntimeException("Purchase order not found"));
//
//  List<PurchaseItem> items = purchaseitemrepository.findByPurchaseOrderId(purchaseOrderId);
//
//  final String myState = "Andhra Pradesh";
//  String supplierState = order.getSupplier().getState() != null ? order.getSupplier().getState() : "";
//  boolean isInterState = !myState.equalsIgnoreCase(supplierState);
//
//  BigDecimal subTotal = BigDecimal.ZERO;
//  BigDecimal totalCGST = BigDecimal.ZERO;
//  BigDecimal totalSGST = BigDecimal.ZERO;
//  BigDecimal totalIGST = BigDecimal.ZERO;
//
//  for (PurchaseItem item : items) {
//      BigDecimal rate = safe(item.getPurchaseRate());
//      int quantity = item.getQuantity();
//      BigDecimal totalBeforeDiscount = rate.multiply(BigDecimal.valueOf(quantity));
//
//      BigDecimal taxable;
//      BigDecimal itemCGST = BigDecimal.ZERO;
//      BigDecimal itemSGST = BigDecimal.ZERO;
//      BigDecimal itemIGST = BigDecimal.ZERO;
//      BigDecimal itemGST = BigDecimal.ZERO;
//      BigDecimal itemTotal;
//
//      if (Boolean.TRUE.equals(item.getProduct().getIsTaxInclusive())) {
//    
//          BigDecimal totalAfterDiscount = totalBeforeDiscount; 
//          
//          if (isInterState) {
//              BigDecimal igstRate = safe(item.getIgstPercentage());
//              BigDecimal divisor = BigDecimal.ONE.add(igstRate.divide(BigDecimal.valueOf(100)));
//              BigDecimal baseAmount = totalAfterDiscount.divide(divisor, 2, RoundingMode.HALF_UP);
//              itemIGST = totalAfterDiscount.subtract(baseAmount);
//
//              taxable = baseAmount;
//              itemGST = itemIGST;
//              itemTotal = totalAfterDiscount;
//
//              item.setIgstAmount(itemIGST);
//              item.setCgstAmount(BigDecimal.ZERO);
//              item.setSgstAmount(BigDecimal.ZERO);
//
//              totalIGST = totalIGST.add(itemIGST);
//
//          } else {
//              BigDecimal cgstRate = safe(item.getCgstPercentage());
//              BigDecimal sgstRate = safe(item.getSgstPercentage());
//              BigDecimal totalTaxRate = cgstRate.add(sgstRate);
//              BigDecimal divisor = BigDecimal.ONE.add(totalTaxRate.divide(BigDecimal.valueOf(100)));
//
//              BigDecimal baseAmount = totalAfterDiscount.divide(divisor, 2, RoundingMode.HALF_UP);
//              BigDecimal totalTax = totalAfterDiscount.subtract(baseAmount);
//
//              itemCGST = totalTax.multiply(cgstRate).divide(totalTaxRate, 2, RoundingMode.HALF_UP);
//              itemSGST = totalTax.subtract(itemCGST);
//
//              taxable = baseAmount;
//              itemGST = itemCGST.add(itemSGST);
//              itemTotal = totalAfterDiscount;
//
//              item.setCgstAmount(itemCGST);
//              item.setSgstAmount(itemSGST);
//              item.setIgstAmount(BigDecimal.ZERO);
//
//              totalCGST = totalCGST.add(itemCGST);
//              totalSGST = totalSGST.add(itemSGST);
//          }
//
//      } else {
//      
//          taxable = totalBeforeDiscount; 
//
//          if (isInterState) {
//              BigDecimal igstRate = safe(item.getIgstPercentage());
//              itemIGST = taxable.multiply(igstRate).divide(BigDecimal.valueOf(100));
//              itemGST = itemIGST;
//              itemTotal = taxable.add(itemIGST);
//
//              item.setIgstAmount(itemIGST);
//              item.setCgstAmount(BigDecimal.ZERO);
//              item.setSgstAmount(BigDecimal.ZERO);
//
//              totalIGST = totalIGST.add(itemIGST);
//
//          } else {
//              BigDecimal cgstRate = safe(item.getCgstPercentage());
//              BigDecimal sgstRate = safe(item.getSgstPercentage());
//
//              itemCGST = taxable.multiply(cgstRate).divide(BigDecimal.valueOf(100));
//              itemSGST = taxable.multiply(sgstRate).divide(BigDecimal.valueOf(100));
//              itemGST = itemCGST.add(itemSGST);
//              itemTotal = taxable.add(itemGST);
//
//              item.setCgstAmount(itemCGST);
//              item.setSgstAmount(itemSGST);
//              item.setIgstAmount(BigDecimal.ZERO);
//
//              totalCGST = totalCGST.add(itemCGST);
//              totalSGST = totalSGST.add(itemSGST);
//          }
//      }
//
//      subTotal = subTotal.add(taxable);
//      item.setItemtotal(itemTotal);
//      System.out.println("itemTotal After recalculating.."+itemTotal);
//      purchaseitemrepository.save(item); 
//  }
//
//  BigDecimal freight = safe(order.getFreight_charges());
//  BigDecimal roundOff = safe(order.getRoundOff());
//  BigDecimal billDiscount = safe(order.getBillDiscount());
//  BigDecimal totalPaid = safe(order.getTotalPaid());
//  
//  BigDecimal totalDiscount = BigDecimal.ZERO;
//  for (PurchaseItem item : items) {
//      totalDiscount = totalDiscount.add(safe(item.getDiscountAmount()));
//  }
//
//  BigDecimal totalGst = isInterState ? totalIGST : totalCGST.add(totalSGST);
//  BigDecimal totalAmount = subTotal.add(totalGst).add(freight).add(roundOff);
//  BigDecimal balance = totalAmount.subtract(totalPaid);
//
//  BigDecimal previousOrderBalance = safe(order.getBalance());
//  BigDecimal newBalance = balance;
//  BigDecimal supplierCurrentDue = safe(order.getSupplier().getOpening_balance());
//
//  BigDecimal adjustedDue = supplierCurrentDue.subtract(previousOrderBalance).add(newBalance);
//  order.getSupplier().setOpening_balance(adjustedDue);
//
//
//  // Set final totals
//  order.setSubTotal(subTotal);
//  order.setTotalGst(totalGst);
//  order.setTotalAmount(totalAmount);
//  order.setBalance(balance);
//  order.setFreight_charges(freight);
//  order.setTotalPaid(totalPaid);
//  order.setBillDiscount(totalDiscount);
//  order.setRoundOff(roundOff);
//
//  
//  purchaseOrderRepository.save(order);
//}


