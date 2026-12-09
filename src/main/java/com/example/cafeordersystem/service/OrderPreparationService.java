package com.example.cafeordersystem.service;

import org.springframework.stereotype.Service;

import com.example.cafeordersystem.form.OrderForm;
import com.example.cafeordersystem.model.Cart;

import jakarta.servlet.http.HttpSession;

@Service
public class OrderPreparationService {

    private static final String ORDER_DRAFT_KEY = "orderDraft";

    private final CartService cartService;

    public OrderPreparationService(CartService cartService) {

        this.cartService = cartService;
    }

    // カートが注文入力可能な状態か確認

    public boolean hasCartItems(HttpSession session) {

        Cart cart = cartService.getCart(session);

        return !cart.isEmpty();
    }

    // 注文者情報をSessionへ一時保存

    public void saveDraft(OrderForm form, HttpSession session) {

        OrderForm draft = new OrderForm();

        draft.setCustomerName(form.getCustomerName().trim());

        draft.setEmail(form.getEmail().trim());

        draft.setPhoneNumber(form.getPhoneNumber().trim());

        session.setAttribute(ORDER_DRAFT_KEY, draft);
    }

    // 保存済みの注文者情報を取得

    public OrderForm getDraft(HttpSession session) {

        Object value = session.getAttribute(ORDER_DRAFT_KEY);

        if (value instanceof OrderForm draft) {

            return draft;
        }

        return null;
    }

    // 注文者情報の下書きを削除

    public void clearDraft(HttpSession session) {

        session.removeAttribute(ORDER_DRAFT_KEY);
    }
}