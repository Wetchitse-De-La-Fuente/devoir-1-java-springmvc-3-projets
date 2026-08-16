package com.wetchitse.stockpilot.controller;

import com.wetchitse.stockpilot.entity.Product;
import com.wetchitse.stockpilot.service.StockService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("products", stockService.products());
        model.addAttribute("movements", stockService.movements());
        model.addAttribute("productCount", stockService.productCount());
        model.addAttribute("totalUnits", stockService.totalUnits());
        model.addAttribute("lowStock", stockService.lowStockCount());
        model.addAttribute("stockValue", stockService.stockValue());
        return "dashboard";
    }

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", stockService.products());
        return "products/list";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        return "products/form";
    }

    @GetMapping("/products/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("product", stockService.product(id));
        return "products/form";
    }

    @PostMapping("/products/save")
    public String save(@ModelAttribute Product product) {
        stockService.saveProduct(product);
        return "redirect:/products";
    }

    @PostMapping("/products/delete/{id}")
    public String delete(@PathVariable Long id) {
        stockService.deleteProduct(id);
        return "redirect:/products";
    }

    @GetMapping("/movements")
    public String movements(Model model) {
        model.addAttribute("movements", stockService.movements());
        return "movements/list";
    }

    @GetMapping("/movements/new")
    public String newMove(Model model) {
        model.addAttribute("products", stockService.products());
        return "movements/form";
    }

    @PostMapping("/movements/save")
    public String move(
            @RequestParam Long productId,
            @RequestParam String type,
            @RequestParam int quantity,
            @RequestParam(required = false) String note
    ) {
        stockService.move(productId, type, quantity, note);
        return "redirect:/movements";
    }
}
