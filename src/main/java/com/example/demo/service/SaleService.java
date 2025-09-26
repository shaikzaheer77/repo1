package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.CustomerDTO;
import com.example.demo.DTO.SaleCalculationDTO;
import com.example.demo.DTO.SaleCreateDTO;
import com.example.demo.DTO.SaleDTO;
import com.example.demo.DTO.SaleItemCreateDTO;
import com.example.demo.DTO.SaleItemDTO;
import com.example.demo.DTO.SaleResponseDTO;
import com.example.demo.model.Customer;
import com.example.demo.model.Products;
import com.example.demo.model.Sale;
import com.example.demo.model.SaleItem;
import com.example.demo.model.StoreAddress;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.DoctorRepository;
import com.example.demo.repository.ProductsRepository;
import com.example.demo.repository.SaleItemRepository;
import com.example.demo.repository.SaleRepository;
import com.example.demo.repository.StoreAddressRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private SaleItemRepository saleItemRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private ProductsRepository productRepository;
    
    @Autowired
    private StoreAddressRepository Storeaddressrepository;
    
    @Autowired
    private StoreAddressService storeAddressService;
    
    @Autowired
    private ReceiptsService receiptsService;

    @Autowired
    private ReceiptPdfGenerator receiptPdfGenerator;
    
    @Autowired
    private ObjectMapper objectMapper;


    @Transactional
    public SaleResponseDTO createSaleFromDTO(SaleCreateDTO dto) throws JsonProcessingException {

        System.out.println("data from sale = " + objectMapper.writeValueAsString(dto));

        if (dto.getItems() == null || dto.getItems().isEmpty()) {
            throw new IllegalArgumentException("Sale must contain at least one item");
        }

        Sale sale = new Sale();
        sale.setDate(LocalDate.now());
        sale.setPayment_date(LocalDate.now());
        sale.setInvoiceNumber(generateNextInvoiceNumber());

        // Set initial values from DTO or defaults
        String payment_mode = Optional.ofNullable(dto.getPayment_mode()).orElse("CASH");
        double freight = Optional.ofNullable(dto.getFreight_charges()).orElse(0.0);
        double roundoff = Optional.ofNullable(dto.getRound_off()).orElse(0.0);
        double totalpaid = Optional.ofNullable(dto.getTotal_paid()).orElse(0.0);

        sale.setPayment_mode(payment_mode);
        sale.setFreight_charges(freight);
        sale.setRound_off(roundoff);
        sale.setTotal_paid(totalpaid);

        // Fetch Customer
        Customer customer = customerRepository.findById(dto.getCustomer())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        sale.setCustomer(customer);

        // Fetch Doctor if provided
        if (dto.getDoctor() != null) {
            sale.setDoctor(doctorRepository.findById(dto.getDoctor())
                    .orElseThrow(() -> new RuntimeException("Doctor not found")));
        }

        // GST Region Logic
        StoreAddress storeAddress = storeAddressService.getStoreAddress();
        String customerState = customer.getState() != null ? customer.getState().trim() : "";
        String storeState = (storeAddress != null && storeAddress.getState() != null)
                ? storeAddress.getState().trim() : "";
        boolean isSameState = !customerState.isEmpty() && customerState.equalsIgnoreCase(storeState);

        // Calculation Variables
        List<SaleItem> items = new ArrayList<>();
        double subTotal = 0.0;
        double totalCgst = 0.0, totalSgst = 0.0, totalIgst = 0.0;
        double grandTotal = 0.0;
        double totalDiscountAmount = 0.0;

        // Iterate items
        for (SaleItemCreateDTO itemDTO : dto.getItems()) {
            Products product = productRepository.findById(itemDTO.getProduct())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            int quantity = Optional.ofNullable(itemDTO.getQuantity()).orElse(00);
            double mrp = Optional.ofNullable(itemDTO.getMrp()).orElse(product.getMrp());
            double discountPercent = Optional.ofNullable(product.getDiscountPercent()).orElse(0.0);
            double cgst = Optional.ofNullable(product.getCgstPercent()).orElse(0.0);
            double sgst = Optional.ofNullable(product.getSgstPercent()).orElse(0.0);
            double igst = Optional.ofNullable(product.getIgstPercent()).orElse(0.0);
            boolean isTaxInclusive = Boolean.TRUE.equals(product.getIsTaxInclusive());

            double grossAmount = mrp * quantity;
            double discountAmount = grossAmount * discountPercent / 100.0;
            double taxableAmount = grossAmount - discountAmount;
            totalDiscountAmount += discountAmount;

            double baseAmount;
            double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;

            if (isTaxInclusive) {
                if (isSameState) {
                    double totalTaxPercent = cgst + sgst;
                    baseAmount = taxableAmount / (1 + totalTaxPercent / 100.0);
                    cgstAmount = baseAmount * cgst / 100.0;
                    sgstAmount = baseAmount * sgst / 100.0;
                } else {
                    baseAmount = taxableAmount / (1 + igst / 100.0);
                    igstAmount = baseAmount * igst / 100.0;
                }
                subTotal += grossAmount;  // tax already included
                grandTotal += grossAmount;
            } else {
                baseAmount = taxableAmount;
                if (isSameState) {
                    cgstAmount = baseAmount * cgst / 100.0;
                    sgstAmount = baseAmount * sgst / 100.0;
                } else {
                    igstAmount = baseAmount * igst / 100.0;
                }
                subTotal += baseAmount;
                grandTotal += baseAmount + cgstAmount + sgstAmount + igstAmount;
            }

            totalCgst += cgstAmount;
            totalSgst += sgstAmount;
            totalIgst += igstAmount;

            double itemTotal = baseAmount + cgstAmount + sgstAmount + igstAmount;

            SaleItem item = new SaleItem();
            item.setSale(sale);
            item.setProduct(product);
            item.setBatch_no(product.getBatchNo());
            item.setHsn_code(product.getHsnCode());
            item.setUnit(itemDTO.getUnit());
            item.setMfg_date(product.getMfgDate());
            item.setExp_date(product.getExpDate());
            item.setQuantity(quantity);
            item.setFree_quantity(itemDTO.getFree_quantity());
            item.setMrp(mrp);
            item.setPrice_per_unit(product.getPricePerUnit());
            item.setDiscount_percentage(discountPercent);
            item.setDiscount_amount(discountAmount);
            item.setCgst_percentage(cgst);
            item.setCgst_amount(cgstAmount);
            item.setSgst_percentage(sgst);
            item.setSgst_amount(sgstAmount);
            item.setIgst_percentage(igst);
            item.setIgst_amount(igstAmount);
            item.setItemTotal(itemTotal);

            items.add(item);
        }

        // Final Totals
        grandTotal += freight + roundoff - totalDiscountAmount;
        double balance = grandTotal - totalpaid;

        sale.setSubTotal(subTotal);
        sale.setTotalCgst(totalCgst);
        sale.setTotalSgst(totalSgst);
        sale.setTotalIgst(totalIgst);
        sale.setTotalGst(totalCgst + totalSgst + totalIgst);
        sale.setBill_discount(totalDiscountAmount);
        sale.setGrandTotal(grandTotal);
        sale.setBalance(balance);
        sale.setItems(items);

        // Save and return
        Sale savedSale = saleRepository.save(sale);
        return new SaleResponseDTO(new SaleDTO(savedSale), new CustomerDTO(customer));
    }

    

    public Sale calculatetotals(SaleCalculationDTO dto, Long saleid) {
        Sale updatesale = saleRepository.findById(saleid)
                .orElseThrow(() -> new RuntimeException("SaleId not found"));

        double totalPaid = Optional.ofNullable(dto.getTotal_paid()).orElse(0.0);
        double freight = Optional.ofNullable(dto.getFreight_charges()).orElse(updatesale.getFreight_charges());

        double grandTotal = updatesale.getGrandTotal(); // already calculated during createSale
        double balance = grandTotal - totalPaid;

        updatesale.setTotal_paid(totalPaid);
        updatesale.setBalance(balance);
        updatesale.setFreight_charges(freight); // optional, if freight needs update

        Sale saved = saleRepository.save(updatesale);

        // Update customer opening balance
        double updatedOB = saved.getCustomer().getopening_balance() + grandTotal - totalPaid;
        saved.getCustomer().setopening_balance(updatedOB);

        receiptsService.createReceipt(saved.getId());
//        ReceiptPdfGenerator.generateReceiptPdf(saved);

        receiptPdfGenerator.generateReceiptPdf(saved); // ✅ use the instance

        
        return saleRepository.save(saved);
    }


