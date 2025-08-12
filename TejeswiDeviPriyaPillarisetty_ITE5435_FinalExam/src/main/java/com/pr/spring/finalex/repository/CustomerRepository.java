package com.pr.spring.finalex.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.pr.spring.finalex.model.Customer;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
