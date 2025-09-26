package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Sale;

public interface SaleRepository extends JpaRepository<Sale, Long> {

	
	 boolean existsByInvoiceNumber(String invoiceNumber);
	 
	 @Query("SELECT s FROM Sale s LEFT JOIN FETCH s.items si LEFT JOIN FETCH si.product WHERE s.id = :id")
	 Optional<Sale> findByIdWithItems(@Param("id") Long id);

	 Optional<Sale> findTopByOrderByIdDesc();
	 
	 
	 
	 @Query("SELECT s.invoiceNumber FROM Sale s WHERE s.invoiceNumber LIKE :prefix ORDER BY s.invoiceNumber DESC LIMIT 1")
	 String findLastInvoiceNumber(@Param("prefix") String prefix);


	 @Query(value = "SELECT s.invoice_number FROM sales s ORDER BY s.id DESC LIMIT 1", nativeQuery = true)
	 String findLastInvoiceNumber();

	 Optional<Sale> findByInvoiceNumber(String invoiceNumber);

//	 @Query("SELECT s FROM Sale s LEFT JOIN FETCH s.items WHERE s.date BETWEEN :start AND :end")
//	 List<Sale> findSalesWithItemsByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

	 @Query("SELECT s FROM Sale s LEFT JOIN FETCH s.customer LEFT JOIN FETCH s.items WHERE s.date BETWEEN :start AND :end")
	 List<Sale> findSalesWithItemsByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);


}
