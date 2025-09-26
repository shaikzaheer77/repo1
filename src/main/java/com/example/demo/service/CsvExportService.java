package com.example.demo.service;

import com.example.demo.DTO.GstInvoiceDTO;
import com.example.demo.DTO.GstSubmissionDTO;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;

@Service
public class CsvExportService {

    public String exportToCsv(GstSubmissionDTO data) throws IOException {

        String folderPath = "csv-exports/";
        java.io.File folder = new java.io.File(folderPath);
        if (!folder.exists()) folder.mkdirs();

        String filePath = folderPath + "gst-submission-" + data.getYear() + "-" + data.getMonth() + ".csv";

        try (FileWriter writer = new FileWriter(filePath)) {
            
            writer.write("Invoice Number,Date,Customer Name,Customer GSTIN,Supply Type,CGST Amount,SGST Amount,IGST Amount,Taxable Amount,Invoice Type,Invoice Value \n");

           
            for (GstInvoiceDTO invoice : data.getInvoices()) {
                writer.write(String.format("%s,%s,%s,%s,%s,%.2f,%.2f,%.2f,%.2f,%s,%.2f\n",
                        invoice.getInvoiceNumber(),
                        invoice.getDate(),
                        invoice.getCustomerName(),
                        invoice.getCustomerGSTIN(),
                        invoice.getSupplyType(),
                        invoice.getCgstAmount(),
                        invoice.getSgstAmount(),
                        invoice.getIgstAmount(),
                        invoice.getTaxableAmount(),
                        invoice.getInvoiceType(),
                        invoice.getTotalAmount()
                ));
            }
        }

        return filePath;
    }
}
