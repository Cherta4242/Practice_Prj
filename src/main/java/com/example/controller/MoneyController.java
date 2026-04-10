package com.example.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.dao.IMemberDao;
import com.example.dto.MemberDto;
import com.example.jwt.JwtUtil;

import lombok.RequiredArgsConstructor;

@Controller
//@RequestMapping("/api")
@RequiredArgsConstructor
public class MoneyController {
	
	private final JwtUtil jwtUtil;
	private final IMemberDao iMemberDao;
	
	
	
	@GetMapping("/depositPage")
	public String depositPage() {
		return "deposit";
	}
	
	
	
	// show Interface
	@GetMapping("/api/showitp")
	@ResponseBody
	public Map<String, Object> getMyInfo(
			@RequestHeader("Authorization") String header) {
		System.out.println("showitp실행됨");
	    String token = header.substring(7);
	    String username = jwtUtil.getUsername(token);
	    
	    MemberDto dto = iMemberDao.getmember(username);
	    
	    return Map.of(
	    		"username", dto.getUsername(),
	    		"nickname", dto.getNickname(),
	    		"role", dto.getRole(),
	    		"money", dto.getMoney()
	    		);
	}
	
	// 토큰으로 아이디 받아오고, 그걸로 select해서 dto뽑아오고, 그걸로 돈 확인하고, 그걸로 입금할 돈 더해서 업데이트 하기.
	// 즉, 입금할 돈과 토큰만 받으면 된다는거지.
	@ResponseBody
	@PostMapping("/api/deposit")
	public String deposit(
	        @RequestHeader("Authorization") String header,
	        @RequestBody Map<String, Object> data) {
		
	    	System.out.println("deposit서블릿입장");
	    try {
	        Object moneyObj = data.get("money");
	        int money = Integer.parseInt(String.valueOf(moneyObj));
	        String token = header.substring(7);
	        String username = jwtUtil.getUsername(token);
	        
	        System.out.println("입금 시도 유저: " + username + ", 금액: " + money);
	        
	        
	        int result = iMemberDao.deposit(username, money);
	        
	        if(result == 1) {
	        	System.out.println("성공");
	        	return "입금성공";
	        }else {	        	
	        	System.out.println("실패");
	        	return "실패";
	        }

	    } catch (Exception e) {
	        e.printStackTrace(); // STS 콘솔에 에러 출력
	        return "에러발생: " + e.getMessage(); // 브라우저 알림창으로 에러 전달
	    }
	}
	
	
	// 송금 페이지
	@GetMapping("/transferPage")
	public String transferPage() {
		return "transfer";
	}
	
	
	
	
}
