package com.example.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.MemberDto;
import com.example.jwt.JwtUtil;
import com.example.service.HeadService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class LoginController {
	
	private final HeadService headService;
	private final JwtUtil jwtUtil;
	
	@PostMapping("/login")
	public Map<String, String> logined(
			@RequestBody Map<String, String> data,
			HttpServletResponse response) {
		
		MemberDto memberDto = headService.login(data.get("username"));
		if(memberDto == null) {
			return Map.of("loginmsg", "아이디가 틀립니다.");	// -> 원랜 아이디 또는 비번이 틀리다 적어야 하지만 나는 어디가 틀린지 알아야하기 때문에~
		}
		
		// security 아직 안했으니 나중에 적용
		if(memberDto.getPassword().equals(data.get("password"))) {
			
			String role = memberDto.getRole().substring(5);
			String token = jwtUtil.generateToken(memberDto.getUsername(), role);
			// System.out.println("토큰 -> " + token);
			response.setHeader("Authorization", "Bearer " + token);
			// System.out.println(response.getHeader("Authorization"));
			
			return Map.of("loginmsg", "로그인되었습니다.",
						  "username", memberDto.getUsername(),
						  "nickname", memberDto.getNickname(),
						  "role", role,
						  "token", token);
		}
		
		return Map.of("loginmsg", "아이디 또는 비밀번호가 틀립니다.");
	}
	
}
