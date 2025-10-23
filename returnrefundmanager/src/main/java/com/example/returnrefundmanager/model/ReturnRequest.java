package com.example.returnrefundmanager.model;

import jakarta.persistence.*;

@Entity
public class ReturnRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private String reason;
    private String status = "Pending"; // Add this field

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}