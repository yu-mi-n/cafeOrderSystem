package com.example.cafeordersystem.form;

import java.math.BigDecimal;

import com.example.cafeordersystem.entity.Product;
import com.example.cafeordersystem.type.ProductCategory;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductForm {

    @NotBlank(message = "商品名を入力してください。")
    @Size(max = 100, message = "商品名は100文字以内で入力してください。")
    private String name;

    @NotBlank(message = "商品説明を入力してください。")
    @Size(max = 500, message = "商品説明は500文字以内で入力してください。")
    private String description;

    @NotNull(message = "商品価格を入力してください。")
    @DecimalMin(value = "0.00", message = "商品価格は0円以上にしてください。")
    @Digits(integer = 8, fraction = 2, message = "価格は整数8桁・小数2桁以内で入力してください。")
    private BigDecimal price;

    @NotNull(message = "カテゴリを選択してください。")
    private ProductCategory category;

    // =====================================
    // コンストラクタ
    // =====================================

    public ProductForm() {

    }

    // =====================================
    // Entityから編集用Formを作成
    // =====================================

    public static ProductForm fromProduct(Product product) {

        ProductForm form = new ProductForm();

        form.setName(product.getName());

        form.setDescription(product.getDescription());

        form.setPrice(product.getPrice());

        form.setCategory(product.getCategory());

        return form;
    }

    // =====================================
    // getter・setter
    // =====================================

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getDescription() {

        return description;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public BigDecimal getPrice() {

        return price;
    }

    public void setPrice(BigDecimal price) {

        this.price = price;
    }

    public ProductCategory getCategory() {

        return category;
    }

    public void setCategory(ProductCategory category) {

        this.category = category;
    }
}