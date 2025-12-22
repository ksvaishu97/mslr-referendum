package com.mslr.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/secure-test")
    public String secure() {
        return "JWT is valid!";
    }
}
