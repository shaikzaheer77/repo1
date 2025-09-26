package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.model.Products;

public interface ProductsRepository extends JpaRepository<Products, Long> {

    // Find by exact name (case-sensitive)
    Optional<Products> findByName(String name);

    // Find by exact name (case-insensitive)
    Optional<Products> findByNameIgnoreCase(String name);

    // Search by partial name (case-insensitive)
    @Query("SELECT p FROM Products p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Products> searchByName(@Param("keyword") String keyword);
    
   
    
    //////////////////////////////////////////////////////////////////////////////////////////
   
    

    //  Expired products 
//    @Query("value = """SELECT COUNT(*) FROM PRODUCTS2 WHERE EXP_DATE <=:today""",nativeQuery = true")
//    List<Products> expiredproducts(@Param("today") LocalDate today);
    
    @Query(value = "SELECT COUNT(*) FROM PRODUCTS2 WHERE EXP_DATE <= :today", nativeQuery = true)
    Long  ExpiredProducts(@Param("today") LocalDate today);


    //  EXPIRING IN ONE MONTH
    @Query(value = """
        SELECT COUNT(*) 
        FROM PRODUCTS2 
        WHERE EXP_DATE BETWEEN :today AND :oneMonthLater
        """, nativeQuery = true)
    Long ExpiringInOneMonth(@Param("today") LocalDate today, @Param("oneMonthLater") LocalDate oneMonthLater);

    //  EXPIRING IN TWo MONTH
    @Query(value = """
        SELECT COUNT(*) 
        FROM PRODUCTS2 
        WHERE EXP_DATE BETWEEN :today AND :within2months
        """, nativeQuery = true)
    Long ExpiringInTwoMonths(@Param("today") LocalDate today, @Param("within2months") LocalDate within2months);
}

 
