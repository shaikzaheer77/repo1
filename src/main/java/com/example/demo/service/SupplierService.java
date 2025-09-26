package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.SupplierDTO;
import com.example.demo.model.Supplier;
import com.example.demo.repository.SupplierRepository;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    // Create
    public Supplier createSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    // Get all
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    // Get by ID
    public Optional<Supplier> getSupplierById(Long id) {
        return supplierRepository.findById(id);
    }

    // Update
    public Supplier updateSupplier(Long id, Supplier updatedSupplier) {
        return supplierRepository.findById(id).map(existing -> {
            existing.setSupplier_name(updatedSupplier.getSupplier_name());
            existing.setAddress(updatedSupplier.getAddress());
            existing.setCity(updatedSupplier.getCity());
            existing.setState(updatedSupplier.getState());
            existing.setPostal_code(updatedSupplier.getPostal_code());
            existing.setContact(updatedSupplier.getContact());
            existing.setEmail(updatedSupplier.getEmail());
            existing.setGstin(updatedSupplier.getGstin());
            existing.setLicenseno(updatedSupplier.getLicenseno());
            existing.setPan(updatedSupplier.getPan());
            existing.setOpening_balance(updatedSupplier.getOpening_balance());
            existing.setCredit_limit(updatedSupplier.getCredit_limit());
            existing.setRemarks(updatedSupplier.getRemarks());
            existing.setAccount_name(updatedSupplier.getAccount_name());
            existing.setAccount_no(updatedSupplier.getAccount_no());
            existing.setBank(updatedSupplier.getBank());
            existing.setBranch(updatedSupplier.getBranch());
            existing.setIfsc_code(updatedSupplier.getIfsc_code());
            return supplierRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + id));
    }

    // Delete
    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
        
    }
    
    
    public SupplierDTO mapToDTO(Supplier s) {
        SupplierDTO dto = new SupplierDTO();
        dto.setId(s.getId());
        dto.setSupplier_name(s.getSupplier_name());
        dto.setAddress(s.getAddress());
        dto.setCity(s.getCity());
        dto.setState(s.getState());
        dto.setPostal_code(s.getPostal_code());
        dto.setContact(s.getContact());
        dto.setEmail(s.getEmail());
        dto.setGstin(s.getGstin());
        dto.setLicenseno(s.getLicenseno());
        dto.setPan(s.getPan());
        dto.setOpening_balance(s.getOpening_balance());
        dto.setCredit_limit(s.getCredit_limit());
        dto.setRemarks(s.getRemarks());
        dto.setAccount_name(s.getAccount_name());
        dto.setAccount_no(s.getAccount_no());
        dto.setBank(s.getBank());
        dto.setBranch(s.getBranch());
        dto.setIfsc_code(s.getIfsc_code());
        return dto;
    }

}
