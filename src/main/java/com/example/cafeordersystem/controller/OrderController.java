package com.example.cafeordersystem.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.cafeordersystem.entity.Order;
import com.example.cafeordersystem.entity.OrderItem;
import com.example.cafeordersystem.form.OrderForm;
import com.example.cafeordersystem.model.Cart;
import com.example.cafeordersystem.service.CartService;
import com.example.cafeordersystem.service.OrderPreparationService;
import com.example.cafeordersystem.service.OrderService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validator;

@Controller
public class OrderController {

    private static final String CHECKOUT_TOKEN_KEY = "checkoutToken";

    private static final String LAST_ORDER_ID_KEY = "lastOrderId";

    private static final String LAST_ORDER_TOKEN_KEY = "lastOrderToken";

    private final CartService cartService;

    private final OrderPreparationService orderPreparationService;

    private final OrderService orderService;

    private final Validator validator;

    public OrderController(CartService cartService, OrderPreparationService orderPreparationService,
            OrderService orderService, Validator validator) {

        this.cartService = cartService;

        this.orderPreparationService = orderPreparationService;

        this.orderService = orderService;

        this.validator = validator;
    }

    // =====================================
    // 8.10 注文入力画面
    // =====================================

    @GetMapping("/customer/order")
    public String showOrderForm(HttpSession session, Model model) {

        if (!orderPreparationService.hasCartItems(session)) {

            return "redirect:/customer/cart";
        }

        OrderForm draft = orderPreparationService.getDraft(session);

        if (draft == null) {

            draft = new OrderForm();
        }

        model.addAttribute("orderForm", draft);

        addCartAttributes(model, session);

        return "customer/order_form";
    }

    // =====================================
    // 8.10 注文者情報の検証
    // =====================================

    @PostMapping("/customer/order/confirm")
    public String validateOrder(@Valid @ModelAttribute("orderForm") OrderForm orderForm, BindingResult bindingResult,
            HttpSession session, Model model) {

        if (!orderPreparationService.hasCartItems(session)) {

            return "redirect:/customer/cart";
        }

        if (bindingResult.hasErrors()) {

            addCartAttributes(model, session);

            return "customer/order_form";
        }

        orderPreparationService.saveDraft(orderForm, session);

        // 入力を再提出したら新しい注文トークンを使用

        session.removeAttribute(CHECKOUT_TOKEN_KEY);

        return "redirect:/customer/order/confirm";
    }

    // =====================================
    // 8.10 注文確認 + 8.11 トークン生成
    // =====================================

    @GetMapping("/customer/order/confirm")
    public String showOrderConfirmation(HttpSession session, Model model) {

        if (!orderPreparationService.hasCartItems(session)) {

            return "redirect:/customer/cart";
        }

        OrderForm draft = orderPreparationService.getDraft(session);

        if (draft == null) {

            return "redirect:/customer/order";
        }

        Object token = session.getAttribute(CHECKOUT_TOKEN_KEY);

        if (!(token instanceof String)) {

            token = UUID.randomUUID().toString();

            session.setAttribute(CHECKOUT_TOKEN_KEY, token);
        }

        model.addAttribute("orderForm", draft);

        model.addAttribute("requestToken", token);

        addCartAttributes(model, session);

        return "customer/order_confirm";
    }

    // =====================================
    // 8.11 注文確定
    // =====================================

    @PostMapping("/customer/order/place")
    public String placeOrder(@RequestParam("requestToken") String requestToken, Authentication authentication,
            HttpSession session, RedirectAttributes redirectAttributes) {

        String username = authentication.getName();

        // すでに確定した同じリクエストか確認

        Object lastToken = session.getAttribute(LAST_ORDER_TOKEN_KEY);

        Object lastId = session.getAttribute(LAST_ORDER_ID_KEY);

        if (requestToken.equals(lastToken) && lastId instanceof Long) {

            return "redirect:/customer/order/saved";
        }

        // 現在のSessionトークンを確認

        Object expectedToken = session.getAttribute(CHECKOUT_TOKEN_KEY);

        if (!requestToken.equals(expectedToken)) {

            redirectAttributes.addFlashAttribute("orderError", "注文リクエストが無効です。" + "確認画面からやり直してください。");

            return "redirect:/customer/order/confirm";
        }

        if (!orderPreparationService.hasCartItems(session)) {

            return "redirect:/customer/cart";
        }

        OrderForm draft = orderPreparationService.getDraft(session);

        if (draft == null) {

            return "redirect:/customer/order";
        }

        // Session内の注文者情報も再検証する

        List<ConstraintViolation<OrderForm>> errors = validator.validate(draft).stream().toList();

        if (!errors.isEmpty()) {

            redirectAttributes.addFlashAttribute("orderError", "注文者情報を再確認してください。");

            return "redirect:/customer/order";
        }

        Cart cart = cartService.getCart(session);

        try {

            Order savedOrder = orderService.placeOrder(draft, cart, username, requestToken);

            session.setAttribute(LAST_ORDER_ID_KEY, savedOrder.getId());

            session.setAttribute(LAST_ORDER_TOKEN_KEY, requestToken);

            session.removeAttribute(CHECKOUT_TOKEN_KEY);

            // 8.11ではカートを削除しない

            return "redirect:/customer/order/saved";

        } catch (DataIntegrityViolationException ex) {

            // 同時送信などにより、同じトークンが
            // すでにDBへ登録されている場合を確認

            Order existing = orderService.findOwnedOrderByToken(requestToken, username);

            if (existing != null) {

                session.setAttribute(LAST_ORDER_ID_KEY, existing.getId());

                session.setAttribute(LAST_ORDER_TOKEN_KEY, requestToken);

                session.removeAttribute(CHECKOUT_TOKEN_KEY);

                return "redirect:/customer/order/saved";
            }

            redirectAttributes.addFlashAttribute("orderError", "注文を保存できませんでした。" + "入力内容を確認してください。");

            return "redirect:/customer/order/confirm";

        } catch (IllegalStateException ex) {

            redirectAttributes.addFlashAttribute("orderError", ex.getMessage());

            return "redirect:/customer/order/confirm";
        }
    }

    // =====================================
    // 8.11 注文保存結果
    // =====================================

    @GetMapping("/customer/order/saved")
    public String showSavedOrder(Authentication authentication, HttpSession session, Model model) {

        Object value = session.getAttribute(LAST_ORDER_ID_KEY);

        if (!(value instanceof Long orderId)) {

            return "redirect:/customer/cart";
        }

        Order order;

        try {

            order = orderService.getOrderForCustomer(orderId, authentication.getName());

        } catch (IllegalStateException ex) {

            return "redirect:/customer/cart";
        }

        List<OrderItem> items = orderService.getOrderItems(order.getId());

        model.addAttribute("order", order);

        model.addAttribute("orderItems", items);

        return "customer/order_saved";
    }

    // =====================================
    // カート情報をModelへ渡す
    // =====================================

    private void addCartAttributes(Model model, HttpSession session) {

        Cart cart = cartService.getCart(session);

        model.addAttribute("cartItems", cart.getItems());

        model.addAttribute("itemCount", cart.getItemCount());

        model.addAttribute("totalQuantity", cart.getTotalQuantity());

        model.addAttribute("totalAmount", cart.getTotalAmount());
    }
}