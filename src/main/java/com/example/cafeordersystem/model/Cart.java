package com.example.cafeordersystem.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.example.cafeordersystem.entity.Product;

public class Cart implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int MAX_QUANTITY = 99;
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public synchronized boolean addProduct(Product product, int quantity) {
        if (product == null || !product.isActive()) {
            return false;
        }

        if (quantity < 1 || quantity > 10) {
            return false;
        }

        CartItem existingItem = items.get(product.getId());

        if (existingItem == null) {
            items.put(product.getId(), new CartItem(product, quantity));

            return true;
        }

        if (existingItem.getQuantity() > MAX_QUANTITY - quantity) {
            return false;
        }

        existingItem.increaseQuantity(quantity);

        return true;
    }

    public synchronized List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public synchronized int getTotalQuantity() {
        int total = 0;
        for (CartItem item : items.values()) {
            total += item.getQuantity();
        }
        return total;
    }

    public synchronized int getItemCount() {

        return items.size();
    }

    public synchronized BigDecimal getTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : items.values()) {
            total = total.add(item.getSubtotal());
        }

        return total;
    }

    public synchronized boolean updateQuantity(Long productId, int quantity) {
        if (productId == null) {
            return false;
        }

        if (quantity < 1 || quantity > MAX_QUANTITY) {
            return false;
        }

        CartItem item = items.get(productId);

        if (item == null) {
            return false;
        }

        item.setQuantity(quantity);

        return true;
    }

    public synchronized boolean removeProduct(Long productId) {
        if (productId == null) {
            return false;
        }

        CartItem removedItem = items.remove(productId);

        return removedItem != null;
    }

    public synchronized void clear() {
        items.clear();
    }

    public synchronized boolean isEmpty() {

        return items.isEmpty();
    }
}
