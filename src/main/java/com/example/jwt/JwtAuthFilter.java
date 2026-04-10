package com.example.jwt;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter{

	private final JwtUtil jwtUtil;
	
	public JwtAuthFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}
	
	
	@Override
	protected void doFilterInternal(
			HttpServletRequest request, 
			HttpServletResponse response, 
			FilterChain filterChain) throws ServletException, IOException {
		
		// 송금 할 때 경로 검사하는걸로 하고.
		System.out.println("----------------myFilter------------");
		String uri = request.getRequestURI();
		System.out.println("실행 됐나? 11");
		if(!uri.startsWith("/api/")) {
			System.out.println("실행 됐나? 22");
			filterChain.doFilter(request,  response);
			System.out.println("실행 됐나? 33");
			return;
		}
		
		String header = request.getHeader("Authorization");
		System.out.println("토큰 : "+header);
		
		// 토큰 검사1
		if(header == null || !header.startsWith("Bearer ")) {
			System.out.println("여기서 걸림 1");
			sendError(response, "HeaderbearerError");
			return;
		}
		
		// bearer 제거
		String token = header.substring(7);
		System.out.println(token);
		// 토큰 검사 2
		try {
	        if (jwtUtil.isValid(token)) {
	        	System.out.println("여기서 걸림 2");
	            filterChain.doFilter(request, response);
	        } else {
	        	System.out.println("여기서 걸림 3");
	            sendError(response, "INVALID_TOKEN");
	        }
	    } catch (io.jsonwebtoken.ExpiredJwtException e) {
	        // 토큰이 만료되었을 때만 실행됨
	    	System.out.println("여기서 걸림 4");
	        sendError(response, "TOKEN_EXPIRED");
	    }
		
	
		
	}
	
	private void sendError(HttpServletResponse response, String message) throws IOException{
		System.out.println("체크용");
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json; charset=UTF-8");
		response.getWriter().write("{\"message\": \"" + message + "\"}");
	}

	
}
