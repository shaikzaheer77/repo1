package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.DTO.Student2PerformanceDTO;
import com.example.demo.DTO.StudentCollegeDTO;
import com.example.demo.model.Students2;

public interface Students2Repository extends JpaRepository<Students2, Long> {

    @Query("SELECT s FROM Students2 s WHERE s.percentage > :percentage")
    List<Students2> findbygreatherpercentage(@Param("percentage") Double percentage);

    @Query("SELECT s FROM Students2 s WHERE s.percentage < :percentage")
    List<Students2> findstudentswithlowpercentage(@Param("percentage") Double percentage);

    @Query("SELECT s FROM Students2 s WHERE studentName LIKE %:keyword%")
    List<Students2> findstudents(@Param("keyword") String keyword);

    @Query("SELECT s FROM Students2 s WHERE s.aadhaarNo = :keyword")
    Optional<Students2> findstudentbyaadhaar(@Param("keyword") Long keyword);

    @Query("SELECT s FROM Students2 s WHERE LOWER(s.course) = LOWER(:course)")
    List<Students2> findbycourse(@Param("course") String course);

    @Query("SELECT s.course, COUNT(s) FROM Students2 s GROUP BY s.course")
    List<Object[]> countStudentsByCourse();

    @Query("SELECT s.course, COUNT(s) FROM Students2 s GROUP BY s.course")
    List<Object[]> countStudentsByCourseRaw();

    @Query("SELECT s FROM Students2 s WHERE emailid = :emailid")
    Students2 findbymailid(@Param("emailid") String emailid);

    @Query("SELECT s FROM Students2 s WHERE percentage BETWEEN :min AND :max")
    List<Students2> findByPercentageRange(@Param("min") Double min, @Param("max") Double max);

    @Query(value = "SELECT * FROM students2 ORDER BY percentage DESC LIMIT 5", nativeQuery = true)
    List<Students2> findTop5ByPercentage();

    @Query("SELECT DISTINCT s.course FROM Students2 s")
    List<Students2> countstudents();

    @Query(value = "SELECT AVG(percentage) FROM students2", nativeQuery = true)
    Double findAveragePercentage();

    @Query(value = "SELECT * FROM students2 WHERE aadhaar_no IS NULL", nativeQuery = true)
    List<Students2> findStudentsWithMissingAadhaar();

    @Query(value = "SELECT * FROM students2 WHERE aadhaar_no IS NOT NULL", nativeQuery = true)
    List<Students2> findStudentsWithAadhaar();

    @Query(value = "SELECT * FROM students2 ORDER BY percentage DESC LIMIT 3", nativeQuery = true)
    List<Students2> getAllSortedByPercentage();

    @Query("SELECT new com.example.demo.DTO.Student2PerformanceDTO(" +
           "s.studentName, s.percentage, s.hallticketNo, " +
           "CASE " +
           "WHEN s.percentage >= 90 THEN 'Excellent' " +
           "WHEN s.percentage >= 75 THEN 'Above Average' " +
           "WHEN s.percentage BETWEEN 60 AND 75 THEN 'Average' " +
           "WHEN s.percentage BETWEEN 35 AND 60 THEN 'Below Average' " +
           "ELSE 'Fail' END) " +
           "FROM Students2 s")
    List<Student2PerformanceDTO> getStudentPerformance();

    @Query("SELECT s FROM Students2 s WHERE s.college.id = :collegeId")
    List<Students2> getallstudentsfromcollegeId(@Param("collegeId") Long collegeId);
    
    
    // LEFT JOIN
    @Query("SELECT new com.example.demo.DTO.StudentCollegeDTO(" +
    	       "s.id, s.aadhaarNo, s.age, s.course, s.emailid, s.hallticketNo, s.mobileNo, " +
    	       "s.percentage, s.studentName, " +
    	       "c.id, c.collegeName, c.collegeLocation) " +
    	       "FROM Students2 s LEFT JOIN s.college c")
    	List<StudentCollegeDTO> getLeftJoinMapped();


    // RIGHT JOIN (Not supported in JPQL directly — only via native query)
    @Query(value = "SELECT new com.example.demo.DTO.StudentCollegeDTO(" +
            "s.id, s.aadhaarNo, s.age, s.course, s.emailid, s.hallticketNo, s.mobileNo, " +
            "s.percentage, s.studentName, c.id, c.collegeName, c.collegeLocation) " +
            "FROM Students2 s RIGHT JOIN s.college c")
    List<StudentCollegeDTO> getRightJoinMapped();
    
    
 // LEFT JOIN for a specific student
    @Query("SELECT new com.example.demo.DTO.StudentCollegeDTO(" +
           "s.id, s.aadhaarNo, s.age, s.course, s.emailid, s.hallticketNo, s.mobileNo, " +
           "s.percentage, s.studentName, " +
           "c.id, c.collegeName, c.collegeLocation) " +
           "FROM Students2 s LEFT JOIN s.college c " +
           "WHERE s.id = :studentId")
    List<StudentCollegeDTO> getLeftJoinMappedByStudentId(@Param("studentId") Long studentId);

}
