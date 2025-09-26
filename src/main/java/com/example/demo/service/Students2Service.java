package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.Student2PerformanceDTO;
import com.example.demo.DTO.StudentCollegeDTO;
import com.example.demo.model.College;
import com.example.demo.model.Students2;
import com.example.demo.repository.CollegeRepository;
import com.example.demo.repository.Students2Repository;

@Service
public class Students2Service {
	
    @Autowired 
     private Students2Repository students2Repository;
    
    @Autowired
    private CollegeRepository collegerepository;


    public Students2 saveStudent(Students2 student) {

        if (student.getCollege() != null && student.getCollege().getId() != null) {
            College college = collegerepository.findById(student.getCollege().getId())
                    .orElseThrow(() -> new RuntimeException("College not found with ID: " + student.getCollege().getId()));
            student.setCollege(college); 
        } else {
            student.setCollege(null); 
        }

        return students2Repository.save(student);
    }

public List<Students2> studentwithgreatherpercentage( Double percentage){
	return students2Repository.findbygreatherpercentage(percentage);
}

public List<Students2> studentswithlowpercentage(Double percentage){
	return students2Repository.findstudentswithlowpercentage(percentage);
}

public List<Students2> searchstudents(String keyword){
	return students2Repository.findstudents(keyword);
}


public Optional<Students2> searchStudentByAadhaar(Long keyword) {
    return students2Repository.findstudentbyaadhaar(keyword);
}

public List<Students2>  findbycourse(String course) {
    return students2Repository.findbycourse(course);
}

public List<Object[]> countByCourse() {
    return students2Repository.countStudentsByCourse();
}

public Students2 findbymailid(String emailid) {
	return students2Repository.findbymailid(emailid);
}

public List<Students2> getStudentsByPercentageRange(Double min, Double max) {
    return students2Repository.findByPercentageRange(min, max);
}

public List<Students2> gettop5students(){
	return students2Repository.findTop5ByPercentage();
}

public Double findaveragepercentage() {
	return students2Repository.findAveragePercentage();
}

public List<Students2> getStudentsWithMissingAadhaar() {
    return students2Repository.findStudentsWithMissingAadhaar();
}

public List<Students2> getStudentAadhaar() {
    return students2Repository.findStudentsWithAadhaar();
}

public List<Students2> getAllStudentsSortedByPercentage(){
	return students2Repository.getAllSortedByPercentage();
}

public List<Student2PerformanceDTO> getStudentPerformance() {
    return students2Repository.getStudentPerformance();
}

public List<Students2> getallstudentsfromcollegeId(Long collegeId){
	return students2Repository.getallstudentsfromcollegeId(collegeId);
}

public List<Map<String, Object>> countStudentsByCollegeWithName() {
    List<Object[]> rows = students2Repository.countStudentsByCourse();
    List<Map<String, Object>> result = new ArrayList<>();

    for (Object[] row : rows) {
        Map<String, Object> map = new HashMap<>();
        map.put("collegeName", row[0]);
        map.put("studentCount", row[1]);
        result.add(map);
    }

    return result;
}

//LEFT JOIN
public List<StudentCollegeDTO> fetchLeftJoinClean() {
    return students2Repository.getLeftJoinMapped();
}


//RIGHT JOIN
public List<StudentCollegeDTO> fetchRightJoinClean() {
    return students2Repository.getRightJoinMapped();
}

public List<StudentCollegeDTO> getLeftJoinMappedByStudentId(Long studentId) {
    return students2Repository.getLeftJoinMappedByStudentId(studentId);
}
}
