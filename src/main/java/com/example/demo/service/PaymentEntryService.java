//package com.example.demo.service;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.DTO.PaymentEntryDTO;
//import com.example.demo.model.PaymentEntry;
//import com.example.demo.model.Supplier;
//import com.example.demo.repository.PaymentEntryRepository;
//import com.example.demo.repository.SupplierRepository;
//
//@Service
//public class PaymentEntryService {
//
//    @Autowired
//    private PaymentEntryRepository paymententryrepository;
//
//    @Autowired
//    private SupplierRepository supplierrepository;
//
//    // Convert Entity to DTO
//    private PaymentEntryDTO toDTO(PaymentEntry entry) {
//        return new PaymentEntryDTO(
//            entry.getId(),
//            entry.getMode(),
//            entry.getAmount(),
//            entry.getPaymentDate(),
//            entry.getSupplier() != null ? entry.getSupplier().getId() : null,
//            entry.getSupplier() != null ? entry.getSupplier().getName() : null
//        );
//    }
//
//    // ✅ POST - Create Payment Entry and update supplier due balance
//    public PaymentEntryDTO createPaymentEntry(PaymentEntry paymententry) {
//    	
//    	  if (paymententry.getPaymentDate() == null) {
//    		  paymententry.setPaymentDate(LocalDate.now());
//          }
//
//        if (paymententry.getSupplier() != null && paymententry.getSupplier().getId() != null) {
//            Supplier supplier = supplierrepository.findById(paymententry.getSupplier().getId())
//                    .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + paymententry.getSupplier().getId()));
//
//            paymententry.setSupplier(supplier);
//
//            // Deduct payment amount from supplier's due balance
//            double currentDue = supplier.getDueBalance() != null ? supplier.getDueBalance() : 0.0;
//            double updatedDue = currentDue - paymententry.getAmount();
//            supplier.setDueBalance(Math.max(0, updatedDue));
//            supplierrepository.save(supplier);
//        }
//
//        return toDTO(paymententryrepository.save(paymententry));
//    }
//
//    // ✅ PUT - Update Payment Entry (optional: reverse old amount effect)
//    public PaymentEntryDTO updatePaymentEntry(PaymentEntry updated, Long id) {
//        Optional<PaymentEntry> optional = paymententryrepository.findById(id);
//
//        if (optional.isPresent()) {
//            PaymentEntry existing = optional.get();
//            Supplier supplier = existing.getSupplier();
//
//            // Step 1: Reverse the old amount from supplier due (if supplier exists)
//            if (supplier != null && supplier.getDueBalance() != null) {
//                supplier.setDueBalance(supplier.getDueBalance() + existing.getAmount());
//            }
//
//            // Step 2: Update with new data
//            existing.setMode(updated.getMode());
//            existing.setAmount(updated.getAmount());
//            existing.setPaymentDate(updated.getPaymentDate());
//
//            if (updated.getSupplier() != null && updated.getSupplier().getId() != null) {
//                Supplier newSupplier = supplierrepository.findById(updated.getSupplier().getId())
//                        .orElseThrow(() -> new RuntimeException("Supplier not found"));
//
//                existing.setSupplier(newSupplier);
//
//                // Step 3: Apply new amount to updated supplier
//                double newDue = newSupplier.getDueBalance() != null ? newSupplier.getDueBalance() : 0.0;
//                newSupplier.setDueBalance(Math.max(0, newDue - updated.getAmount()));
//                supplierrepository.save(newSupplier);
//            }
//
//            return toDTO(paymententryrepository.save(existing));
//        } else {
//            throw new RuntimeException("PaymentEntry not found with the id: " + id);
//        }
//    }
//
//    // ✅ GET - Get PaymentEntry by ID
//    public Optional<PaymentEntryDTO> getPaymentEntrybyId(Long id) {
//        return paymententryrepository.findById(id).map(this::toDTO);
//    }
//
//    // GET ALL
//    public List<PaymentEntryDTO> getallPaymentEntry() {
//        return paymententryrepository.findAll()
//                .stream()
//                .map(this::toDTO)
//                .collect(Collectors.toList());
//    }
//
//    // DELETE
//    public void deletePaymentEntrybyId(Long id) {
//        paymententryrepository.deleteById(id);
//    }
//}
