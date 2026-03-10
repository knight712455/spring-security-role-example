package com.example.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MemberController {

    @GetMapping("/member/list")
    public String list() {
        return "member/list";
    }

    @GetMapping("/member/detail")
    public String detail() {
        return "member/detail";
    }
}