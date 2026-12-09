package com.example.cafeordersystem.model;

import java.io.Serializable;
import java.math.BigDecimal;

import com.example.cafeordersystem.entity.Product;

public class CartItem implements Serializable {
    private static final long serialVersionUID = 1L;
    private final long productId;
    private final String productName;
    private final BigDecimal unitPrice;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.productId = product.getId();
        this.productName = product.getName();
        this.unitPrice = product.getPrice();
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public void increaseQuantity(int additionalQuantity) {
        this.quantity += additionalQuantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1 || quantity > 99) {
            throw new IllegalArgumentException("数量は1〜99の範囲で指定してください");
        }
        this.quantity = quantity;
    }

    // ゲッター
    public long getProductId() {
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
}
