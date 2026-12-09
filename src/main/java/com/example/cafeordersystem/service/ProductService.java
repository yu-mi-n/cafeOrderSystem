package com.example.cafeordersystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cafeordersystem.entity.Product;
import com.example.cafeordersystem.form.ProductForm;
import com.example.cafeordersystem.repository.ProductRepository;
import com.example.cafeordersystem.type.ProductCategory;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    // =====================================
    // 8.5 全商品取得
    // =====================================

    public List<Product> getAllProducts() {

        return productRepository.findAllByOrderByIdAsc();
    }

    // =====================================
    // 8.5 販売中商品取得
    // =====================================

    public List<Product> getActiveProducts() {

        return productRepository.findByActiveTrueOrderByIdAsc();
    }

    // =====================================
    // 8.5 カテゴリ別販売中商品取得
    // =====================================

    public List<Product> getActiveProductsByCategory(ProductCategory category) {

        return productRepository.findByCategoryAndActiveTrueOrderByIdAsc(category);
    }

    // =====================================
    // 8.5 商品件数
    // =====================================

    public long getProductCount() {

        return productRepository.count();
    }

    // =====================================
    // 8.5 販売中商品件数
    // =====================================

    public long getActiveProductCount() {

        return productRepository.countByActiveTrue();
    }

    // =====================================
    // 8.7 販売中商品をIDで検索
    // =====================================

    public Product getActiveProductById(Long id) {

        Optional<Product> result = productRepository.findById(id);

        if (result.isEmpty()) {

            return null;
        }

        Product product = result.get();

        if (!product.isActive()) {

            return null;
        }

        return product;
    }

    // =====================================
    // 8.13 管理者向けID検索
    // =====================================

    public Product getProductById(Long id) {

        return productRepository.findById(id).orElseThrow(() -> new IllegalStateException("商品が見つかりません。"));
    }

    // =====================================
    // 8.13 商品新規登録
    // =====================================

    @Transactional
    public Product createProduct(ProductForm form) {

        String name = form.getName().trim();

        String description = form.getDescription().trim();

        if (productRepository.existsByName(name)) {

            throw new IllegalArgumentException("同じ商品名がすでに登録されています。");
        }

        Product product = new Product(name, description, form.getPrice(), form.getCategory());

        return productRepository.saveAndFlush(product);
    }

    // =====================================
    // 8.13 商品編集
    // =====================================

    @Transactional
    public Product updateProduct(Long id, ProductForm form) {

        Product product = productRepository.findById(id).orElseThrow(() -> new IllegalStateException("商品が見つかりません。"));

        String name = form.getName().trim();

        String description = form.getDescription().trim();

        boolean duplicate = productRepository.existsByNameAndIdNot(name, id);

        if (duplicate) {

            throw new IllegalArgumentException("同じ商品名がすでに登録されています。");
        }

        product.updateDetails(name, description, form.getPrice(), form.getCategory());

        return productRepository.saveAndFlush(product);
    }

    // =====================================
    // 8.13 販売停止・販売再開
    // =====================================

    @Transactional
    public boolean toggleActive(Long id) {

        Product product = productRepository.findById(id).orElseThrow(() -> new IllegalStateException("商品が見つかりません。"));

        boolean newActive = !product.isActive();

        product.changeActive(newActive);

        productRepository.saveAndFlush(product);

        return newActive;
    }
}