package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Sale;
import com.example.demo.model.SaleItem;

import jakarta.transaction.Transactional;
public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
	
    @Query("SELECT s.sale FROM SaleItem s WHERE s.id = :saleItemId")
    Sale findSaleBySaleItemId(@Param("saleItemId") Long saleItemId);


	  List<SaleItem> findBySale(Sale sale);

//	void deleteAllBySale(Sale sale);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM SaleItem si WHERE si.sale = :sale")
	void deleteAllBySale(@Param("sale") Sale sale);

}
