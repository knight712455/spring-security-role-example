package com.example.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/product/list")
    public String list() {
        return "product/list";
    }

    @GetMapping("/product/add")
    public String add() {
        return "product/add";
    }
}