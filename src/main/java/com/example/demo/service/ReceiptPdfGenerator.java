

package com.example.demo.service;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.model.Sale;
import com.example.demo.model.SaleItem;
import com.example.demo.model.StoreAddress;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Component	
public class ReceiptPdfGenerator { 
	
	@Autowired
	private StoreAddressService storeAddressService;
	public String generateReceiptPdf(Sale sale) {

        String directory = "receipts/";
        new java.io.File(directory).mkdirs();
        String filePath = directory + "receipt_" + sale.getInvoiceNumber() + ".pdf";

        try {
            Document document = new Document(PageSize.A4, 40, 40, 40, 40);
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();
            
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font mediumFont = new Font(Font.FontFamily.HELVETICA,14,Font.BOLD);
            Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 11,Font.BOLD);

            Paragraph title = new Paragraph("-----------MEDICAL BILLING----------", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            
            StoreAddress store = storeAddressService.getStoreAddress(); 

            if (store != null) {
                String storeDetails =
                        store.getName() + "\n" +
                        store.getAddress() + ", " + store.getCity() + "\n" +
                        store.getState() + ", " + store.getCountry() + "\n" +
                        "GSTIN: " + store.getGst_in() + "\n" +
                        "Mobile: " + store.getMobile();

                Paragraph storeInfo = new Paragraph(storeDetails, normalFont);
                storeInfo.setAlignment(Element.ALIGN_CENTER);

                document.add(storeInfo);

                System.out.println("Store Info:\n" + storeDetails);
            } else {
                System.out.println("❌ No store address found in DB.");
            }


//            Paragraph storeInfo = new Paragraph("RAINTECH MEDICALS\n123 Pharma Street, Kurnool, AP\nPhone: +91-99999-99999\nEmail: support@raintechmedicals.com\nGSTIN: 37ABCDE1234F1Z5", normalFont);
//            storeInfo.setAlignment(Element.ALIGN_CENTER);
//            document.add(storeInfo);
//            document.add(Chunk.NEWLINE);



            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setWidths(new float[]{1, 2});
            headerTable.setSpacingAfter(10f);

            addKeyValue(headerTable, "Invoice No:", sale.getInvoiceNumber(), boldFont, normalFont);
            addKeyValue(headerTable, "Date:", String.valueOf(sale.getDate()), boldFont, normalFont);
            addKeyValue(headerTable, "Customer:", sale.getCustomer() != null ? sale.getCustomer().getName() : "N/A", boldFont, normalFont);
            addKeyValue(headerTable, "Payment Mode:", sale.getPayment_mode(), boldFont, normalFont);
            document.add(headerTable);

            PdfPTable table = new PdfPTable(8);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{3f, 1f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.8f});
            table.setSpacingBefore(10f);

            addTableHeader(table, boldFont, "Product Name", "Qty", "Rate", "Disc", "CGST", "SGST", "IGST", "Item Total");

            if (sale.getItems() != null) {
                for (SaleItem item : sale.getItems()) {
                    addTableCell(table, item.getProduct().getName(), normalFont, Element.ALIGN_LEFT);
                    addTableCell(table, String.valueOf(item.getQuantity()), normalFont, Element.ALIGN_CENTER);
                    addTableCell(table, format(item.getMrp()), normalFont, Element.ALIGN_RIGHT);
                    addTableCell(table, format(item.getDiscount_amount()), normalFont, Element.ALIGN_RIGHT);
                    addTableCell(table, format(item.getCgst_amount()), normalFont, Element.ALIGN_RIGHT);
                    addTableCell(table, format(item.getSgst_amount()), normalFont, Element.ALIGN_RIGHT);
                    addTableCell(table, format(item.getIgst_amount()), normalFont, Element.ALIGN_RIGHT);
                    addTableCell(table, format(item.getItemTotal()), normalFont, Element.ALIGN_RIGHT);
                }
            }

            document.add(table);
            document.add(Chunk.NEWLINE); 

            PdfPTable summary = new PdfPTable(2);
            summary.setWidths(new float[]{5f, 2f});
            summary.setWidthPercentage(40);
            summary.setHorizontalAlignment(Element.ALIGN_RIGHT);
            summary.setSpacingBefore(10f);

            addKeyValue(summary, "Subtotal", "\u20B9 " + format(sale.getSubTotal()), mediumFont, boldFont);
            addKeyValue(summary, "Total GST", "\u20B9 " + format(sale.getTotalGst()), mediumFont, boldFont);
            addKeyValue(summary, "Discount", "\u20B9 " + format(sale.getBill_discount()), mediumFont, boldFont);
            addKeyValue(summary, "Freight Charges", "\u20B9 " + format(sale.getFreight_charges()), mediumFont, boldFont);
            addKeyValue(summary, "Grand Total", "\u20B9 " + format(sale.getGrandTotal()), mediumFont, boldFont);
            addKeyValue(summary, "Total Paid", "\u20B9 " + format(sale.getTotal_paid()), mediumFont, boldFont);
            addColoredKeyValue(summary, "Due Balance", "\u20B9 " + format(sale.getBalance()), mediumFont, boldFont, BaseColor.RED);

            document.add(summary);
            document.add(Chunk.NEWLINE);

            Font softGreenFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, new BaseColor(0, 128, 0)); // softer green
            Font orange = new Font(Font.FontFamily.HELVETICA, 10,Font.NORMAL,new BaseColor(255, 140, 0));
            Paragraph thankYou = new Paragraph(
                "Thank you for your purchase!\n\n",
                softGreenFont
            );
            Paragraph warning = new Paragraph("* Goods once sold will not be returned.\n" +
                    "* Please check the bill and medicines before leaving.\n" +
                    "* This is a computer-generated invoice.",orange);
            
