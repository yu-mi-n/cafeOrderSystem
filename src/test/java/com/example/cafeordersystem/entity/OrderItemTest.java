package com.example.cafeordersystem.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class OrderItemTest {

    // =====================================
    // テスト① 2個の小計
    // =====================================

    @Test
    void testSubtotalForTwoItems() {

        // ① 準備

        OrderItem item = new OrderItem(1L, 1L, "ブレンドコーヒー", new BigDecimal("350.00"), 2);

        BigDecimal expected = new BigDecimal("700.00");

        // ② 実行

        BigDecimal actual = item.getSubtotal();

        // ③ 検証

        assertEquals(expected, actual);
    }

    // =====================================
    // テスト② 1個の小計
    // =====================================

    @Test
    void testSubtotalForOneItem() {

        // ① 準備

        OrderItem item = new OrderItem(1L, 2L, "チーズケーキ", new BigDecimal("450.00"), 1);

        BigDecimal expected = new BigDecimal("450.00");

        // ② 実行

        BigDecimal actual = item.getSubtotal();

        // ③ 検証

        assertEquals(expected, actual);
    }

    // =====================================
    // テスト③ 3個の小計
    // =====================================

    @Test
    void testSubtotalForThreeItems() {

        // ① 準備

        OrderItem item = new OrderItem(1L, 3L, "カフェラテ", new BigDecimal("400.00"), 3);

        BigDecimal expected = new BigDecimal("1200.00");

        // ② 実行

        BigDecimal actual = item.getSubtotal();

        // ③ 検証

        assertEquals(expected, actual);
    }

    // =====================================
    // テスト④ 商品数量
    // =====================================

    @Test
    void testQuantity() {

        // ① 準備

        OrderItem item = new OrderItem(1L, 1L, "ブレンドコーヒー", new BigDecimal("350.00"), 2);

        int expected = 2;

        // ② 実行

        int actual = item.getQuantity();

        // ③ 検証

        assertEquals(expected, actual);
    }
}