//    public Sale calculatetotals(SaleCalculationDTO dto, Long saleid) throws JsonProcessingException {
//    	
//    	Sale updatesale = saleRepository.findById(saleid)
//    			.orElseThrow(() -> new RuntimeException("SaleId not found"));
//    	
//    
//    	
//    	if(dto.getTotal_gst() == null) {
//    		dto.setTotal_gst(0.0);
//    	}
//    	
//    	if(dto.getSub_total() == null) {
//    		dto.setSub_total(0.0);
//    	}
//    	
//        if(dto.getTotal_gst() != 0.0) {
//        	updatesale.setTotalGst(dto.getTotal_gst());
//        }
//        
//        if(dto.getBill_discount() == null) {
//        	dto.setBill_discount(0.0);
//        }
//        
//   
//        if(dto.getSub_total() != 0) {
//        	updatesale.setSubTotal(dto.getSub_total());
//        }
//        
//        double grandtotal = updatesale.getGrandTotal();
//        double subtotal = updatesale.getSubTotal();
//        double  totalgst = updatesale.getTotalGst();
//        double freightcharges = dto.getFreight_charges();
//        double Billdiscount = dto.getBill_discount();
//       
//        double balance = dto.getBalance();
//        double totalpaid = dto.getTotal_paid();
//
//
//
////        double grandtotal1 = grandtotal + freightcharges - Billdiscount;
////        System.out.println("Calculated Grand Total = " + grandtotal1);
//
//        double grandtotal1 = subtotal + freightcharges + totalgst - Billdiscount;
//        
//        balance = grandtotal1 - totalpaid;
//
//        
////        updatesale.setSubTotal(subtotal);
////        updatesale.setBalance(balance);
//        updatesale.setGrandTotal(grandtotal1);
//
//        updatesale.setTotalGst(totalgst);
//        updatesale.setBill_discount(Billdiscount);
//    	updatesale.setTotal_paid(dto.getTotal_paid());
//    	updatesale.setBalance(balance); 
//    	updatesale.setFreight_charges(dto.getFreight_charges());
//    	
//
//    	Sale updatesale1 = saleRepository.save(updatesale);
//    	
//    	double updatedasale2 = updatesale1.getCustomer().getopening_balance() + grandtotal1 ;
//    	
//    	double OB3 = updatedasale2 - totalpaid;
//    	
//        updatesale1.getCustomer().setopening_balance(OB3);
//        
//
//        receiptsService.createReceipt(updatesale1.getId());
//        
//        ReceiptPdfGenerator.generateReceiptPdf(updatesale1);
//    	
//    	return saleRepository.save(updatesale1);
//    }
// 

    public SaleDTO getSaleDTOById(Long id) {
        Optional<Sale> optionalSale = saleRepository.findById(id);
        if (optionalSale.isEmpty()) {
            return null;
        }

        Sale sale = optionalSale.get();
        SaleDTO dto = new SaleDTO();

        // Basic Sale Info
        dto.setId(sale.getId());
        dto.setDate(sale.getDate() != null ? sale.getDate().toString() : null);
        dto.setPayment_date(sale.getPayment_date() != null ? sale.getPayment_date().toString() : null);
        dto.setPayment_mode(sale.getPayment_mode());
        dto.setFreight_charges(sale.getFreight_charges());
        dto.setBill_discount(sale.getBill_discount());
        dto.setRound_off(sale.getRound_off());
        dto.setTotal_paid(sale.getTotal_paid());
        dto.setBalance(sale.getBalance());
        dto.setSubTotal(sale.getSubTotal());
        dto.setTotalGst(sale.getTotalGst());
        dto.setGrandTotal(sale.getGrandTotal());
        dto.setInvoiceNumber(sale.getInvoiceNumber());
        
        // Customer & Doctor
        if (sale.getCustomer() != null) {
            dto.setCustomerId(sale.getCustomer().getId());
        }
        if (sale.getDoctor() != null) {
            dto.setDoctorId(sale.getDoctor().getId());
        }

        // Sale Items with Product Details
        List<SaleItemDTO> itemDTOs = new ArrayList<>();
        for (SaleItem item : sale.getItems()) {
            SaleItemDTO itemDTO = new SaleItemDTO();

            itemDTO.setId(item.getId());
            itemDTO.setBatch_no(item.getBatch_no());
            itemDTO.setHsn_code(item.getHsn_code());
            itemDTO.setUnit(item.getUnit());
            itemDTO.setMfg_date(item.getMfg_date());
            itemDTO.setExp_date(item.getExp_date());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setFree_quantity(item.getFree_quantity());
            itemDTO.setPrice_per_unit(item.getPrice_per_unit());
            itemDTO.setMrp(item.getMrp());
            itemDTO.setDiscount_percentage(item.getDiscount_percentage());
            itemDTO.setDiscount_amount(item.getDiscount_amount());
            itemDTO.setCgst_percentage(item.getCgst_percentage());
            itemDTO.setCgst_amount(item.getCgst_amount());
            itemDTO.setSgst_percentage(item.getSgst_percentage());
            itemDTO.setSgst_amount(item.getSgst_amount());
            itemDTO.setIgst_percentage(item.getIgst_percentage());
            itemDTO.setIgst_amount(item.getIgst_amount());
            
            // Set Product ID
            if (item.getProduct() != null) {
                Products product = item.getProduct();
                itemDTO.setProduct(product);

                // EXTRA: Send these for display (frontend will not POST these back)
                itemDTO.setProductName(product.getName());
                itemDTO.setManufacturer(product.getManufacturer());
                itemDTO.setCategory(product.getCategory());
                itemDTO.setIsTaxInclusive(product.getIsTaxInclusive());
                itemDTO.setCgstPercent(product.getCgstPercent());
                itemDTO.setSgstPercent(product.getSgstPercent());
                itemDTO.setIgstPercent(product.getIgstPercent());
                itemDTO.setDiscountPercent(product.getDiscountPercent());
                
                
            }

            itemDTOs.add(itemDTO);
            
        }
        
        dto.setItems(itemDTOs);
        return dto;
    }
    
    public String generateNextInvoiceNumber() {
        String lastInvoice = saleRepository.findLastInvoiceNumber(); // should return like "INV-20250025"
        String prefix = "INV-";
        long base = 20250000;

        if (lastInvoice != null && lastInvoice.startsWith(prefix)) {
            try {
                long lastNum = Long.parseLong(lastInvoice.substring(prefix.length()));
                return prefix + (lastNum + 1);
            } catch (NumberFormatException e) {
                // Corrupted last invoice number, fallback
                return prefix + (base + 1);
            }
        } else {
            // No previous invoice found
            return prefix + (base + 1);
        }
    }

}



