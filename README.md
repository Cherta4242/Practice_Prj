<h1>BMS PROJECT</h1>
<hr>
<h2>연습용 프로젝트입니다.</h2>
<a href="https://www.notion.so/greenjv427/4-9-33d3337038bc80d6b668db3a9c706902">과제 작업지시서</a>
<br><br>
# 🏦 BMS Practice Project

간단한 회원가입, 로그인(JWT), 입금 기능을 구현한 개인 연습 프로젝트입니다.

---

## 📌 주요 기능

* 회원가입
* 로그인 (JWT 토큰 발급)
* 토큰 기반 인증
* 입금 기능 (잔액 증가)

---

## ⚙️ 기술 스택

* Java 21
* Spring Boot
* MyBatis
* Oracle DB
* JWT
* Thymeleaf + JavaScript

---

## 🔐 인증 방식

* 로그인 시 JWT 토큰 발급
* 토큰은 브라우저 localStorage에 저장
* API 요청 시 `Authorization: Bearer {token}` 형태로 전송
* 서버에서 토큰 검증 후 사용자 인증 처리

---

## 💰 입금 기능

* JWT에서 username 추출
* 해당 사용자의 잔액을 DB에서 증가 처리

```sql
UPDATE bms_member
SET money = money + #{amount}
WHERE username = #{username};
```

---

## 🗂️ 테이블 구조

### bms_member

| 컬럼       | 설명   |
| -------- | ---- |
| id       | PK   |
| username | 아이디  |
| password | 비밀번호 |
| nickname | 닉네임  |
| role     | 권한   |
| money    | 잔액   |

---

## 🚀 실행 방법

1. DB 생성 (Oracle)
2. application.properties 설정
3. 프로젝트 실행
4. `/loginForm`, `/registForm` 통해 테스트

---

## 📎 참고

* JWT는 localStorage에 저장되며 자동 삭제되지 않음
* 토큰 만료 시 서버에서 401 응답 처리

---

## ✏️ 향후 개선

* Spring Security 적용
* 출금 기능 추가
* 거래 내역 테이블 설계
* 토큰 만료 자동 처리
