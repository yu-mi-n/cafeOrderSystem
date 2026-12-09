package com.example.cafeordersystem.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.cafeordersystem.entity.Order;
import com.example.cafeordersystem.entity.OrderItem;
import com.example.cafeordersystem.service.AdminOrderService;

@Controller
public class AdminOrderController {

    // =====================================
    // DI
    // =====================================

    private final AdminOrderService adminOrderService;

    public AdminOrderController(AdminOrderService adminOrderService) {

        this.adminOrderService = adminOrderService;
    }

    // =====================================
    // 8.14 注文一覧画面
    // =====================================

    @GetMapping("/admin/orders")
    public String showOrderManagement(@RequestParam(name = "page", defaultValue = "0") int page, Model model) {

        // ページ単位で注文を取得

        Page<Order> ordersPage = adminOrderService.getOrders(page);

        model.addAttribute("ordersPage", ordersPage);

        model.addAttribute("orders", ordersPage.getContent());

        model.addAttribute("currentPage", ordersPage.getNumber());

        model.addAttribute("totalPages", ordersPage.getTotalPages());

        model.addAttribute("totalElements", ordersPage.getTotalElements());

        model.addAttribute("hasPrevious", ordersPage.hasPrevious());

        model.addAttribute("hasNext", ordersPage.hasNext());

        return "admin/order_management";
    }

    // =====================================
    // 8.14 注文詳細画面
    // =====================================

    @GetMapping("/admin/orders/{id}")
    public String showOrderDetail(@PathVariable("id") Long id, Model model) {

        Order order;

        try {

            order = adminOrderService.getOrderById(id);

        } catch (IllegalArgumentException ex) {

            // 管理者用の注文未発見画面

            model.addAttribute("errorMessage", ex.getMessage());

            return "admin/order_not_found";
        }

        // 注文明細を取得

        List<OrderItem> orderItems = adminOrderService.getOrderItems(order.getId());

        // 明細合計を計算

        BigDecimal itemsTotal = adminOrderService.calculateItemsTotal(orderItems);

        // 注文合計との整合性を確認

        boolean totalConsistent = !orderItems.isEmpty() && adminOrderService.isTotalConsistent(order, itemsTotal);

        model.addAttribute("order", order);

        model.addAttribute("orderItems", orderItems);

        model.addAttribute("itemsTotal", itemsTotal);

        model.addAttribute("totalConsistent", totalConsistent);

        return "admin/order_detail";
    }
}