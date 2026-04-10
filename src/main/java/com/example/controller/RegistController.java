package com.example.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.service.HeadService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
public class RegistController {
	
	private final HeadService headService;
	
	@PostMapping("/regist")
	@ResponseBody
	public Map<String, String> regist(
			@RequestBody Map<String, String> data) {
		
	    
	    String username = data.get("username");
	    String password = data.get("password");
	    String nickname = data.get("nickname");
	    String result = headService.regist(username, password, nickname);
	    
	    if(result.equals("success")) {
	    	return Map.of("msg", "회원가입이 완료되었습니다.");
	    }
	    return Map.of("msg", "회원가입 실패");
	}
	
}
