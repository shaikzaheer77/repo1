package com.example.demo.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.GstSubmissionDTO;
import com.example.demo.service.CsvExportService;
import com.example.demo.service.GstSubmissionService;

@RestController
@RequestMapping("/gst-submission")
public class GstSubmissionController {

    @Autowired
    private GstSubmissionService gstSubmissionService;

    @Autowired
    private CsvExportService csvExportService;

    @GetMapping("/previous-month")
    public GstSubmissionDTO getPreviousMonthReport() {
        System.out.println("GstSubmissionController called");
        return gstSubmissionService.getPreviousMonthGstSubmission();
    }

    @GetMapping("/export")
    public ResponseEntity<String> exportGstCsv() {
        try {
            GstSubmissionDTO data = gstSubmissionService.getPreviousMonthGstSubmission();
            String path = csvExportService.exportToCsv(data);
            return ResponseEntity.ok("CSV successfully created at: " + path);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("CSV export failed: " + e.getMessage());
        }
    }

    @GetMapping("/download")
    public ResponseEntity<Resource> downloadGstCsv() throws IOException {
        GstSubmissionDTO data = gstSubmissionService.getPreviousMonthGstSubmission();
        String path = csvExportService.exportToCsv(data);

        File file = new File(path);
        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
                .contentType(MediaType.parseMediaType("text/csv"))
                .contentLength(file.length())
                .body(resource);
    }
}
