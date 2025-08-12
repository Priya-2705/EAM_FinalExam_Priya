package com.pr.spring.finalex.controller;

import com.pr.spring.finalex.model.Transaction;
import com.pr.spring.finalex.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transactions")
public class TransactionRestController {

    @Autowired
    private TransactionRepository transactionRepo;

    // GET all
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Optional<Transaction> getTransaction(@PathVariable String id) {
        return transactionRepo.findById(id);
    }

    // POST
    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionRepo.save(transaction);
    }

    // PUT
    @PutMapping("/{id}")
    public Transaction updateTransaction(@PathVariable String id, @RequestBody Transaction updated) {
        return transactionRepo.findById(id)
                .map(tx -> {
                    tx.setDetails(updated.getDetails());
                    tx.setListOfDish(updated.getListOfDish());
                    tx.setDate(updated.getDate());
                    return transactionRepo.save(tx);
                })
                .orElseGet(() -> {
                    updated.setId(id);
                    return transactionRepo.save(updated);
                });
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable String id) {
        transactionRepo.deleteById(id);
    }
}