//public SaleResponseDTO createSaleFromDTO(SaleDTO dto) {
//Sale sale;
//
//// 1. Create or fetch Sale
//if (dto.getId() != null) {
//  sale = saleRepository.findById(dto.getId())
//          .orElseThrow(() -> new IllegalArgumentException("Sale not found for id: " + dto.getId()));
//} else {
//  sale = new Sale();
//}
//
//// 2. Auto-set sale date
//if (dto.getDate() != null && !dto.getDate().isEmpty()) {
//  try {
//      sale.setDate(LocalDate.parse(dto.getDate()));
//  } catch (Exception e) {
//      sale.setDate(LocalDate.now()); // fallback
//  }
//} else {
//  sale.setDate(LocalDate.now());
//}
//
//// 3. Auto-set payment date
//if (dto.getPayment_date() != null && !dto.getPayment_date().isEmpty()) {
//  try {
//      sale.setPayment_date(LocalDate.parse(dto.getPayment_date()));
//  } catch (Exception e) {
//      sale.setPayment_date(LocalDate.now());
//  }
//} else {
//  sale.setPayment_date(LocalDate.now());
//}
//
//// 4. Set other sale fields
//sale.setPayment_mode(dto.getPayment_mode());
//sale.setFreight_charges(Optional.ofNullable(dto.getFreight_charges()).orElse(0.0));
//sale.setBill_discount(Optional.ofNullable(dto.getBill_discount()).orElse(0.0));
//sale.setRound_off(Optional.ofNullable(dto.getRound_off()).orElse(0.0));
//sale.setTotal_paid(Optional.ofNullable(dto.getTotal_paid()).orElse(0.0));
//sale.setBalance(Optional.ofNullable(dto.getBalance()).orElse(0.0));
//sale.setSubTotal(Optional.ofNullable(dto.getSubTotal()).orElse(0.0));
//sale.setTotalGst(Optional.ofNullable(dto.getTotalGst()).orElse(0.0));
//sale.setGrandTotal(Optional.ofNullable(dto.getGrandTotal()).orElse(0.0));
//
//// 5. Auto-generate invoice number if not provided
//if (dto.getInvoiceNumber() == null || dto.getInvoiceNumber().isEmpty()) {
//  String lastInvoice = saleRepository.findLastInvoiceNumber(); // Custom method
//  String newInvoice;
//  if (lastInvoice != null && lastInvoice.matches("\\d+")) {
//      long next = Long.parseLong(lastInvoice) + 1;
//      newInvoice = String.valueOf(next);
//  } else {
//      newInvoice = "1000";
//  }
//  sale.setInvoiceNumber(newInvoice);
//} else {
//  sale.setInvoiceNumber(dto.getInvoiceNumber());
//}
//
//// 6. Set Customer (Required)
//if (dto.getCustomer() == null) {
//  throw new IllegalArgumentException("Customer ID is required");
//}
//
//Customer customer = customerRepository.findById(dto.getCustomer())
//      .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + dto.getCustomer()));
//sale.setCustomer(customer);
//
//// 7. Set Doctor (optional)
//if (dto.getDoctor() != null) {
//  sale.setDoctor(doctorRepository.findById(dto.getDoctor())
//          .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + dto.getDoctor())));
//}
//
//// 8. Tax location logic
//StoreAddress storeAddress = storeAddressService.getStoreAddress();
//String storeState = storeAddress != null && storeAddress.getState() != null
//      ? storeAddress.getState().trim()
//      : "";
//String customerState = customer.getState() != null ? customer.getState().trim() : "";
//boolean isSameState = storeState.equalsIgnoreCase(customerState);
//
//// 9. Process Sale Items
//List<SaleItem> items = new ArrayList<>();
//
//if (dto.getItems() != null && !dto.getItems().isEmpty()) {
//  for (SaleItemDTO itemDTO : dto.getItems()) {
//      if (itemDTO == null) continue;
//
//      Long productId = itemDTO.getProduct();
//      if (productId == null) {
//          throw new IllegalArgumentException("Product ID in SaleItem cannot be null");
//      }
//
//      Products product = productRepository.findById(productId)
//              .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + productId));
//
//      SaleItem item = new SaleItem();
//      item.setSale(sale);
//      item.setProduct(product);
//      item.setBatch_no(itemDTO.getBatch_no());
//      item.setHsn_code(itemDTO.getHsn_code());
//      item.setUnit(itemDTO.getUnit());
//      item.setMfg_date(itemDTO.getMfg_date());
//      item.setExp_date(itemDTO.getExp_date());
//      item.setQuantity(Optional.ofNullable(itemDTO.getQuantity()).orElse(0));
//      item.setFree_quantity(Optional.ofNullable(itemDTO.getFree_quantity()).orElse(0));
//
//      double quantity = Optional.ofNullable(itemDTO.getQuantity()).map(Integer::doubleValue).orElse(0.0);
//      double mrp = Optional.ofNullable(itemDTO.getMrp()).orElse(Optional.ofNullable(product.getMrp()).orElse(0.0));
//      item.setMrp(mrp);
//
//      // You may still want to store price_per_unit for info, but calculations will be on MRP
//      item.setPrice_per_unit(Optional.ofNullable(itemDTO.getPrice_per_unit()).orElse(0.0));
//
//      double discountPercent = Optional.ofNullable(product.getDiscountPercent()).orElse(0.0);
//      double discountAmount = (mrp * discountPercent / 100.0) * quantity;
//
//      item.setDiscount_percentage(discountPercent);
//      item.setDiscount_amount(discountAmount);
//
//      double taxableAmount = (mrp * quantity) - discountAmount;
//
//
//      // Tax calculation
//      double cgst = Optional.ofNullable(product.getCgstPercent()).orElse(0.0);
//      double sgst = Optional.ofNullable(product.getSgstPercent()).orElse(0.0);
//      double igst = Optional.ofNullable(product.getIgstPercent()).orElse(0.0);
//      boolean isTaxInclusive = Boolean.TRUE.equals(product.getIsTaxInclusive());
//
//      double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;
//
//      if (isTaxInclusive) {
//          double divisor = 100 + (isSameState ? (cgst + sgst) : igst);
//          double baseAmount = taxableAmount * 100 / divisor;
//          taxableAmount = baseAmount;
//
//          if (isSameState) {
//              cgstAmount = baseAmount * cgst / 100.0;
//              sgstAmount = baseAmount * sgst / 100.0;
//          } else {
//              igstAmount = baseAmount * igst / 100.0;
//          }
//      } else {
//          if (isSameState) {
//              cgstAmount = taxableAmount * cgst / 100.0;
//              sgstAmount = taxableAmount * sgst / 100.0;
//          } else {
//              igstAmount = taxableAmount * igst / 100.0;
//          }
//      }
//
//      item.setCgst_percentage(cgst);
//      item.setSgst_percentage(sgst);
//      item.setIgst_percentage(igst);
//      item.setCgst_amount(cgstAmount);
//      item.setSgst_amount(sgstAmount);
//      item.setIgst_amount(igstAmount);
//
//      items.add(item);
//  }
//}
//
//double subTotal = 0.0;
//double totalCgst = 0.0;
//double totalSgst = 0.0;
//double totalIgst = 0.0;
//
//for (SaleItem item : items) {
//  double itemTaxable = (item.getPrice_per_unit() * item.getQuantity()) - item.getDiscount_amount();
//  subTotal += itemTaxable;
//  totalCgst += Optional.ofNullable(item.getCgst_amount()).orElse(0.0);
//  totalSgst += Optional.ofNullable(item.getSgst_amount()).orElse(0.0);
//  totalIgst += Optional.ofNullable(item.getIgst_amount()).orElse(0.0);
//}
//
//double totalGst = totalCgst + totalSgst + totalIgst;
//double freight = Optional.ofNullable(sale.getFreight_charges()).orElse(0.0);
//double discount = Optional.ofNullable(sale.getBill_discount()).orElse(0.0);
//double roundOff = Optional.ofNullable(sale.getRound_off()).orElse(0.0);
//double grandTotal = subTotal + totalGst + freight - discount + roundOff;
//
//sale.setSubTotal(subTotal);
//sale.setTotalGst(totalGst);
//sale.setGrandTotal(grandTotal);
//
//sale.setItems(items); // Final assignment of items after calculations
//
//
//// 10. Save Sale
//Sale savedSale = saleRepository.save(sale);
//
//// 11. Update Customer due balance
//double previousDue = Optional.ofNullable(customer.getDueBalance()).orElse(0.0);
//double currentDue = Optional.ofNullable(savedSale.getBalance()).orElse(0.0);
//customer.setDueBalance(previousDue + currentDue);
//customerRepository.save(customer);
//
//// 12. Return DTO
//SaleDTO saleDTO = new SaleDTO(savedSale);
//CustomerDTO customerDTO = new CustomerDTO(customer);
//return new SaleResponseDTO(saleDTO, customerDTO);
//}
//
//public Sale updateSale(Long id, SaleDTO dto) {
//Sale sale = saleRepository.findById(id)
//      .orElseThrow(() -> new RuntimeException("Sale not found"));
//
//// Parse dates
//try {
//  if (dto.getDate() != null && !dto.getDate().isEmpty()) {
//      sale.setDate(LocalDate.parse(dto.getDate()));
//  }
//  if (dto.getPayment_date() != null && !dto.getPayment_date().isEmpty()) {
//      sale.setPayment_date(LocalDate.parse(dto.getPayment_date()));
//  }
//} catch (DateTimeParseException e) {
//  throw new IllegalArgumentException("Invalid date format");
//}
//
//sale.setPayment_mode(dto.getPayment_mode());
//sale.setFreight_charges(Optional.ofNullable(dto.getFreight_charges()).orElse(0.0));
//sale.setBill_discount(Optional.ofNullable(dto.getBill_discount()).orElse(0.0));
//sale.setRound_off(Optional.ofNullable(dto.getRound_off()).orElse(0.0));
//sale.setTotal_paid(Optional.ofNullable(dto.getTotal_paid()).orElse(0.0));
//
//// Set customer and doctor
//Customer customer = customerRepository.findById(dto.getCustomer())
//      .orElseThrow(() -> new RuntimeException("Customer not found"));
//sale.setCustomer(customer);
//
//if (dto.getDoctor() != null) {
//  sale.setDoctor(doctorRepository.findById(dto.getDoctor())
//          .orElseThrow(() -> new RuntimeException("Doctor not found")));
//} else {
//  sale.setDoctor(null);
//}
//
//// Remove old items
//List<SaleItem> oldItems = sale.getItems();
//if (oldItems != null && !oldItems.isEmpty()) {
//  saleItemRepository.deleteAll(oldItems);
//  sale.getItems().clear();
//}
//
//// Handle null item list gracefully
//if (dto.getItems() == null || dto.getItems().isEmpty()) {
//  sale.setSubTotal(0.0);
//  sale.setTotalGst(0.0);
//  sale.setGrandTotal(0.0);
//  sale.setBalance(0.0);
//  sale.setItems(new ArrayList<>());
//  return saleRepository.save(sale);
//}
//
//// Tax config
//StoreAddress storeAddress = storeAddressService.getStoreAddress();
//String storeState = storeAddress != null && storeAddress.getState() != null ? storeAddress.getState().trim() : "";
//String customerState = customer.getState() != null ? customer.getState().trim() : "";
//boolean isSameState = storeState.equalsIgnoreCase(customerState);
//
//// Prepare updated items
//List<SaleItem> updatedItems = new ArrayList<>();
//double subTotal = 0.0, totalCgst = 0.0, totalSgst = 0.0, totalIgst = 0.0;
//
//for (SaleItemDTO itemDTO : dto.getItems()) {
//  if (itemDTO.getProduct() == null) {
//      throw new IllegalArgumentException("Product ID is missing in SaleItem");
//  }
//
//  Products product = productRepository.findById(itemDTO.getProduct())
//          .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + itemDTO.getProduct()));
//
//  SaleItem item = new SaleItem();
//  item.setSale(sale);
//  item.setProduct(product);
//  item.setBatch_no(itemDTO.getBatch_no());
//  item.setHsn_code(itemDTO.getHsn_code());
//  item.setUnit(itemDTO.getUnit());
//  item.setMfg_date(itemDTO.getMfg_date());
//  item.setExp_date(itemDTO.getExp_date());
//  item.setQuantity(Optional.ofNullable(itemDTO.getQuantity()).orElse(0));
//  item.setFree_quantity(Optional.ofNullable(itemDTO.getFree_quantity()).orElse(0));
//
//  double quantity = Optional.ofNullable(itemDTO.getQuantity()).map(Integer::doubleValue).orElse(0.0);
//  double price = Optional.ofNullable(itemDTO.getPrice_per_unit()).orElse(0.0);
//  double mrp = Optional.ofNullable(itemDTO.getMrp()).orElse(0.0);
//  double discountPercent = Optional.ofNullable(product.getDiscountPercent()).orElse(0.0);
//  double discountAmount = (price * quantity * discountPercent) / 100.0;
//
//  item.setPrice_per_unit(price);
//  item.setMrp(mrp);
//  item.setDiscount_percentage(discountPercent);
//  item.setDiscount_amount(discountAmount);
//
//  double taxableAmount = (price * quantity) - discountAmount;
//
//  // Tax calculation
//  double cgst = Optional.ofNullable(product.getCgstPercent()).orElse(0.0);
//  double sgst = Optional.ofNullable(product.getSgstPercent()).orElse(0.0);
//  double igst = Optional.ofNullable(product.getIgstPercent()).orElse(0.0);
//  boolean isTaxInclusive = Boolean.TRUE.equals(product.getIsTaxInclusive());
//
//  double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;
//
//  if (isTaxInclusive) {
//      double divisor = 100 + (isSameState ? (cgst + sgst) : igst);
//      double baseAmount = taxableAmount * 100 / divisor;
//      taxableAmount = baseAmount;
//
//      if (isSameState) {
//          cgstAmount = baseAmount * cgst / 100.0;
//          sgstAmount = baseAmount * sgst / 100.0;
//      } else {
//          igstAmount = baseAmount * igst / 100.0;
//      }
//  } else {
//      if (isSameState) {
//          cgstAmount = taxableAmount * cgst / 100.0;
//          sgstAmount = taxableAmount * sgst / 100.0;
//      } else {
//          igstAmount = taxableAmount * igst / 100.0;
//      }
//  }
//
//  item.setCgst_percentage(cgst);
//  item.setSgst_percentage(sgst);
//  item.setIgst_percentage(igst);
//  item.setCgst_amount(cgstAmount);
//  item.setSgst_amount(sgstAmount);
//  item.setIgst_amount(igstAmount);
//
//  updatedItems.add(item);
//
//  subTotal += taxableAmount;
//  totalCgst += cgstAmount;
//  totalSgst += sgstAmount;
//  totalIgst += igstAmount;
//}
//
//double freight = Optional.ofNullable(sale.getFreight_charges()).orElse(0.0);
//double billDiscount = Optional.ofNullable(sale.getBill_discount()).orElse(0.0);
//double roundOff = Optional.ofNullable(sale.getRound_off()).orElse(0.0);
//double totalGst = totalCgst + totalSgst + totalIgst;
//double grandTotal = subTotal + totalGst + freight - billDiscount + roundOff;
//double totalPaid = Optional.ofNullable(sale.getTotal_paid()).orElse(0.0);
//double balance = grandTotal - totalPaid;
//
//// Set calculated fields
//sale.setItems(updatedItems);
//sale.setSubTotal(subTotal);
//sale.setTotalGst(totalGst);
//sale.setGrandTotal(grandTotal);
//sale.setBalance(balance);
//
//// Update customer due
//double previousDue = Optional.ofNullable(customer.getDueBalance()).orElse(0.0);
//customer.setDueBalance(previousDue + balance);
//customerRepository.save(customer);
//
//return saleRepository.save(sale);
//}



