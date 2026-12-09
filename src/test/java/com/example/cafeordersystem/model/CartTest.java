package com.example.cafeordersystem.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.example.cafeordersystem.entity.Product;
import com.example.cafeordersystem.type.ProductCategory;

public class CartTest {

    // =====================================
    // テスト① 空のカートの商品種類数
    // =====================================

    @Test
    void testEmptyCartItemCount() {

        // ① 準備

        Cart cart = new Cart();

        // ② 実行

        int actual = cart.getItemCount();

        // ③ 検証

        assertEquals(0, actual);
    }

    // =====================================
    // テスト② 空のカートの合計数量
    // =====================================

    @Test
    void testEmptyCartTotalQuantity() {

        // ① 準備

        Cart cart = new Cart();

        // ② 実行

        int actual = cart.getTotalQuantity();

        // ③ 検証

        assertEquals(0, actual);
    }

    // =====================================
    // テスト③ 空のカートの合計金額
    // =====================================

    @Test
    void testEmptyCartTotalAmount() {

        // ① 準備

        Cart cart = new Cart();

        // ② 実行

        BigDecimal actual = cart.getTotalAmount();

        // ③ 検証

        assertEquals(0, BigDecimal.ZERO.compareTo(actual));
    }

    // =====================================
    // テスト④ 商品を追加できること
    // =====================================

    @Test
    void testAddProduct() {

        // ① 準備

        Cart cart = new Cart();

        Product product = createTestProduct();

        // ② 実行

        boolean actual = cart.addProduct(product, 2);

        // ③ 検証

        assertTrue(actual);
    }

    // =====================================
    // テスト⑤ 商品追加後の合計数量
    // =====================================

    @Test
    void testTotalQuantityAfterAdd() {

        // ① 準備

        Cart cart = new Cart();

        Product product = createTestProduct();

        // ② 実行

        cart.addProduct(product, 2);

        int actual = cart.getTotalQuantity();

        // ③ 検証

        assertEquals(2, actual);
    }

    // =====================================
    // テスト⑥ 商品追加後の合計金額
    // =====================================

    @Test
    void testTotalAmountAfterAdd() {

        // ① 準備

        Cart cart = new Cart();

        Product product = createTestProduct();

        // ② 実行

        cart.addProduct(product, 2);

        BigDecimal actual = cart.getTotalAmount();

        // ③ 検証

        BigDecimal expected = new BigDecimal("700.00");

        assertEquals(expected, actual);
    }

    // =====================================
    // テスト⑦ 数量0を拒否すること
    // =====================================

    @Test
    void testRejectZeroQuantity() {

        // ① 準備

        Cart cart = new Cart();

        Product product = createTestProduct();

        // ② 実行

        boolean actual = cart.addProduct(product, 0);

        // ③ 検証

        assertFalse(actual);

        assertEquals(0, cart.getItemCount());
    }

    // =====================================
    // テスト用商品作成
    // =====================================

    private Product createTestProduct() {

        Product product = new Product("ブレンドコーヒー", "香り豊かなコーヒーです。", new BigDecimal("350.00"), ProductCategory.DRINK);
        product.setId(1L);
        return product;
    }
}