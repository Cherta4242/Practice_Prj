package com.example.dto;

import lombok.Data;

@Data
public class MemberDto {
	
	private String username;
	private String password;
	private String nickname;
	private String role;
	private String money;
}