//
//public SaleResponseDTO createSaleFromDTO(SaleDTO dto) {
//Sale sale = new Sale();
//
//// Set sale and payment dates
//sale.setDate(LocalDate.now());
//sale.setPayment_date(LocalDate.now());
//
//sale.setPayment_mode(dto.getPayment_mode());
//sale.setFreight_charges(Optional.ofNullable(dto.getFreight_charges()).orElse(0.0));
//sale.setBill_discount(Optional.ofNullable(dto.getBill_discount()).orElse(0.0));
//sale.setRound_off(Optional.ofNullable(dto.getRound_off()).orElse(0.0));
//sale.setTotal_paid(Optional.ofNullable(dto.getTotal_paid()).orElse(0.0));
//sale.setBalance(Optional.ofNullable(dto.getBalance()).orElse(0.0));
//
//// Auto-invoice number
//sale.setInvoiceNumber(generateNextInvoiceNumber());
//
//
//// Set customer
//Customer customer = customerRepository.findById(dto.getCustomer())
//      .orElseThrow(() -> new RuntimeException("Customer not found"));
//sale.setCustomer(customer);
//
//// Optional doctor
//if (dto.getDoctor() != null) {
//  sale.setDoctor(doctorRepository.findById(dto.getDoctor())
//          .orElseThrow(() -> new RuntimeException("Doctor not found")));
//}
//
//StoreAddress storeAddress = storeAddressService.getStoreAddress();
//boolean isSameState = storeAddress != null &&
//      storeAddress.getState().equalsIgnoreCase(customer.getState());
//
//List<SaleItem> items = new ArrayList<>();
//double subTotal = 0.0, totalCgst = 0.0, totalSgst = 0.0, totalIgst = 0.0;
//
//for (SaleItemDTO itemDTO : dto.getItems()) {
//  Products product = productRepository.findById(itemDTO.getProduct())
//          .orElseThrow(() -> new RuntimeException("Product not found"));
//
//  double quantity = Optional.ofNullable(itemDTO.getQuantity()).map(Integer::doubleValue).orElse(0.0);
//  double mrp = Optional.ofNullable(itemDTO.getMrp()).orElse(Optional.ofNullable(product.getMrp()).orElse(0.0));
//  double discountPercent = Optional.ofNullable(product.getDiscountPercent()).orElse(0.0);
//  double discountAmount = (mrp * discountPercent / 100.0) * quantity;
//  double taxableAmount = (mrp * quantity) - discountAmount;
//
//  double cgst = Optional.ofNullable(product.getCgstPercent()).orElse(0.0);
//  double sgst = Optional.ofNullable(product.getSgstPercent()).orElse(0.0);
//  double igst = Optional.ofNullable(product.getIgstPercent()).orElse(0.0);
//  boolean isTaxInclusive = Boolean.TRUE.equals(product.getIsTaxInclusive());
//
//  double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;
//
//  if (isTaxInclusive) {
//      double divisor = 100 + (isSameState ? (cgst + sgst) : igst);
//      double baseAmount = taxableAmount * 100 / divisor;
//      taxableAmount = baseAmount;
//      if (isSameState) {
//          cgstAmount = baseAmount * cgst / 100.0;
//          sgstAmount = baseAmount * sgst / 100.0;
//      } else {
//          igstAmount = baseAmount * igst / 100.0;
//      }
//  } else {
//      if (isSameState) {
//          cgstAmount = taxableAmount * cgst / 100.0;
//          sgstAmount = taxableAmount * sgst / 100.0;
//      } else {
//          igstAmount = taxableAmount * igst / 100.0;
//      }
//  }
//
//  SaleItem item = new SaleItem();
//  item.setSale(sale);
//  item.setProduct(product);
//  item.setBatch_no(itemDTO.getBatch_no());
//  item.setHsn_code(itemDTO.getHsn_code());
//  item.setUnit(itemDTO.getUnit());
//  item.setMfg_date(itemDTO.getMfg_date());
//  item.setExp_date(itemDTO.getExp_date());
//  item.setQuantity(itemDTO.getQuantity());
//  item.setFree_quantity(itemDTO.getFree_quantity());
//  item.setMrp(mrp);
//  item.setPrice_per_unit(itemDTO.getPrice_per_unit()); // for reference
//  item.setDiscount_percentage(discountPercent);
//  item.setDiscount_amount(discountAmount);
//  item.setCgst_percentage(cgst);
//  item.setCgst_amount(cgstAmount);
//  item.setSgst_percentage(sgst);
//  item.setSgst_amount(sgstAmount);
//  item.setIgst_percentage(igst);
//  item.setIgst_amount(igstAmount);
//
//  subTotal += taxableAmount;
//  totalCgst += cgstAmount;
//  totalSgst += sgstAmount;
//  totalIgst += igstAmount;
//
//  items.add(item);
//}
//
//double freight = Optional.ofNullable(sale.getFreight_charges()).orElse(0.0);
//double discount = Optional.ofNullable(sale.getBill_discount()).orElse(0.0);
//double roundOff = Optional.ofNullable(sale.getRound_off()).orElse(0.0);
//double totalGst = totalCgst + totalSgst + totalIgst;
//double grandTotal = subTotal + totalGst + freight - discount + roundOff;
//
//sale.setSubTotal(subTotal);
//sale.setTotalGst(totalGst);
//sale.setGrandTotal(grandTotal);
//sale.setItems(items);
//
//Sale savedSale = saleRepository.save(sale);
//
//// Update customer due
//customer.setDueBalance(Optional.ofNullable(customer.getDueBalance()).orElse(0.0)
//      + Optional.ofNullable(savedSale.getBalance()).orElse(0.0));
//customerRepository.save(customer);
//
//return new SaleResponseDTO(new SaleDTO(savedSale), new CustomerDTO(customer));
//}
//
//
//@Transactional
//public SaleResponseDTO updateSale(Long id, SaleDTO dto) {
//Sale existingSale = saleRepository.findById(id)
//      .orElseThrow(() -> new RuntimeException("Sale not found"));
//
//existingSale.setPayment_mode(dto.getPayment_mode());
//existingSale.setFreight_charges(Optional.ofNullable(dto.getFreight_charges()).orElse(0.0));
//existingSale.setBill_discount(Optional.ofNullable(dto.getBill_discount()).orElse(0.0));
//existingSale.setRound_off(Optional.ofNullable(dto.getRound_off()).orElse(0.0));
//existingSale.setTotal_paid(Optional.ofNullable(dto.getTotal_paid()).orElse(0.0));
//existingSale.setBalance(Optional.ofNullable(dto.getBalance()).orElse(0.0));
//
//Customer customer = customerRepository.findById(dto.getCustomer())
//      .orElseThrow(() -> new RuntimeException("Customer not found"));
//existingSale.setCustomer(customer);
//
//if (dto.getDoctor() != null) {
//  existingSale.setDoctor(
//      doctorRepository.findById(dto.getDoctor())
//          .orElseThrow(() -> new RuntimeException("Doctor not found"))
//  );
//}
//
//StoreAddress storeAddress = storeAddressService.getStoreAddress();
//boolean isSameState = storeAddress != null &&
//      storeAddress.getState().equalsIgnoreCase(customer.getState());
//
//List<SaleItem> updatedItems = new ArrayList<>();
//double subTotal = 0.0, totalCgst = 0.0, totalSgst = 0.0, totalIgst = 0.0;
//
//List<SaleItemDTO> incomingItems = dto.getItems();
//if (incomingItems != null && !incomingItems.isEmpty()) {
//  saleItemRepository.deleteAllBySale(existingSale);
//
//  for (SaleItemDTO itemDTO : incomingItems) {
//      Products product = productRepository.findById(itemDTO.getProduct())
//              .orElseThrow(() -> new RuntimeException("Product not found"));
//
//      double quantity = Optional.ofNullable(itemDTO.getQuantity()).map(Integer::doubleValue).orElse(0.0);
//      double mrp = Optional.ofNullable(itemDTO.getMrp()).orElse(Optional.ofNullable(product.getMrp()).orElse(0.0));
//
//      // Log if MRP is 0
//      if (mrp == 0.0) {
//          System.err.println("MRP is 0 for product ID: " + product.getId());
//      }
//
//      double discountPercent = Optional.ofNullable(product.getDiscountPercent()).orElse(0.0);
//      double discountAmount = (mrp * discountPercent / 100.0) * quantity;
//      double taxableAmount = (mrp * quantity) - discountAmount;
//
//      double cgst = Optional.ofNullable(product.getCgstPercent()).orElse(0.0);
//      double sgst = Optional.ofNullable(product.getSgstPercent()).orElse(0.0);
//      double igst = Optional.ofNullable(product.getIgstPercent()).orElse(0.0);
//      boolean isTaxInclusive = Boolean.TRUE.equals(product.getIsTaxInclusive());
//
//      double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;
//
//      if (isTaxInclusive) {
//          double divisor = 100 + (isSameState ? (cgst + sgst) : igst);
//          double baseAmount = taxableAmount * 100 / divisor;
//          taxableAmount = baseAmount;
//
//          if (isSameState) {
//              cgstAmount = baseAmount * cgst / 100.0;
//              sgstAmount = baseAmount * sgst / 100.0;
//          } else {
//              igstAmount = baseAmount * igst / 100.0;
//          }
//      } else {
//          if (isSameState) {
//              cgstAmount = taxableAmount * cgst / 100.0;
//              sgstAmount = taxableAmount * sgst / 100.0;
//          } else {
//              igstAmount = taxableAmount * igst / 100.0;
//          }
//      }
//
//      SaleItem item = new SaleItem();
//      item.setSale(existingSale);
//      item.setProduct(product);
//      item.setBatch_no(itemDTO.getBatch_no());
//      item.setHsn_code(itemDTO.getHsn_code());
//      item.setUnit(itemDTO.getUnit());
//      item.setMfg_date(itemDTO.getMfg_date());
//      item.setExp_date(itemDTO.getExp_date());
//      item.setQuantity(itemDTO.getQuantity());
//      item.setFree_quantity(itemDTO.getFree_quantity());
//      item.setMrp(mrp);
//      item.setPrice_per_unit(itemDTO.getPrice_per_unit());
//      item.setDiscount_percentage(discountPercent);
//      item.setDiscount_amount(discountAmount);
//      item.setCgst_percentage(cgst);
//      item.setCgst_amount(cgstAmount);
//      item.setSgst_percentage(sgst);
//      item.setSgst_amount(sgstAmount);
//      item.setIgst_percentage(igst);
//      item.setIgst_amount(igstAmount);
//
//      updatedItems.add(item);
//
//      subTotal += taxableAmount;
//      totalCgst += cgstAmount;
//      totalSgst += sgstAmount;
//      totalIgst += igstAmount;
//  }
//
//  existingSale.setItems(updatedItems);
//}
//
//double freight = Optional.ofNullable(existingSale.getFreight_charges()).orElse(0.0);
//double discount = Optional.ofNullable(existingSale.getBill_discount()).orElse(0.0);
//double roundOff = Optional.ofNullable(existingSale.getRound_off()).orElse(0.0);
//double totalGst = totalCgst + totalSgst + totalIgst;
//double grandTotal = subTotal + totalGst + freight - discount + roundOff;
//
//existingSale.setSubTotal(subTotal);
//existingSale.setTotalGst(totalGst);
//existingSale.setGrandTotal(grandTotal);
//
//Sale saved = saleRepository.save(existingSale);
//
//customer.setDueBalance(Optional.ofNullable(customer.getDueBalance()).orElse(0.0)
//      + Optional.ofNullable(saved.getBalance()).orElse(0.0));
//customerRepository.save(customer);
//
//return new SaleResponseDTO(new SaleDTO(saved), new CustomerDTO(customer));
//}

