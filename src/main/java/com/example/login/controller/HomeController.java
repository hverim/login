package com.example.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/") //localhost:8080/ 으로 들어오면
    public String home() {
        return "home"; //templates/home.html 을 보여줌
    }
}
