package com.example.cafeordersystem.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cafeordersystem.entity.Order;
import com.example.cafeordersystem.entity.OrderItem;
import com.example.cafeordersystem.repository.OrderItemRepository;
import com.example.cafeordersystem.repository.OrderRepository;

@Service
@Transactional(readOnly = true)
public class AdminOrderService {

    // =====================================
    // 1ページの表示件数
    // =====================================

    private static final int PAGE_SIZE = 10;

    // =====================================
    // DI
    // =====================================

    private final OrderRepository orderRepository;

    private final OrderItemRepository orderItemRepository;

    public AdminOrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {

        this.orderRepository = orderRepository;

        this.orderItemRepository = orderItemRepository;
    }

    // =====================================
    // 8.14 注文一覧
    // =====================================

    public Page<Order> getOrders(int page) {

        // 負のページ番号を補正

        int safePage = Math.max(page, 0);

        PageRequest pageable = PageRequest.of(safePage, PAGE_SIZE);

        Page<Order> result = orderRepository.findAllByOrderByCreatedAtDescIdDesc(pageable);

        // 注文が存在しない場合

        if (result.getTotalElements() == 0) {

            return result;
        }

        // 最終ページを超えた場合

        if (safePage >= result.getTotalPages()) {

            int lastPage = result.getTotalPages() - 1;

            return orderRepository.findAllByOrderByCreatedAtDescIdDesc(PageRequest.of(lastPage, PAGE_SIZE));
        }

        return result;
    }

    // =====================================
    // 注文IDから注文を取得
    // =====================================

    public Order getOrderById(Long orderId) {

        if (orderId == null || orderId <= 0) {

            throw new IllegalArgumentException("注文IDが正しくありません。");
        }

        return orderRepository.findById(orderId).orElseThrow(() -> new IllegalArgumentException("指定された注文が見つかりません。"));
    }

    // =====================================
    // 指定した注文の明細取得
    // =====================================

    public List<OrderItem> getOrderItems(Long orderId) {

        return orderItemRepository.findByOrderIdOrderByIdAsc(orderId);
    }

    // =====================================
    // 明細小計の合計を計算
    // =====================================

    public BigDecimal calculateItemsTotal(List<OrderItem> items) {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {

            total = total.add(item.getSubtotal());
        }

        return total;
    }

    // =====================================
    // 注文合計と明細合計の整合性確認
    // =====================================

    public boolean isTotalConsistent(Order order, BigDecimal itemsTotal) {

        if (order == null || itemsTotal == null) {

            return false;
        }

        return order.getOrderTotal().compareTo(itemsTotal) == 0;
    }
}