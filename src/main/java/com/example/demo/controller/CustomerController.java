package com.example.demo.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.CustomerDTO;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.Customer5Service;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private Customer5Service customerService;

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/post")
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/getcustomer/{id}")
    public Optional<Customer> getCustomerById(@PathVariable("id") Long id) {
        return customerService.getCustomerbyId(id);
    }

//    @GetMapping("/getall")
//    public List<CustomerDTO> getAllCustomers() {
//        return customerService.getallCustomers().stream()
//                .map(c -> new CustomerDTO(
//                        c.getId(),
//                        c.getName(),
//                        c.getContact(),
//                        c.getEmail(),
//                        c.getState(),
//                        c.getDueBalance(),
//                        c.getGstIn(),
//                        c.getDrugLicence()
//                ))
//                .collect(Collectors.toList());
//    }

    @GetMapping("/getall")
    public List<Customer> getAllCustomers() {
        return customerService.getallCustomers();
    }
    
    
    @PutMapping("/updateCx/{id}")
    public Customer updateCustomer(@RequestBody Customer updatedCustomer, @PathVariable("id") Long id) {
        return customerService.updatecustomer(updatedCustomer, id);
    }

    @DeleteMapping("/deletebyId/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        customerService.deletebyId(id);
    }

//    @GetMapping("/searchbyname")
//    public List<CustomerDTO> searchByName(@RequestParam("keyword") String keyword) {
//        return customerRepository.searchByName(keyword)
//                .stream()
//                .map(c -> new CustomerDTO(
//                        c.getId(),
//                        c.getName(),
//                        c.getContact(),
//                        c.getEmail(),
//                        c.getState(),
//                        c.getDueBalance(),
//                        c.getGstIn(),
//                        c.getDrugLicence()
//                ))
//                .collect(Collectors.toList());
//    }
    
    @GetMapping("/searchbyname")
    public List<CustomerDTO> searchByName(@RequestParam("keyword") String keyword) {
        return customerRepository.searchByName(keyword)
                .stream()
                .map(CustomerDTO::new) // Uses full constructor: new CustomerDTO(Customer c)
                .collect(Collectors.toList());
    }
    
    
    @GetMapping("/getbyId/{id}")
    public Optional<Customer> getbyId(@PathVariable("id") Long id){
    	return customerService.getbyId(id);
    }

    
}
