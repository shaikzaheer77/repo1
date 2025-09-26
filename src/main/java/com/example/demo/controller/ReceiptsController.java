package com.example.demo.controller;

import java.io.File;
import java.io.FileInputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ReceiptsDTO;
import com.example.demo.service.ReceiptsService;

import java.io.IOException;


@RestController
@RequestMapping("/receipts")
public class ReceiptsController {

	
	@Autowired
	private ReceiptsService ReceiptsService;
	

	
    @PostMapping("/post/{saleId}")
    public ReceiptsDTO createReceipt(@PathVariable("saleId") Long saleId) {
        return ReceiptsService.createReceipt(saleId);
    }


    @GetMapping("/download/{invoiceNumber}")
    public ResponseEntity<InputStreamResource> downloadReceipt(@PathVariable String invoiceNumber) throws IOException {
        String fileName = "receipt_" + invoiceNumber + ".pdf";
        File file = new File("receipts/" + fileName);

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName())
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(file.length())
                .body(resource);
    }

    

}
