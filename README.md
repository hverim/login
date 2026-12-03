# 회원가입 / 로그인 시스템

스프링 입문 강의에서 만든 회원 관리 예제(hello-spring)를 바탕으로,
아이디·비밀번호 기반 회원가입과 세션 로그인을 구현한 프로젝트입니다.

## 기술 스택
- Java 21, Spring Boot 4
- Spring Web MVC, Thymeleaf
- Spring Data JPA, H2 (메모리 DB)
- spring-security-crypto (BCrypt)

## 구현 기능
- 회원가입: 비밀번호 확인 일치 검사, 아이디 중복 체크, 에러 메시지 화면 표시
- 비밀번호 암호화: BCrypt로 해시해서 저장 (평문 저장 X)
- 로그인 / 로그아웃: HttpSession 기반
- 로그인 상태 표시: 홈 화면에 "OOO님 환영합니다!"
- 접근 제한: 로그인하지 않으면 회원 목록 페이지 접근 불가
- 테스트: 회원가입, 중복 아이디, 로그인 성공/실패

## 강의 코드에서 참고한 부분
- Controller - Service - Repository 계층 구조
- Member 엔티티, 회원가입 중복 검증 로직(validateDuplicateMember)
- Spring Data JPA Repository (findByName → findByLoginId)
- 회원가입 폼 / 회원 목록 화면 (Thymeleaf)
- 테스트 코드 구조 (MemberServiceIntegrationTest의 @SpringBootTest, @Transactional, Given/When/Then)

## 강의 코드에서 발전시킨 부분
- 이름(name) → 로그인 아이디(loginId) + 비밀번호(password)
- 비밀번호 확인, BCrypt 암호화
- 세션 로그인 / 로그아웃, 비로그인 접근 제한
- SpringConfig의 @Bean 직접 등록 대신 @Service 컴포넌트 스캔 사용
- ddl-auto=create로 테이블 자동 생성 (강의에서는 SQL로 직접 생성)
- 로그인 관련 테스트 추가

피드백 반영
- 
- OAuth2 / JWT 구현 포기!!! -> 기본 회원가입·로그인에 집중
- 작업 단위 커밋: 기능별로 커밋을 나눠서 진행

## 개발 과정 
어떻게 구현할 지 알아보던 중에
OAuth2, JWT 같은 기능을 알게 되면서 욕심이 생김

쌩쌩쌩초보인 내가 구현할 수 있을지 한 번 전체 코드를 보고 싶어서
클로드에게 전체 빌딩을 한 번 맡겨 봤는데.....

-> 포기!

좌절을 크게 맛본 후 다시 겸손하게 기본에 충실한 프로젝트로 전환함

유튜브 강의 및 AI를 활용해 개념을 익혔고

코드는 단계별로 설명을 들으며 직접 작성해서 확인함

테스트 코드는 강의에서 배웠던 걸 응용해서 사용!!

다음 프로젝트에서는 혼자서도 챡챡 바로 해내는 것이 목표..........

## 실행 방법
1. LoginApplication 실행
2. http://localhost:8080 접속
3. DB 확인: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:logindb, 사용자명: sa)

## 다음 목표 (할 수 있으면 조케따....)
- Spring Security 적용
- JWT 기반 인증
- 소셜 로그인 (OAuth2)
- 입력값 검증 강화 (비밀번호 길이 등, Bean Validation)