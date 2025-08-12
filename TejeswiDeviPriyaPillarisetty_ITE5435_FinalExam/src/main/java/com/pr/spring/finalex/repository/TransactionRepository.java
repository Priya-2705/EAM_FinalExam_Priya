package com.pr.spring.finalex.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.pr.spring.finalex.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String> {
}
