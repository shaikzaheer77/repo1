package com.example.demo.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.Student2PerformanceDTO;
import com.example.demo.DTO.StudentCollegeDTO;
import com.example.demo.model.Students2;
import com.example.demo.service.Students2Service;

@RestController
@RequestMapping("/Students2")
public class Students2Controller {
	
	@Autowired
	private Students2Service students2Service;
	
	@PostMapping("/post")
	public Students2 createstudent(@RequestBody Students2 student) {
		return students2Service.saveStudent(student);
	}
	
	@GetMapping("/greatherpercentage")
	public List<Students2> greatherpercentage(@RequestParam("percentage") Double percentage) {
		return students2Service.studentwithgreatherpercentage(percentage);
	}
	
	@GetMapping("/lowerpercentage")
	public List<Students2> studentswithlowwpercentage(@RequestParam("percentage") Double percentage){
		return students2Service.studentswithlowpercentage(percentage);
	}
	
	
	@GetMapping("/searchbystudentname")
	public List<Students2> findstudentsname(@RequestParam("keyword") String keyword){
		return students2Service.searchstudents(keyword);
	}
	
//	@GetMapping("/searchbyaadhaar")
//	public Optional<Students2> seachstudentbyaadhaar(@RequestParam("keyword") Long keyword) {
//		return students2service.searchStudentByAadhaar(keyword);
//	}
	
	
	@GetMapping("/searchbyaadhaar")
	public Object searchStudentByAadhaar(@RequestParam("keyword") Long keyword) {
	    Optional<Students2> student = students2Service.searchStudentByAadhaar(keyword);
	    if (student.isPresent()) {
	        return student.get();
	    } else {
	    	return "Aadhaar not found with the given Aadhaar No: \"" + keyword + "\"";
	    }
	}
	
	@GetMapping("/findbycourse")
	public List<Students2>  findbycourse(@RequestParam("course") String course) {
		return students2Service.findbycourse(course);
		
}
	@GetMapping("/stats/byCourse")
	public List<Map<String, Object>> statsByCourse() {
	    List<Object[]> rows = students2Service.countByCourse();
	    List<Map<String, Object>> result = new ArrayList<>();

	    for (Object[] row : rows) {
	        Map<String, Object> map = new HashMap<>();
	        map.put("course", row[0]);
	        map.put("count", row[1]);
	        result.add(map);
	    }

	    return result;
	}

	@GetMapping("emailid")
	public Students2 findbyemailid(@RequestParam("emailid") String emailid) {
		return students2Service.findbymailid(emailid);
	}
	
	@GetMapping("percentagerange")
	public List<Students2> findbypercentagerange(@RequestParam("min") Double min, @RequestParam("max") Double max) {
		return students2Service.getStudentsByPercentageRange(min,max);
	}

	@GetMapping("top5students")
	public List<Students2> findtop5students(){
		return students2Service.gettop5students();
	}
	
	
//	@GetMapping("averagepercentage")
//	public Students2 findaveragepercentage() {
//		return students2service.findaveragepercentage();
//	}
	
	@GetMapping("/averagepercentage")
	public Map<String, Object> findAveragePercentage() {
	    Double avg = students2Service.findaveragepercentage();
	    return Map.of("Average percentage of all Students", avg);
	}
	
	@GetMapping("/noaadhaar")
	public List<Students2> getStudentsWithMissingAadhaar() {
	    return students2Service.getStudentsWithMissingAadhaar();
	}

	
	@GetMapping("/aadhaar")
    public List<Students2> getstudentswithaadhaar(){
		return students2Service.getStudentAadhaar();

	}
	
	@GetMapping("/percentage")
	public List<Students2> getAllStudentsSortedByPercentage() {
	    return students2Service.getAllStudentsSortedByPercentage();
	}

	@GetMapping("/performance")
	public List<Student2PerformanceDTO> getPerformanceReport() {
	    return students2Service.getStudentPerformance();
	}
	
	@GetMapping("/collegeId")
    public List<Students2> getallstudentsfromcollegeId(@RequestParam("collegeId")Long collegeId){
		return students2Service.getallstudentsfromcollegeId(collegeId);
	}
	
	@GetMapping("/countByCollegeName")
	public List<Map<String, Object>> getCountByCollegeName() {
	    return students2Service.countStudentsByCollegeWithName();
	}
  
    //LEFT JOIN
    @GetMapping("/left-join")
    public List<StudentCollegeDTO> getLeftJoin() {
        return students2Service.fetchLeftJoinClean();
    }


    //RIGHT JOIN
    @GetMapping("/right-join")
    public List<StudentCollegeDTO> getRightJoin() {
        return students2Service.fetchRightJoinClean();
    }

    @GetMapping("/  /{studentId}")
    public List<StudentCollegeDTO> getStudentWithCollege(@PathVariable("studentId") Long studentId) {
        return students2Service.getLeftJoinMappedByStudentId(studentId);
    }
}



