package com.example.demo.repository;

import com.example.demo.model.Supplier;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    boolean existsByEmail(String email);
    
    
    @Query("SELECT s FROM Supplier s WHERE LOWER(s.supplier_name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Supplier> searchByName(@Param("keyword") String keyword);


	@Query("SELECT p.invoice_no FROM PurchaseOrder p WHERE p.invoice_no LIKE CONCAT(:prefix, '%') ORDER BY p.invoice_no DESC LIMIT 1")
	String findLastInvoiceNo(@Param("prefix") String prefix);


}