            thankYou.setAlignment(Element.ALIGN_CENTER);
            warning.setAlignment(Element.ALIGN_CENTER);
            document.add(thankYou);
            document.add(warning);
            
            
            // Barcode (Optional)
            Barcode128 barcode = new Barcode128();
            barcode.setCode(sale.getInvoiceNumber());
            Image barcodeImage = barcode.createImageWithBarcode(writer.getDirectContent(), null, null);
            barcodeImage.setAlignment(Image.ALIGN_CENTER);
            barcodeImage.scalePercent(150);
            document.add(barcodeImage);

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return filePath;
    }

    private static void addColoredKeyValue(PdfPTable table, String key, String value, Font keyFont, Font valueFont, BaseColor valueColor) {
        PdfPCell keyCell = new PdfPCell(new Phrase(key, keyFont));
        keyCell.setBorder(Rectangle.NO_BORDER);
        table.addCell(keyCell);

        Font coloredFont = new Font(valueFont);
        coloredFont.setColor(valueColor);

        PdfPCell valueCell = new PdfPCell(new Phrase(value, coloredFont));
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        table.addCell(valueCell);
    }


	private static void addTableHeader(PdfPTable table, Font font, String... headers) {
        for (String header : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(header, font));
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            headerCell.setPadding(5);
            table.addCell(headerCell);
        }
    }

    private static void addTableCell(PdfPTable table, String text, Font font, int alignment) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(alignment);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(5);
        table.addCell(cell);
    }

    private static void addKeyValue(PdfPTable table, String key, String value, Font keyFont, Font valueFont) {
        PdfPCell keyCell = new PdfPCell(new Phrase(key, keyFont));
        keyCell.setBorder(Rectangle.NO_BORDER);
        table.addCell(keyCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value, valueFont));
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        table.addCell(valueCell);
    }

    private static String format(Double val) {
        return String.format("%.2f", val != null ? val : 0.0);
    }

    public static byte[] getReceiptPdfBytesByInvoiceNumber(String invoiceNumber) {
        String filePath = "receipts/receipt_" + invoiceNumber + ".pdf";
        try {
            return Files.readAllBytes(Paths.get(filePath));
        } catch (Exception e) {
            throw new RuntimeException("Failed to read PDF: " + filePath, e);
        }
    }


}
