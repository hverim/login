package com.example.login.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        //세션에서 로그인한 아이디를 꺼내서 화면에 전달 (로그인 안 했으면 null)
        model.addAttribute("loginMember", session.getAttribute("loginMember"));
        return "home";
    }
}
