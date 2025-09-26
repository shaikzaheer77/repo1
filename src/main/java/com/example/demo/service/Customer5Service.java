package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.CustomerDTO;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;

@Service
public class Customer5Service {

    @Autowired
    private CustomerRepository customerrepository;

    // ✅ CREATE
    public Customer createCustomer(Customer customer) {
        return customerrepository.save(customer);
    }

    // ✅ GET BY ID
    public Optional<Customer> getCustomerbyId(Long id) {
        return customerrepository.findById(id);
    }

    // ✅ GET ALL
    public List<Customer> getallCustomers() {
        return customerrepository.findAll();
    }

    
 
    public Customer updatecustomer(Customer updatedCustomer, Long id) {
        Optional<Customer> optionalCustomer = customerrepository.findById(id);

        if (optionalCustomer.isPresent()) {
            Customer existingCustomer = optionalCustomer.get();
            existingCustomer.setName(updatedCustomer.getName());
            existingCustomer.setContact(updatedCustomer.getContact());
            existingCustomer.setEmail(updatedCustomer.getEmail());
            existingCustomer.setState(updatedCustomer.getState());
            existingCustomer.setGstIn(updatedCustomer.getGstIn());
            existingCustomer.setDrugLicence(updatedCustomer.getDrugLicence());
//            existingCustomer.setOpening_balance(updatedCustomer.getOpening_balance());
            return customerrepository.save(existingCustomer);
        } else {
            throw new RuntimeException("Customer not found with ID: " + id);
        }
    }

    public void deletebyId(Long id) {
        customerrepository.deleteById(id);
    }
    
    
    public Optional<Customer>  getbyId(Long id) {
    	return customerrepository.findById(id);
    }
}
