package com.project.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.inventory.model.Product;
import com.project.inventory.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listProducts", service.getAllProducts());
        return "index";
    }

    // ADD PRODUCT PAGE
    @GetMapping("/new")
    public String showNewProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add_product";
    }

    // UPDATE PAGE
    @GetMapping("/edit/{id}")
    public String showEditProductPage(@PathVariable Long id, Model model) {

        Product product = service.getProductById(id);

        model.addAttribute("product", product);

        return "update_product";
    }

    // SAVE / UPDATE
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {

        service.saveProduct(product);

        return "redirect:/";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        service.deleteProduct(id);

        return "redirect:/";
    }
}