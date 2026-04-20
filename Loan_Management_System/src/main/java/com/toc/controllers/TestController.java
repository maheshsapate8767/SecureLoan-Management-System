package com.toc.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {


    @GetMapping("/admin/test")
    public String admin() {
        return "ADMIN ACCESS";
    }

    @GetMapping("/manager/test")
    public String manager() {
        return "MANAGER ACCESS";
    }

    @GetMapping("/customer/test")
    public String customer() {
        return "CUSTOMER ACCESS";
    }
}
