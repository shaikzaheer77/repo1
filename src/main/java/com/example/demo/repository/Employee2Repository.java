package com.example.demo.repository;

import com.example.demo.model.Employee2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Employee2Repository extends JpaRepository<Employee2, Long> {

    @Query("SELECT e FROM Employee2 e WHERE e.department = :dept")
    List<Employee2> findByDepartment(@Param("dept") String department);


    @Query("SELECT e FROM Employee2 e WHERE e.salary > :salary")
    List<Employee2> findHighSalary(@Param("salary") Double salary);

    @Query("SELECT e FROM Employee2 e WHERE e.name LIKE %:keyword%")
    List<Employee2> searchByName(@Param("keyword") String keyword);


    @Query(value = "SELECT * FROM employees2 WHERE location = :loc", nativeQuery = true)
    List<Employee2> findByLocationNative(@Param("loc") String location);
    
    @Query("SELECT e FROM Employee2 e WHERE e.salary < :salary")
    List<Employee2> findlowestsalary(@Param("salary") Double salary);
    

    @Query("SELECT e FROM Employee2 e WHERE e.email LIKE CONCAT('%', :email, '%')")
    List<Employee2> searchByEmail(@Param("email") String keyword);

    @Query("SELECT e FROM Employee2 e WHERE e.name = :name AND e.location = :location")
    List<Employee2> findByNameAndLocation(@Param("name") String name, @Param("location") String location);

    @Query("SELECT COUNT(e) FROM Employee2 e WHERE e.department = :dept")
    long countByDepartment(@Param("dept") String department);
    
    @Query("SELECT e FROM Employee2 e WHERE e.salary = (SELECT MAX(e2.salary) FROM Employee2 e2)")
    Employee2 findHighestSalaryEmployee();
    
    @Query("SELECT e FROM Employee2 e WHERE e.salary = (SELECT MIN(e2.salary) FROM Employee2 e2)")
    Employee2 findLowestSalaryEmployee();
    
    
    @Query("SELECT AVG(e.salary) FROM Employee2 e WHERE e.department = :dept")
    Double findAverageSalary(@Param("dept") String department);

    
    @Query("SELECT AVG(e.salary) FROM Employee2 e")
    Double findAverageSalary();
    
    
    @Query("SELECT e FROM Employee2 e ORDER BY e.salary DESC")
    List<Employee2> findAllSortedBySalaryDesc();
    
    
    @Query("SELECT e FROM Employee2 e WHERE e.salary BETWEEN :min AND :max")
    List<Employee2> findEmployeesInSalaryRange(@Param("min") Double minSalary, @Param("max") Double maxSalary);
}
    
