package com.example.login.controller;

import com.example.login.domain.Member;
import com.example.login.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    private final MemberService memberService;

    public LoginController(MemberService memberService) {
        this.memberService = memberService;
    }

    //로그인 화면
    @GetMapping("/login")
    public String loginForm() {
        return "login/loginForm";
    }
    //로그인 처리 (아이디, 비밀번호를 담을 그릇은 회원가입 때 만든 MemberForm 재사용)
    @PostMapping("/login")
    public String login(MemberForm form, HttpSession session, Model model) {
        try {
            Member member = memberService.login(form.getLoginId(), form.getPassword());
            session.setAttribute("loginMember", member.getLoginId()); //세션에 로그인한 아이디 저장
            return "redirect:/";
        } catch (IllegalStateException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "login/loginForm";
        }
    }
    //로그아웃: 세션(메모장)을 통째로 버림
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
