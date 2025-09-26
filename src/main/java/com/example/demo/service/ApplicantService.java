package com.example.demo.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Applicant;
import com.example.demo.repository.ApplicantRepository;


@Service
public class ApplicantService {

    @Autowired
    private ApplicantRepository applicantRepository;

    public void saveStudentsFromExcel(MultipartFile file) {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            List<Applicant> students = new ArrayList<>();

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue;  

                Applicant applicant = new Applicant();
                applicant.setStudentName(row.getCell(0).getStringCellValue());
                applicant.setHallticketNo((long) row.getCell(1).getNumericCellValue()); 
                applicant.setMarks((int) row.getCell(2).getNumericCellValue());
                applicant.setPercentage(row.getCell(3).getNumericCellValue());
                applicant.setCourse(row.getCell(4).getStringCellValue());
                applicant.setEnrollmentDate(
                    row.getCell(5).getLocalDateTimeCellValue().toLocalDate()
                );

                students.add(applicant); 
            }

            applicantRepository.saveAll(students); 
        } catch (IOException e) {
            throw new RuntimeException("Failed to parse Excel file: " + e.getMessage());
        }
    }
    public List<Applicant> getAllApplicants(){
    	return applicantRepository.findAll();
    }
    public Optional<Applicant> getApplicantsByHallticketNo(Long hallticketNo) {
        return applicantRepository.findByHallticketNo(hallticketNo);
    }
    
    public Applicant updateApplicantByHallticketNo(Long hallticketNo, Applicant updatedData) {
        Applicant applicant = applicantRepository.findByHallticketNo(hallticketNo)
            .orElseThrow(() -> new RuntimeException("Hallticket Not Found: " + hallticketNo));

        applicant.setStudentName(updatedData.getStudentName());
        applicant.setMarks(updatedData.getMarks());
        applicant.setPercentage(updatedData.getPercentage());
        applicant.setCourse(updatedData.getCourse());
        applicant.setEnrollmentDate(updatedData.getEnrollmentDate());

        return applicantRepository.save(applicant);
    }
    public void saveOrUpdateApplicants(MultipartFile file) {
        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            List<Applicant> applicantsToSave = new ArrayList<>();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null || row.getCell(1) == null) continue;

                Long hallticketNo = (long) row.getCell(1).getNumericCellValue();

                Applicant applicant = applicantRepository
                    .findByHallticketNo(hallticketNo)
                    .orElse(new Applicant());  

         
                applicant.setStudentName(row.getCell(0).getStringCellValue());
                applicant.setHallticketNo(hallticketNo);
                applicant.setMarks((int) row.getCell(2).getNumericCellValue());
                applicant.setPercentage(row.getCell(3).getNumericCellValue());
                applicant.setCourse(row.getCell(4).getStringCellValue());
                applicant.setEnrollmentDate(
                    row.getCell(5).getLocalDateTimeCellValue().toLocalDate()
                );

                applicantsToSave.add(applicant);
            }

            applicantRepository.saveAll(applicantsToSave);

        } catch (Exception e) {
            throw new RuntimeException("Error processing file: " + e.getMessage());
        }
    }

    public void deleteApplicantByHallticketNo(Long hallticketNo) {
        applicantRepository.deleteById(hallticketNo);
    }

}
