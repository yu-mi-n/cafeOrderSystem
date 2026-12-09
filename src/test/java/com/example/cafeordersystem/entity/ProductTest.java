package com.example.cafeordersystem.entity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.example.cafeordersystem.type.ProductCategory;

public class ProductTest {

    // =====================================
    // テスト① 登録直後は販売中
    // =====================================

    @Test
    void testNewProductIsActive() {

        // ① 準備

        Product product = createTestProduct();

        // ② 実行

        boolean actual = product.isActive();

        // ③ 検証

        assertTrue(actual);
    }

    // =====================================
    // テスト② 販売停止
    // =====================================

    @Test
    void testStopSelling() {

        // ① 準備

        Product product = createTestProduct();

        // ② 実行

        product.changeActive(false);

        // ③ 検証

        assertFalse(product.isActive());
    }

    // =====================================
    // テスト③ 販売再開
    // =====================================

    @Test
    void testResumeSelling() {

        // ① 準備

        Product product = createTestProduct();

        product.changeActive(false);

        // ② 実行

        product.changeActive(true);

        // ③ 検証

        assertTrue(product.isActive());
    }

    // =====================================
    // テスト用商品作成
    // =====================================

    private Product createTestProduct() {

        return new Product("テストコーヒー", "テスト用の商品です。", new BigDecimal("350.00"), ProductCategory.DRINK);
    }
}