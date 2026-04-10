package com.example.service;

import org.springframework.stereotype.Service;

import com.example.dao.IMemberDao;
import com.example.dto.MemberDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HeadService {

	private final IMemberDao iMemberDao;
	
	// boolean, int, String..... 뭘쓰는게 좋지...................................................
	// 회원가입 하기
	public String regist(String username, String password, String nickname) {	
		int result = iMemberDao.insert(username, password, nickname);
		if(result == 1) {
			return "success";
		}
		return "fail";
	}
	
	
	// 아이디로 멤버 정보만 뽑깅
	public MemberDto login(String username) {
		MemberDto dto = iMemberDao.getmember(username);
		return dto;
	}
	
}
