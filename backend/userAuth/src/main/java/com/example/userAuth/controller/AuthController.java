package com.example.userAuth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.userAuth.dto.AuthDto;
import com.example.userAuth.dto.CommonResponseDto;
import com.example.userAuth.dto.LoginDto;
import com.example.userAuth.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/UserRegistration/Creation")
public class AuthController {
	@Autowired
	AuthService authService;
@PostMapping("/RegisterUser")
public CommonResponseDto<?>RegisterUser(@Valid @RequestBody AuthDto authDto){
	return authService.RegisterUser(authDto);
}
@PostMapping("/login")
public CommonResponseDto<?> login(@RequestBody LoginDto dto) {
    return authService.login(dto);
}

}
