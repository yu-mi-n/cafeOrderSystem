package com.example.cafeordersystem.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    protected OrderItem() {

    }

    public OrderItem(Long orderId, Long productId, String productName, BigDecimal unitPrice, int quantity) {

        this.orderId = orderId;

        this.productId = productId;

        this.productName = productName;

        this.unitPrice = unitPrice;

        this.quantity = quantity;

        this.subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getId() {

        return id;
    }

    public Long getOrderId() {

        return orderId;
    }

    public Long getProductId() {

        return productId;
    }

    public String getProductName() {

        return productName;
    }

    public BigDecimal getUnitPrice() {

        return unitPrice;
    }

    public int getQuantity() {

        return quantity;
    }

    public BigDecimal getSubtotal() {

        return subtotal;
    }
}