package com.example.userAuth.service;

import org.springframework.stereotype.Service;

import com.example.userAuth.dto.AuthDto;
import com.example.userAuth.dto.CommonResponseDto;
import com.example.userAuth.dto.LoginDto;

@Service
public interface AuthService {

	CommonResponseDto<?> RegisterUser(AuthDto authDto);

	CommonResponseDto<?> login(LoginDto dto);

}
