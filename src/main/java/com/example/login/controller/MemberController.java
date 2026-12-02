package com.example.login.controller;

import com.example.login.domain.Member;
import com.example.login.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    //회원가입 화면 보여주기 (GET: 조회)
    @GetMapping("/members/new")
    public String signupForm() {
        return "members/signupForm";
    }

    //회원가입 처리 (POST: 데이터 등록)
    @PostMapping("/members/new")
    public String signup(MemberForm form, Model model) {

        //비밀번호와 비밀번호 확인이 다르면 가입 화면으로 다시 보냄
        if (!form.getPassword().equals(form.getPasswordConfirm())) {
            model.addAttribute("errorMessage", "비밀번호가 일치하지 않습니다.");
            return "members/signupForm";
        }

        Member member = new Member();
        member.setLoginId(form.getLoginId());
        member.setPassword(form.getPassword());

        try {
            memberService.join(member);
        } catch (IllegalStateException e) {
            //서비스에서 던진 "이미 사용 중인 아이디입니다." 를 화면에 전달
            model.addAttribute("errorMessage", e.getMessage());
            return "members/signupForm";
        }

        return "redirect:/"; //가입 성공하면 홈으로
    }

    //회원 목록 (로그인한 사람만 볼 수 있음)
    @GetMapping("/members")
    public String list(Model model, HttpSession session) {

        //세션에 로그인 정보가 없으면 = 로그인 안 한 사람 → 로그인 화면으로 보냄
        if (session.getAttribute("loginMember") == null) {
            return "redirect:/login";
        }

        List<Member> members = memberService.findMembers();
        model.addAttribute("members", members);
        return "members/memberList";
    }
}
