package com.example.cafeordersystem.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "customer_name", nullable = false, length = 60)
    private String customerName;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    @Column(name = "order_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal orderTotal;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "request_token", nullable = false, unique = true, length = 36)
    private String requestToken;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected Order() {

    }

    public Order(Long userId, String customerName, String email, String phoneNumber, BigDecimal orderTotal,
            String requestToken) {

        this.userId = userId;

        this.customerName = customerName;

        this.email = email;

        this.phoneNumber = phoneNumber;

        this.orderTotal = orderTotal;

        this.status = "PLACED";

        this.requestToken = requestToken;

        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {

        return id;
    }

    public Long getUserId() {

        return userId;
    }

    public String getCustomerName() {

        return customerName;
    }

    public String getEmail() {

        return email;
    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public BigDecimal getOrderTotal() {

        return orderTotal;
    }

    public String getStatus() {

        return status;
    }

    public String getRequestToken() {

        return requestToken;
    }

    public LocalDateTime getCreatedAt() {

        return createdAt;
    }
}