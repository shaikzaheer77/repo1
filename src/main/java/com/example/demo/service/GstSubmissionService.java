package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.GstInvoiceDTO;
import com.example.demo.DTO.GstSubmissionDTO;
import com.example.demo.model.Sale;
import com.example.demo.model.SaleItem;
import com.example.demo.model.StoreAddress;
import com.example.demo.repository.SaleRepository;
import com.example.demo.repository.StoreAddressRepository;

@Service
public class GstSubmissionService {

    @Autowired
    private SaleRepository saleRepository;
    
    @Autowired
    private StoreAddressRepository StoreAddressrepository;

    public GstSubmissionDTO getPreviousMonthGstSubmission() {
        LocalDate today = LocalDate.now();
        LocalDate firstDay = today.withDayOfMonth(1); 
        LocalDate lastDay = firstDay.withDayOfMonth(firstDay.lengthOfMonth());

        List<Sale> sales = saleRepository.findSalesWithItemsByDateBetween(firstDay, lastDay);
        List<GstInvoiceDTO> invoiceList = new ArrayList<>();

        double totalCgst = 0, totalSgst = 0, totalIgst = 0, totalInvoice = 0, totalTaxable = 0;

        for (Sale sale : sales) {

            GstInvoiceDTO dto = new GstInvoiceDTO();
            dto.setInvoiceNumber(sale.getInvoiceNumber());
            dto.setDate(sale.getDate());
            dto.setCustomerName(
            	    sale.getCustomer() != null ? sale.getCustomer().getName() : "N/A"
            	);
            dto.setCustomerGSTIN(sale.getCustomer().getGstIn());
  
            StoreAddress storeAddress = StoreAddressrepository.findFirstByOrderByIdAsc(); // Or however you fetch
            
            String Cxstate = sale.getCustomer().getState();
            String storeState = storeAddress.getState();         
            
            if(storeState.equalsIgnoreCase(Cxstate)) {
            	dto.setSupplyType("Inter-State");
            	
            }else {
            	dto.setSupplyType("Intra-State");
            	
            }
            
            double thresholdAmount = 250000;

            if (sale.getCustomer().getGstIn() != null && !sale.getCustomer().getGstIn().isBlank()) {
                dto.setInvoiceType("B2B");
            } else if (!sale.getCustomer().getState().equalsIgnoreCase(storeState)
                    && sale.getGrandTotal().compareTo(thresholdAmount) > 0) {
                dto.setInvoiceType("B2C Large");
            } else {
                dto.setInvoiceType("B2C Small");
            }

           
            double cgst = 0, sgst = 0, igst = 0, total = 0;

            for (SaleItem item : sale.getItems()) {
                cgst += Optional.ofNullable(item.getCgst_amount()).orElse(0.0);
                sgst += Optional.ofNullable(item.getSgst_amount()).orElse(0.0);
                igst += Optional.ofNullable(item.getIgst_amount()).orElse(0.0);
                total += Optional.ofNullable(item.getItemTotal()).orElse(0.0);
            }


            dto.setCgstAmount(cgst);
            dto.setSgstAmount(sgst);
            dto.setIgstAmount(igst);
            dto.setTotalAmount(total);
            dto.setTaxableAmount(total - (cgst + sgst + igst));

            totalCgst += cgst;
            totalSgst += sgst;
            totalIgst += igst;
            totalInvoice += total;
            totalTaxable += dto.getTaxableAmount();
            invoiceList.add(dto);
        }

        GstSubmissionDTO submission = new GstSubmissionDTO();
        submission.setYear(firstDay.getYear());
        submission.setMonth(firstDay.getMonthValue());
        submission.setTotalCgst(totalCgst);
        submission.setTotalSgst(totalSgst);
        submission.setTotalIgst(totalIgst);
        submission.setTotalInvoiceAmount(totalInvoice);
        submission.setTotalTaxableAmount(totalTaxable);
        submission.setInvoices(invoiceList);

        return submission;
    }
}
