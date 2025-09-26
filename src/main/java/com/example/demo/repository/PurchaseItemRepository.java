package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.PurchaseItem;
import com.example.demo.model.PurchaseOrder;
import com.example.demo.model.Sale;

public interface PurchaseItemRepository extends JpaRepository<PurchaseItem, Long> {

	List<PurchaseItem> findByPurchaseOrderId(Long purchaseOrderId);
	
    @Query("SELECT p.purchaseOrder FROM PurchaseItem p WHERE p.id = :purchaseitem")
    PurchaseOrder findpurchaseBypurchaseItemId(@Param("purchaseitem") Long purchaseitem);
    
    @Query("SELECT s.sale FROM SaleItem s WHERE s.id = :saleItemId")
    Sale findSaleBySaleItemId(@Param("saleItemId") Long saleItemId);
    
}
