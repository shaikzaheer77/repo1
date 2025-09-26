package com.example.demo.service;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.ReceiptsDTO;
import com.example.demo.model.Receipts;
import com.example.demo.model.Sale;
import com.example.demo.repository.ReceiptRepository;
import com.example.demo.repository.SaleRepository;

@Service
public class ReceiptsService {

    @Autowired
    private ReceiptRepository receiptRepository;

    @Autowired
    private SaleRepository salesRepository;
    
    @Autowired
    private ReceiptPdfGenerator receiptPdfGenerator;



    private String generateReceiptNumber() {
        return "RCPT-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public ReceiptsDTO createReceipt(Long saleId) {
        Sale sale = salesRepository.findById(saleId)
                .orElseThrow(() -> new RuntimeException("Sale not found"));

        Receipts receipt = new Receipts();
        receipt.setTransaction_no(generateReceiptNumber());
        receipt.setTransaction_date(LocalDate.now());
        receipt.setAmount(sale.getGrandTotal());
        receipt.setSale(sale);

        Receipts saved = receiptRepository.save(receipt);

        String pdfPath = receiptPdfGenerator.generateReceiptPdf(sale); // ✅ correct

        return mapToDTO(saved);
    }



    private ReceiptsDTO mapToDTO(Receipts receipts) {
        ReceiptsDTO dto = new ReceiptsDTO();
        dto.setId(receipts.getId());
        dto.setTransaction_no(receipts.getTransaction_no());
        dto.setTransaction_date(receipts.getTransaction_date());
        dto.setAmount(receipts.getAmount());
        return dto;
    }
}




















