package com.pr.spring.finalex.controller;

import com.pr.spring.finalex.model.Customer;
import com.pr.spring.finalex.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    @Autowired
    private CustomerRepository customerRepo;

    // GET all
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Optional<Customer> getCustomer(@PathVariable String id) {
        return customerRepo.findById(id);
    }

    // POST
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerRepo.save(customer);
    }

    // PUT
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable String id, @RequestBody Customer updated) {
        return customerRepo.findById(id)
                .map(cust -> {
                    cust.setAddress(updated.getAddress());
                    cust.setReservation(updated.getReservation());
                    cust.setDetails(updated.getDetails());
                    return customerRepo.save(cust);
                })
                .orElseGet(() -> {
                    updated.setId(id);
                    return customerRepo.save(updated);
                });
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable String id) {
        customerRepo.deleteById(id);
    }
}
