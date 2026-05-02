package com.mahesh.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String home() {
        return "Welcome Home";
    }

    @GetMapping("/about")
    public String about() {
        return "About Page";
    }

    @GetMapping("/contact")
    public String contact() {
        return "Contact Page";
    }

    @GetMapping("/help")
    public String help() {
        return "Help Page";
    }
}