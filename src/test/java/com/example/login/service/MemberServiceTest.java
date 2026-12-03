package com.example.login.service;

import com.example.login.domain.Member;
import com.example.login.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

//강의(hello-spring)의 MemberServiceIntegrationTest 구조를 참고해서 작성
@SpringBootTest  //스프링 컨테이너와 테스트를 함께 실행
@Transactional   //테스트 끝나면 롤백 -> DB에 데이터 안 남음, 다음 테스트에 영향 X
class MemberServiceTest {

    @Autowired MemberService memberService;
    @Autowired MemberRepository memberRepository;

    @Test
    public void 회원가입() throws Exception {
        //Given
        Member member = new Member();
        member.setLoginId("hello");
        member.setPassword("1234");

        //When
        Long saveId = memberService.join(member);

        //Then
        Member findMember = memberRepository.findById(saveId).get();
        assertEquals(member.getLoginId(), findMember.getLoginId());
        //비밀번호가 평문(1234) 그대로 저장되지 않았는지 확인
        assertThat(findMember.getPassword()).isNotEqualTo("1234");
    }

    @Test
    public void 중복_회원_예외() throws Exception {
        //Given
        Member member1 = new Member();
        member1.setLoginId("spring");
        member1.setPassword("1234");

        Member member2 = new Member();
        member2.setLoginId("spring");
        member2.setPassword("5678");

        //When
        memberService.join(member1);
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> memberService.join(member2)); //예외가 발생해야 한다.

        //Then
        assertThat(e.getMessage()).isEqualTo("이미 사용 중인 아이디입니다.");
    }

    @Test
    public void 로그인_성공() throws Exception {
        //Given
        Member member = new Member();
        member.setLoginId("spring");
        member.setPassword("1234");
        memberService.join(member);

        //When
        Member loginMember = memberService.login("spring", "1234");

        //Then
        assertEquals("spring", loginMember.getLoginId());
    }

    @Test
    public void 로그인_실패_비밀번호_틀림() throws Exception {
        //Given
        Member member = new Member();
        member.setLoginId("spring");
        member.setPassword("1234");
        memberService.join(member);

        //When
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> memberService.login("spring", "0000")); //예외가 발생해야 한다.

        //Then
        assertThat(e.getMessage()).isEqualTo("아이디 또는 비밀번호가 틀렸습니다.");
    }
}