package com.example.demo.service;

import com.example.demo.DTO.CartItemDTO;
import com.example.demo.DTO.CartItemResponseDTO;
import com.example.demo.DTO.ReceiptDTO;
import com.example.demo.DTO.ReceiptResponseDTO;
import com.example.demo.model.CartItem;
import com.example.demo.model.Product;
import com.example.demo.model.Receipt;
import com.example.demo.repository.ItemsRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ReceiptRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReceiptService {

    @Autowired
    private ReceiptRepository receiptRepository;
    
    @Autowired
    private ItemsRepository itemsRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    public Receipt createReceiptFromDTO(ReceiptDTO receiptDTO) {
        Receipt receipt = new Receipt();
        receipt.setCustomername(receiptDTO.getCustomername());
        receipt.setMobileno(receiptDTO.getMobileno());
        receipt.setSubTotal(0.0); 

        List<CartItem> cartItems = new ArrayList<>();

        for (CartItemDTO itemDTO : receiptDTO.getShopItems()) {
            CartItem cartItem = new CartItem();
            cartItem.setQuantity(itemDTO.getQuantity());

            
            Product product = productRepository.findById(itemDTO.getProduct())
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + itemDTO.getProduct()));

            cartItem.setProduct(product);
            cartItem.setReceipt(receipt); // Set back-reference

            int itemTotal = product.getProductprice() * cartItem.getQuantity();
            double discountAmount = itemTotal * product.getDiscount() / 100.0;
            double finalTotal = itemTotal - discountAmount;

            cartItem.setDiscountAmount(discountAmount);
            cartItem.setItemtotal(finalTotal);

            receipt.setSubTotal(receipt.getSubTotal() + finalTotal);
            cartItems.add(cartItem);
        }

        receipt.setShopItems(cartItems);

        return receiptRepository.save(receipt);
    }
    
    public List<ReceiptResponseDTO> getAllReceipts() {
        List<Receipt> receipts = receiptRepository.findAll();
        List<ReceiptResponseDTO> responseList = new ArrayList<>();

        for (Receipt receipt : receipts) {
            ReceiptResponseDTO responseDTO = new ReceiptResponseDTO();
            responseDTO.setId(receipt.getId());
            responseDTO.setCustomername(receipt.getCustomername());
            responseDTO.setMobileno(receipt.getMobileno());
            responseDTO.setSubTotal(receipt.getSubTotal());

            List<CartItemResponseDTO> cartItemDTOs = new ArrayList<>();
            for (CartItem item : receipt.getShopItems()) {
                CartItemResponseDTO itemDTO = new CartItemResponseDTO();
                itemDTO.setQuantity(item.getQuantity());
                itemDTO.setItemtotal(item.getItemtotal());
                itemDTO.setDiscountAmount(item.getDiscountAmount());

      
                Product product = item.getProduct();
                if (product != null) {
                    itemDTO.setProductId(product.getId());
                    itemDTO.setProductname(product.getProductname());
                    itemDTO.setProductprice(product.getProductprice());
                }

                cartItemDTOs.add(itemDTO);
            }

            responseDTO.setShopItems(cartItemDTOs);
            responseList.add(responseDTO);
        }

        return responseList;
    }

    
    public Receipt updateReceipt(ReceiptDTO receiptDTO) {
    	
    	Receipt receipt  = receiptRepository.findById(receiptDTO.getId()).orElse(null);
    	
    	receiptRepository.delete(receipt);
    	
        Receipt receipt1 = new Receipt();
        receipt1.setCustomername(receiptDTO.getCustomername());
        receipt1.setMobileno(receiptDTO.getMobileno());
        receipt1.setSubTotal(0.0); 

        List<CartItem> cartItems = new ArrayList<>();

        for (CartItemDTO itemDTO : receiptDTO.getShopItems()) {
            CartItem cartItem = new CartItem();
            cartItem.setQuantity(itemDTO.getQuantity());

            
            Product product = productRepository.findById(itemDTO.getProduct())
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + itemDTO.getProduct()));

            cartItem.setProduct(product);
            cartItem.setReceipt(receipt1); 
            
            int itemTotal = product.getProductprice() * cartItem.getQuantity();
            double discountAmount = itemTotal * product.getDiscount() / 100.0;
            double finalTotal = itemTotal - discountAmount;

            cartItem.setDiscountAmount(discountAmount);
            cartItem.setItemtotal(finalTotal);

            receipt1.setSubTotal(receipt1.getSubTotal() + finalTotal);
            cartItems.add(cartItem);
        }

        receipt1.setShopItems(cartItems);

        return receiptRepository.save(receipt1);
    }
    
    public CartItem createItem(Long receiptId, CartItemDTO cartitemdto) {
    	
    	CartItem cartitem = new CartItem();
    	
	    Optional<Receipt> optionalReceipt = receiptRepository.findById(receiptId);	    
	    Receipt getreceipt = optionalReceipt.get();
	    
	    Product fullProduct = productRepository.findById(cartitemdto.getProduct())
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + cartitemdto.getProduct()));
	    
           int itemtotal = fullProduct.getProductprice() * cartitemdto.getQuantity();
           double itemdiscount = fullProduct.getDiscount();

           double itemdiscountproduct = itemtotal * itemdiscount;

           double itemsubtotal = itemdiscountproduct/100;

           double www = itemtotal - itemsubtotal;
           
           cartitem.setQuantity(cartitemdto.getQuantity());
           
           cartitem.setItemtotal(www);
           
           cartitem.setDiscountAmount(itemsubtotal);
           cartitem.setProduct(fullProduct);
           cartitem.setReceipt(getreceipt);
       
           
           itemsRepository.save(cartitem);
           
           getreceipt.setSubTotal(getreceipt.getSubTotal() + www);
           receiptRepository.save(getreceipt);
    	return cartitem;
    }
    
    public CartItem updatecartitem(Long receiptId, Long cartitemId, CartItemDTO cartitemdto) {
    	
    	Optional<Receipt> asdReceipt = receiptRepository.findById(receiptId);	    
	    Receipt receipt = asdReceipt.get();
	    
	    Optional<CartItem> asditem = itemsRepository.findById(cartitemId);	    
	    CartItem cartitem = asditem.get();
	    
	    double oldcarttotal= cartitem.getItemtotal();
	    double oldreceipttotal = receipt.getSubTotal();
	    double totalafterdelete = oldreceipttotal - oldcarttotal;
	    receipt.setSubTotal(totalafterdelete);
	    
	    itemsRepository.delete(cartitem);
	    
	    CartItem cartitem1 = new CartItem();
	    
	    Product fullProduct = productRepository.findById(cartitemdto.getProduct())
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + cartitemdto.getProduct()));
	    
	    int itemtotal = fullProduct.getProductprice() * cartitemdto.getQuantity();
        double itemdiscount = fullProduct.getDiscount();

        double itemdiscountproduct = itemtotal * itemdiscount;

        double itemsubtotal = itemdiscountproduct/100;

        double www = itemtotal - itemsubtotal;
        
        cartitem1.setQuantity(cartitemdto.getQuantity());
        
        cartitem1.setItemtotal(www);
        
        cartitem1.setDiscountAmount(itemsubtotal);
        cartitem1.setProduct(fullProduct);
        cartitem1.setReceipt(receipt);
       
        itemsRepository.save(cartitem);
        
        receipt.setSubTotal(receipt.getSubTotal() + www);
        receiptRepository.save(receipt);
    	return cartitem1;
    }
  
    public Optional<Receipt> getReceiptById(Long id) {
        return receiptRepository.findById(id);
    }

    public void deleteReceipt(Long id) {
        receiptRepository.deleteById(id);
    }
}


