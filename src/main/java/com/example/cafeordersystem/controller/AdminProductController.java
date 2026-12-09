package com.example.cafeordersystem.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.cafeordersystem.entity.Product;
import com.example.cafeordersystem.form.ProductForm;
import com.example.cafeordersystem.service.ProductService;
import com.example.cafeordersystem.type.ProductCategory;

import jakarta.validation.Valid;

@Controller
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {

        this.productService = productService;
    }

    // =====================================
    // 商品管理一覧
    // =====================================

    @GetMapping("/admin/products")
    public String showProductManagement(Model model) {

        model.addAttribute("products", productService.getAllProducts());

        model.addAttribute("productCount", productService.getProductCount());

        model.addAttribute("activeProductCount", productService.getActiveProductCount());

        return "admin/product_management";
    }

    // =====================================
    // 商品登録フォーム
    // =====================================

    @GetMapping("/admin/products/new")
    public String showCreateForm(Model model) {

        model.addAttribute("productForm", new ProductForm());

        prepareFormModel(model, false, null);

        return "admin/product_form";
    }

    // =====================================
    // 商品新規登録
    // =====================================

    @PostMapping("/admin/products/new")
    public String createProduct(@Valid @ModelAttribute("productForm") ProductForm productForm,
            BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            prepareFormModel(model, false, null);

            return "admin/product_form";
        }

        try {

            Product savedProduct = productService.createProduct(productForm);

            redirectAttributes.addFlashAttribute("successMessage", "商品ID " + savedProduct.getId() + " を登録しました。");

            return "redirect:/admin/products";

        } catch (IllegalArgumentException ex) {

            bindingResult.rejectValue("name", "duplicate", ex.getMessage());

            prepareFormModel(model, false, null);

            return "admin/product_form";

        } catch (DataIntegrityViolationException ex) {

            bindingResult.reject("databaseError", "商品を登録できませんでした。" + "商品名の重複や入力内容を確認してください。");

            prepareFormModel(model, false, null);

            return "admin/product_form";
        }
    }

    // =====================================
    // 商品編集フォーム
    // =====================================

    @GetMapping("/admin/products/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {

        try {

            Product product = productService.getProductById(id);

            model.addAttribute("productForm", ProductForm.fromProduct(product));

            prepareFormModel(model, true, id);

            return "admin/product_form";

        } catch (IllegalStateException ex) {

            redirectAttributes.addFlashAttribute("errorMessage", "指定された商品が見つかりません。");

            return "redirect:/admin/products";
        }
    }

    // =====================================
    // 商品更新
    // =====================================

    @PostMapping("/admin/products/{id}/edit")
    public String updateProduct(@PathVariable("id") Long id,
            @Valid @ModelAttribute("productForm") ProductForm productForm, BindingResult bindingResult, Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            prepareFormModel(model, true, id);

            return "admin/product_form";
        }

        try {

            productService.updateProduct(id, productForm);

            redirectAttributes.addFlashAttribute("successMessage", "商品情報を更新しました。");

            return "redirect:/admin/products";

        } catch (IllegalArgumentException ex) {

            bindingResult.rejectValue("name", "duplicate", ex.getMessage());

            prepareFormModel(model, true, id);

            return "admin/product_form";

        } catch (IllegalStateException ex) {

            redirectAttributes.addFlashAttribute("errorMessage", "編集対象の商品が見つかりません。");

            return "redirect:/admin/products";

        } catch (DataIntegrityViolationException ex) {

            bindingResult.reject("databaseError", "商品を更新できませんでした。" + "入力内容を確認してください。");

            prepareFormModel(model, true, id);

            return "admin/product_form";
        }
    }

    // =====================================
    // 販売停止・販売再開
    // =====================================

    @PostMapping("/admin/products/{id}/toggle")
    public String toggleActive(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {

        try {

            boolean active = productService.toggleActive(id);

            if (active) {

                redirectAttributes.addFlashAttribute("successMessage", "商品を販売再開しました。");

            } else {

                redirectAttributes.addFlashAttribute("successMessage", "商品を販売停止しました。");
            }

        } catch (IllegalStateException ex) {

            redirectAttributes.addFlashAttribute("errorMessage", "指定された商品が見つかりません。");
        }

        return "redirect:/admin/products";
    }

    // =====================================
    // フォーム表示用の共通設定
    // =====================================

    private void prepareFormModel(Model model, boolean editing, Long productId) {

        model.addAttribute("editing", editing);

        model.addAttribute("productId", productId);

        model.addAttribute("categories", ProductCategory.values());

        if (editing) {

            model.addAttribute("formAction", "/admin/products/" + productId + "/edit");

        } else {

            model.addAttribute("formAction", "/admin/products/new");
        }
    }
}