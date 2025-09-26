//package com.example.demo.service;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.example.demo.model.Staffmembers;
//import com.example.demo.repository.StaffmembersRepository;
//
//@Service
//public class StaffmembersService {
//	
//@Autowired
//private StaffmembersRepository staffmembersrepository;
//
//public void savestafffromexcel(MultipartFile file) {
//	
//    try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
//    	 Sheet sheet = workbook.getSheetAt(0);
//    	
//    	List<Staffmembers> staff = new ArrayList<>();
//    	
//    	for(Row row : sheet) {
//    	    if (row.getRowNum() == 0) continue;  
//    	    
//    	    Staffmembers members = new Staffmembers();
//    	    members.setStaffName(row.getCell(0).getStringCellValue());
//    	    members.setAge((int)row.getCell(1).getNumericCellValue());
//    	    members.setGender(row.getCell(2).getStringCellValue());
//    	    members.setDepartment(row.getCell(3).getStringCellValue());
//    	    members.setLocation(row.getCell(4).getStringCellValue());
//    	    members.setQualification(row.getCell(5).getStringCellValue());
//    	    members.setMobileNo((long) row.getCell(6).getNumericCellValue());
//    	    members.setEmailid(row.getCell(7).getStringCellValue());
//    	    
//    	    staff.add(members);
//    	}
//    	staffmembersrepository.saveAll(staff);
//} catch (IOException e) {
//    throw new RuntimeException("Failed to parse Excel file: " + e.getMessage());
//}
//}
//}
package com.example.demo.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Staffmembers;
import com.example.demo.repository.StaffmembersRepository;

@Service
public class StaffmembersService {

    @Autowired
    private StaffmembersRepository staffmembersrepository;

    public void savestafffromexcel(MultipartFile file) {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            List<Staffmembers> staff = new ArrayList<>();

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; 

                Staffmembers members = new Staffmembers();

                members.setStaffName(getCellStringValue(row.getCell(0)));
                members.setAge(getCellIntValue(row.getCell(1)));
                members.setGender(getCellStringValue(row.getCell(2)));
                members.setDepartment(getCellStringValue(row.getCell(3)));
                members.setLocation(getCellStringValue(row.getCell(4)));
                members.setQualification(getCellStringValue(row.getCell(5)));
                members.setMobileNo(getCellLongValue(row.getCell(6)));
                members.setEmailid(getCellStringValue(row.getCell(7)));

                staff.add(members);
            }

            staffmembersrepository.saveAll(staff);

        } catch (IOException e) {
            throw new RuntimeException("Failed to parse Excel file: " + e.getMessage());
        }
    }

    private String getCellStringValue(Cell cell) {
        if (cell == null) return null;
        try {
            return cell.getStringCellValue();
        } catch (Exception e) {
            return String.valueOf((int) cell.getNumericCellValue()); 
        }
    }

    private int getCellIntValue(Cell cell) {
        if (cell == null) return 0;
        try {
            return (int) cell.getNumericCellValue();
        } catch (Exception e) {
            return 0;
        }
    }

    private long getCellLongValue(Cell cell) {
        if (cell == null) return 0L;
        try {
            return (long) cell.getNumericCellValue();
        } catch (Exception e) {
            return 0L;
        }
    }
}
