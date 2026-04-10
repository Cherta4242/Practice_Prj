package com.example.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.dto.MemberDto;

@Mapper
public interface IMemberDao {
	
	int insert(@Param("username")String username, @Param("password")String password, @Param("nickname")String nickname);
	
	MemberDto getmember(@Param("username")String username);
	
	int deposit(@Param("username")String username, @Param("money")int money);
}
