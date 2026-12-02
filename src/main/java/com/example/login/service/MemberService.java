package com.example.login.service;

import com.example.login.domain.Member;
import com.example.login.repository.MemberRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service       //스프링이 이 클래스를 "서비스"로 등록하고 관리해줌
@Transactional //DB 작업 중 에러가 나면 전부 되돌림

public class MemberService {
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); //비밀번호 암호화 도구
    //생성자 주입: 스프링이 MemberRepository를 알아서 넣어줌
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    /**
     * 회원가입
     */
    public Long join(Member member) {
        //같은 아이디가 이미 있으면 예외 발생
        memberRepository.findByLoginId(member.getLoginId())
                .ifPresent(m -> {
                    throw new IllegalStateException("이미 사용 중인 아이디입니다.");
                });
        //비밀번호를 암호화해서 저장 (평문 저장 X)
        member.setPassword(passwordEncoder.encode(member.getPassword()));
        memberRepository.save(member);
        return member.getId();
    }

    /**
     * 로그인
     */
    public Member login(String loginId, String password) {
        //아이디로 회원 찾기, 없으면 예외
        Member member = memberRepository.findByLoginId(loginId)
                .orElseThrow(() -> new IllegalStateException("아이디 또는 비밀번호가 틀렸습니다."));

        //입력한 비밀번호와 암호화된 비밀번호가 맞는지 비교
        if (!passwordEncoder.matches(password, member.getPassword())) {
            throw new IllegalStateException("아이디 또는 비밀번호가 틀렸습니다.");
        }

        return member;
    }

    /**
     * 전체 회원 조회
     */
    public List<Member> findMembers() {
        return memberRepository.findAll(); //JpaRepository가 기본으로 제공하는 메서드
    }
}
