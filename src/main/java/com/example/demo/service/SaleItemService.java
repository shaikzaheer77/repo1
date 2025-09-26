

package com.example.demo.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.SaleItemCreateDTO;
import com.example.demo.DTO.SaleItemDTO;
import com.example.demo.model.Customer;
import com.example.demo.model.Products;
import com.example.demo.model.Sale;
import com.example.demo.model.SaleItem;
import com.example.demo.model.StoreAddress;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.ProductsRepository;
import com.example.demo.repository.SaleItemRepository;
import com.example.demo.repository.SaleRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class SaleItemService {

    @Autowired
    private SaleItemRepository saleItemRepository;

    @Autowired
    private ProductsRepository productsRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private StoreAddressService storeAddressService;

    @Autowired
    private SaleRepository saleRepository;
    
    @Autowired
    private ObjectMapper objectMapper;

    
    @Transactional
    public SaleItem createSaleItem(SaleItemCreateDTO dto, Long saleId) throws JsonProcessingException {
    	System.out.println("data from sale item = "+ objectMapper.writeValueAsString(dto));
        if (saleId == null) {
            throw new IllegalArgumentException("Sale ID must not be null");
        }

        SaleItem item = new SaleItem();

        Sale saleOpt = saleRepository.findById(saleId)
        		.orElseThrow(() -> new RuntimeException("sale ID not found: " + saleId));
        
        Customer customer = saleOpt.getCustomer();
        
        System.out.println("customer balance :" +objectMapper.writeValueAsString(customer));

        if (dto.getProduct() == null) {
            throw new IllegalArgumentException("Product ID in SaleItemDTO must not be null");
        }
        

        Products productOpt = productsRepository.findById(dto.getProduct())
        		.orElseThrow(() -> new RuntimeException("product not found"));
        
        double dtoigst = 0;
        
        if(dto.getIgst_percentage() == null) {
        	dtoigst = 0.0;
        }
        
        double igst;
        if(dtoigst == 0) {
        	igst = productOpt.getIgstPercent();
        } else {
        	igst = dto.getIgst_percentage();	
        }
        
        Integer free_quantity = 0;
        
        if(dto.getFree_quantity() != null) {
        	free_quantity = dto.getFree_quantity();
        	}

        item.setSale(saleOpt);
        item.setProduct(productOpt);

        item.setHsn_code(productOpt.getHsnCode());
        item.setBatch_no(productOpt.getBatchNo());
        item.setUnit(dto.getUnit());
        item.setMfg_date(productOpt.getMfgDate());
        item.setExp_date(productOpt.getExpDate());

        item.setQuantity(dto.getQuantity());
        item.setFree_quantity(free_quantity);
        item.setPrice_per_unit(productOpt.getPricePerUnit());
        item.setMrp(productOpt.getMrp());

        item.setDiscount_percentage(productOpt.getDiscountPercent());
      
        
        
        StoreAddress storeAddress = storeAddressService.getStoreAddress();
        String customerState = customer.getState() != null ? customer.getState().trim() : "";
        String storeState = (storeAddress != null && storeAddress.getState() != null)
                ? storeAddress.getState().trim() : "";
        boolean isSameState = !customerState.isEmpty() && customerState.equalsIgnoreCase(storeState);
        
        double mrp = productOpt.getMrp();
        double quantity = dto.getQuantity();
        double discountPercent = productOpt.getDiscountPercent();
        double cgst = productOpt.getCgstPercent();
        double sgst = productOpt.getSgstPercent();
        
        
        boolean isTaxInclusive = Boolean.TRUE.equals(productOpt.getIsTaxInclusive());
        
        double grossAmount1 = mrp * quantity;
        double discountAmount = grossAmount1 * discountPercent / 100.0;
        double taxableAmount = grossAmount1 - discountAmount;
        
        saleOpt.setBill_discount(
        	    (saleOpt.getBill_discount() != null ? saleOpt.getBill_discount() : 0.0) + discountAmount
        	);

//        saleOpt.setBill_discount(saleOpt.getBill_discount() + discountAmount);

        // Tax calculations
        
        double baseAmount = taxableAmount;
        double cgstAmount = 0.0, sgstAmount = 0.0, igstAmount = 0.0;

        if (isTaxInclusive) {
            double divisor = 100 + (isSameState ? (cgst + sgst) : igst);
            baseAmount = taxableAmount * 100 / divisor;
            taxableAmount = baseAmount;
        }

        if (isSameState) {
            cgstAmount = baseAmount * cgst / 100.0;
            sgstAmount = baseAmount * sgst / 100.0;
        } else {
            igstAmount = baseAmount * igst / 100.0;
        }
        
        
        item.setCgst_percentage(productOpt.getCgstPercent());
        item.setSgst_percentage(productOpt.getSgstPercent());
        item.setDiscount_amount(discountAmount);
        
        item.setIgst_amount(igstAmount);
        item.setCgst_amount(cgstAmount);
        item.setSgst_amount(sgstAmount);
        item.setIgst_percentage(igst);
        

        double totalgst = cgstAmount + sgstAmount + igstAmount;
        System.out.println("ItemcgstAmount = " + cgstAmount +"ItemsgstAmount  =" + sgstAmount + "ItemigstAmount  = " + igstAmount);
        System.out.println("ItemTotalGst = " + totalgst);
     
        double itemgrandtotal = baseAmount + totalgst;
        System.out.println("itemgrandtotal = " + itemgrandtotal );
        
        item.setItemTotal(itemgrandtotal);
        System.out.println("itemtotal = " + itemgrandtotal );
        
        double gtotal = saleOpt.getGrandTotal();
        double stotal = saleOpt.getSubTotal();
        double totalg = saleOpt.getTotalGst();
        double atotal = stotal + itemgrandtotal;
        double ttotal = gtotal + itemgrandtotal;
        double totalgg = totalg + totalgst;
        
        saleOpt.setGrandTotal(ttotal);
        saleOpt.setSubTotal(stotal + grossAmount1);
        saleOpt.setTotalGst(totalgg);
        saleOpt.setTotalIgst(saleOpt.getTotalIgst() + igstAmount);
        saleOpt.setTotalCgst(saleOpt.getTotalCgst() + cgstAmount);
        saleOpt.setTotalSgst(saleOpt.getTotalSgst() + sgstAmount);
        Sale savedsale = saleRepository.save(saleOpt);
        
//        double newBalance = customer.getopening_balance() + itemgrandtotal;
//        customer.setopening_balance(newBalance);
//        customerRepository.save(customer);
        

        return saleItemRepository.save(item);
    }
   
public List<SaleItemDTO> getSaleItemsBySaleId(Long saleId) {
    Optional<Sale> saleOpt = saleRepository.findById(saleId);
    if (saleOpt.isEmpty()) {
        throw new RuntimeException("Sale ID not found: " + saleId);
    }

    List<SaleItem> items = saleItemRepository.findBySale(saleOpt.get());

    return items.stream().map(item -> {
        SaleItemDTO dto = new SaleItemDTO();
        dto.setId(item.getId());
        
        
        dto.setProduct(item.getProduct());
        dto.setHsn_code(item.getHsn_code());
        dto.setBatch_no(item.getBatch_no());
        dto.setUnit(item.getUnit());
        dto.setMfg_date(item.getProduct().getMfgDate());
        dto.setExp_date(item.getProduct().getExpDate());
        dto.setQuantity(item.getQuantity());
        dto.setFree_quantity(item.getFree_quantity());
        dto.setPrice_per_unit(item.getPrice_per_unit());
        dto.setMrp(item.getMrp());
        dto.setDiscount_percentage(item.getDiscount_percentage());
        System.out.println("Discountpercentage = "+item.getDiscount_percentage());
        
        dto.setDiscount_amount(item.getDiscount_amount());
        dto.setCgst_percentage(item.getCgst_percentage());
        dto.setCgst_amount(item.getCgst_amount());
        dto.setSgst_percentage(item.getSgst_percentage());
        dto.setSgst_amount(item.getSgst_amount());
        dto.setIgst_percentage(item.getIgst_percentage());
        dto.setIgst_amount(item.getIgst_amount());
        dto.setItemTotal(item.getItemTotal());
        return dto;
    }).toList();
}

    public void deleteSaleItem(Long id) {
    	
    	Sale existingsale = saleItemRepository.findSaleBySaleItemId(id);
    	
    	SaleItem existingsaleitem = saleItemRepository.findById(id).orElseThrow(() -> new RuntimeException("saleitem not found" + id));  
    	
    	Integer quantity = existingsaleitem.getQuantity();
    	Double mrp = existingsaleitem.getMrp();
    	Double itemdiscount = existingsaleitem.getDiscount_amount();
    	Double itemcgst = existingsaleitem.getCgst_amount();
    	Double itemsgst = existingsaleitem.getSgst_amount();
    	Double itemigst = existingsaleitem.getIgst_amount();
    	Double salegrandtotal = existingsale.getGrandTotal();
    	Customer customer = existingsale.getCustomer();
    	String custaddress = customer.getState();
    	Double totalgst;
    	
    	if(custaddress == "Andhra Pradesh") {
    		totalgst = itemcgst + itemsgst;
    	}else {
    		totalgst = itemigst;
    	}
    	
    	System.out.println("true or false = " + existingsaleitem.getProduct().getIsTaxInclusive());
    	System.out.println("totalgst = " + totalgst);
    	
    	if(existingsaleitem.getProduct().getIsTaxInclusive() == true) {
    		totalgst = 0.0;
    	}
    	
    	Double itemtotal = ((mrp * quantity) - itemdiscount) + totalgst;
    	
    	System.out.println("MRP =" +mrp+ "   QUANTITY =" +quantity+ "  ItemDiscount = "+ itemdiscount + "   TotalGst = "+ totalgst);
    	System.out.println("DitemTotal =" +itemtotal);
    	
    	
//    	Customer customer = customerRepository.findById(id).orElseThrow(() ->new RuntimeException("Customer not found"));
//    	
//    	Double cxopeningbalance = customer.getopening_balance();
    	
    	existingsale.setBill_discount(existingsale.getBill_discount() - itemdiscount);
    	existingsale.setTotalIgst(existingsale.getTotalIgst() - itemigst);
    	existingsale.setTotalCgst(existingsale.getTotalCgst() - itemcgst);
    	existingsale.setTotalSgst(existingsale.getTotalSgst() - itemsgst);
    	
    	
    	
    	Double newgrandtotal = salegrandtotal - itemtotal;
    	System.out.println("Dnewgrandtotal =" + newgrandtotal);
    	
    	existingsale.getCustomer().setopening_balance(customer.getopening_balance() - itemtotal);
    	existingsale.setGrandTotal(newgrandtotal);  
    	
    	saleRepository.save(existingsale);
        saleItemRepository.deleteById(id);
    }
    
    
    

    public Optional<SaleItem> getSaleItemById(Long id) {
        return saleItemRepository.findById(id);
    }
}
