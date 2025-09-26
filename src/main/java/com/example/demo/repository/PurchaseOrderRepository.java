package com.example.demo.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    long countByCreatedAtBetween(LocalDate start, LocalDate end);
    
//    @Query(value = "SELECT invoice_no FROM purchase_order WHERE invoice_no LIKE ?1 ORDER BY id DESC LIMIT 1", nativeQuery = true)
//    String findLastInvoiceNo(String prefixPattern);
    
        @Query("SELECT p.invoice_no FROM PurchaseOrder p WHERE p.invoice_no LIKE :prefix ORDER BY p.invoice_no DESC LIMIT 1")
        String findLastInvoiceNo(@Param("prefix") String prefix);
    }



