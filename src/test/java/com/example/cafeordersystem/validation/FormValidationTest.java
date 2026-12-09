package com.example.cafeordersystem.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.example.cafeordersystem.form.OrderForm;
import com.example.cafeordersystem.form.ProductForm;
import com.example.cafeordersystem.type.ProductCategory;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class FormValidationTest {

    private static ValidatorFactory validatorFactory;

    private static Validator validator;

    // =====================================
    // テスト開始前
    // =====================================

    @BeforeAll
    static void setUp() {

        validatorFactory = Validation.buildDefaultValidatorFactory();

        validator = validatorFactory.getValidator();
    }

    // =====================================
    // テスト終了後
    // =====================================

    @AfterAll
    static void tearDown() {

        if (validatorFactory != null) {

            validatorFactory.close();
        }
    }

    // =====================================
    // 注文フォームの正常値
    // =====================================

    @Test
    void validOrderForm() {

        OrderForm form = createValidOrderForm();

        assertTrue(validator.validate(form).isEmpty());
    }

    // =====================================
    // 氏名未入力
    // =====================================

    @Test
    void orderFormNameIsBlank() {

        OrderForm form = createValidOrderForm();

        form.setCustomerName("");

        assertFalse(validator.validate(form).isEmpty());
    }

    // =====================================
    // メール形式不正
    // =====================================

    @Test
    void orderFormEmailIsInvalid() {

        OrderForm form = createValidOrderForm();

        form.setEmail("invalid-email");

        assertFalse(validator.validate(form).isEmpty());
    }

    // =====================================
    // 電話番号形式不正
    // =====================================

    @Test
    void orderFormPhoneIsInvalid() {

        OrderForm form = createValidOrderForm();

        form.setPhoneNumber("123");

        assertFalse(validator.validate(form).isEmpty());
    }

    // =====================================
    // 商品フォームの正常値
    // =====================================

    @Test
    void validProductForm() {

        ProductForm form = createValidProductForm();

        assertTrue(validator.validate(form).isEmpty());
    }

    // =====================================
    // 商品名未入力
    // =====================================

    @Test
    void productNameIsBlank() {

        ProductForm form = createValidProductForm();

        form.setName("");

        assertFalse(validator.validate(form).isEmpty());
    }

    // =====================================
    // 負の価格
    // =====================================

    @Test
    void productPriceIsNegative() {

        ProductForm form = createValidProductForm();

        form.setPrice(new BigDecimal("-100"));

        assertFalse(validator.validate(form).isEmpty());
    }

    // =====================================
    // カテゴリ未選択
    // =====================================

    @Test
    void productCategoryIsNull() {

        ProductForm form = createValidProductForm();

        form.setCategory(null);

        assertFalse(validator.validate(form).isEmpty());
    }

    // =====================================
    // 正常な注文フォームを作成
    // =====================================

    private OrderForm createValidOrderForm() {

        OrderForm form = new OrderForm();

        form.setCustomerName("山田太郎");

        form.setEmail("taro@example.com");

        form.setPhoneNumber("09012345678");

        return form;
    }

    // =====================================
    // 正常な商品フォームを作成
    // =====================================

    private ProductForm createValidProductForm() {

        ProductForm form = new ProductForm();

        form.setName("テストドリンク");

        form.setDescription("テスト用の商品です。");

        form.setPrice(new BigDecimal("350.00"));

        form.setCategory(ProductCategory.DRINK);

        return form;
    }
}