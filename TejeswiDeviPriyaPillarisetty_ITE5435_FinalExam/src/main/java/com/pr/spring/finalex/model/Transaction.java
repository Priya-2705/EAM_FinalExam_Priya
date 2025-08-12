package com.pr.spring.finalex.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "transactions")
public class Transaction {
    @Id
    private String id;
    private String details;       // description or extra info
    private String listOfDish;    // food items or relevant list
    private String date;          // transaction date

    public Transaction() {}

    public Transaction(String details, String listOfDish, String date) {
        this.details = details;
        this.listOfDish = listOfDish;
        this.date = date;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getListOfDish() { return listOfDish; }
    public void setListOfDish(String listOfDish) { this.listOfDish = listOfDish; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    // Methods from UML
    public void add() {
        // logic for adding a transaction
    }

    public void update() {
        // logic for updating a transaction
    }
}
