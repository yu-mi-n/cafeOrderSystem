package com.example.cafeordersystem.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cafeordersystem.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // =====================================
    // 8.11 二重送信対策
    // =====================================

    Optional<Order> findByRequestToken(String requestToken);

    // =====================================
    // 8.14 管理者向け注文一覧
    // =====================================

    Page<Order> findAllByOrderByCreatedAtDescIdDesc(Pageable pageable);

}