//@Transactional
//public SaleResponseDTO updateSale(Long id, SaleDTO dto) {
//System.out.println("SHAIK JUNAID ANSARI3");
//Sale existingSale = saleRepository.findById(id)
//    .orElseThrow(() -> new RuntimeException("Sale not found"));
//
//System.out.println("PATCH update called for Sale id: " + id);
//
//existingSale.setPayment_mode(dto.getPayment_mode());
//existingSale.setFreight_charges(Optional.ofNullable(dto.getFreight_charges()).orElse(0.0));
//existingSale.setBill_discount(Optional.ofNullable(dto.getBill_discount()).orElse(0.0));
//existingSale.setRound_off(Optional.ofNullable(dto.getRound_off()).orElse(0.0));
//existingSale.setTotal_paid(Optional.ofNullable(dto.getTotal_paid()).orElse(0.0));
//existingSale.setBalance(Optional.ofNullable(dto.getBalance()).orElse(0.0));
//
//Customer customer = customerRepository.findById(dto.getCustomer())
//    .orElseThrow(() -> new RuntimeException("Customer not found"));
//existingSale.setCustomer(customer);
//
//if (dto.getDoctor() != null) {
//existingSale.setDoctor(doctorRepository.findById(dto.getDoctor())
//        .orElseThrow(() -> new RuntimeException("Doctor not found")));
//}
//
//StoreAddress storeAddress = storeAddressService.getStoreAddress();
//boolean isSameState = storeAddress != null &&
//    storeAddress.getState().equalsIgnoreCase(customer.getState());
//
//List<SaleItemDTO> incomingItems = dto.getItems();
//List<SaleItem> updatedItems = new ArrayList<>();
//double subTotal = 0.0, totalCgst = 0.0, totalSgst = 0.0, totalIgst = 0.0;
//
//if (incomingItems != null && !incomingItems.isEmpty()) {
//saleItemRepository.deleteAllBySale(existingSale);
//System.out.println("---- Processing Sale Items ----");
//
//for (SaleItemDTO itemDTO : incomingItems) {
//    Products product = productRepository.findById(itemDTO.getProduct())
//            .orElseThrow(() -> new RuntimeException("Product not found"));
//
//    double quantity = Optional.ofNullable(itemDTO.getQuantity()).map(Integer::doubleValue).orElse(0.0);
//    double mrp = Optional.ofNullable(itemDTO.getMrp()).orElse(Optional.ofNullable(product.getMrp()).orElse(0.0));
//    double pricePerUnit = Optional.ofNullable(itemDTO.getPrice_per_unit()).orElse(mrp);
//
//    double discountPercent = Optional.ofNullable(itemDTO.getDiscount_percentage()).orElse(0.0);
//    double cgst = Optional.ofNullable(itemDTO.getCgst_percentage()).orElse(0.0);
//    double sgst = Optional.ofNullable(itemDTO.getSgst_percentage()).orElse(0.0);
//    double igst = Optional.ofNullable(itemDTO.getIgst_percentage()).orElse(0.0);
//    boolean isTaxInclusive = Boolean.TRUE.equals(itemDTO.getIsTaxInclusive());
//
//    double grossAmount = pricePerUnit * quantity;
//    double discountAmount = grossAmount * discountPercent / 100.0;
//    double taxableAmount = grossAmount - discountAmount;
//
//    double baseAmount = taxableAmount;
//    double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;
//
//    if (isTaxInclusive) {
//        double divisor = 100 + (isSameState ? (cgst + sgst) : igst);
//        baseAmount = taxableAmount * 100 / divisor;
//        taxableAmount = baseAmount;
//    }
//
//    if (isSameState) {
//        cgstAmount = taxableAmount * cgst / 100.0;
//        sgstAmount = taxableAmount * sgst / 100.0;
//    } else {
//        igstAmount = taxableAmount * igst / 100.0;
//    }
//
//    SaleItem item = new SaleItem();
//    item.setSale(existingSale);
//    item.setProduct(product);
//    item.setBatch_no(itemDTO.getBatch_no());
//    item.setHsn_code(itemDTO.getHsn_code());
//    item.setUnit(itemDTO.getUnit());
//    item.setMfg_date(itemDTO.getMfg_date());
//    item.setExp_date(itemDTO.getExp_date());
//    item.setQuantity(itemDTO.getQuantity());
//    item.setFree_quantity(itemDTO.getFree_quantity());
//    item.setMrp(mrp);
//    item.setPrice_per_unit(pricePerUnit);
//    item.setDiscount_percentage(discountPercent);
//    item.setDiscount_amount(discountAmount);
//    item.setCgst_percentage(cgst);
//    item.setCgst_amount(cgstAmount);
//    item.setSgst_percentage(sgst);
//    item.setSgst_amount(sgstAmount);
//    item.setIgst_percentage(igst);
//    item.setIgst_amount(igstAmount);
//
//    subTotal += taxableAmount;
//    totalCgst += cgstAmount;
//    totalSgst += sgstAmount;
//    totalIgst += igstAmount;
//
//    updatedItems.add(item);
//}
//
//existingSale.setItems(updatedItems);
//existingSale.setSubTotal(subTotal);
//existingSale.setTotalCgst(totalCgst);
//existingSale.setTotalSgst(totalSgst);
//existingSale.setTotalIgst(totalIgst);
//existingSale.setTotalGst(totalCgst + totalSgst + totalIgst);
//
//double freight = Optional.ofNullable(existingSale.getFreight_charges()).orElse(0.0);
//double discount = Optional.ofNullable(existingSale.getBill_discount()).orElse(0.0);
//double roundOff = Optional.ofNullable(existingSale.getRound_off()).orElse(0.0);
//double grandTotal = subTotal + totalCgst + totalSgst + totalIgst + freight - discount + roundOff;
//existingSale.setGrandTotal(grandTotal);
//}
//
//Sale saved = saleRepository.save(existingSale);
//
//customer.setDueBalance(Optional.ofNullable(customer.getDueBalance()).orElse(0.0)
//    + Optional.ofNullable(saved.getBalance()).orElse(0.0));
//customerRepository.save(customer);
//
//return new SaleResponseDTO(new SaleDTO(saved), new CustomerDTO(customer));
//}

