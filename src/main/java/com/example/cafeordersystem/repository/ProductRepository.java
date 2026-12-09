package com.example.cafeordersystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cafeordersystem.entity.Product;
import com.example.cafeordersystem.type.ProductCategory;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // =====================================
    // 8.5 管理者向け全商品取得
    // =====================================

    List<Product> findAllByOrderByIdAsc();

    // =====================================
    // 8.5・8.6 販売中商品取得
    // =====================================

    List<Product> findByActiveTrueOrderByIdAsc();

    // =====================================
    // 8.5・8.6 カテゴリ別商品取得
    // =====================================

    List<Product> findByCategoryAndActiveTrueOrderByIdAsc(ProductCategory category);

    // =====================================
    // 8.5 商品件数
    // =====================================

    long countByActiveTrue();

    // =====================================
    // 8.13 新規登録時の商品名重複確認
    // =====================================

    boolean existsByName(String name);

    // =====================================
    // 8.13 編集時の商品名重複確認
    // =====================================

    boolean existsByNameAndIdNot(String name, Long id);
}