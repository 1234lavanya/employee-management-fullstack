package com.example.userAuth.serviceImpl;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.userAuth.dto.AuthDto;
import com.example.userAuth.dto.CommonResponseDto;
import com.example.userAuth.dto.LoginDto;
import com.example.userAuth.entity.UserEntity;
import com.example.userAuth.repository.AuthRepository;
import com.example.userAuth.security.jwt.JwtUtil;
import com.example.userAuth.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {
@Autowired
AuthRepository authRepository;
@Autowired
private BCryptPasswordEncoder passwordEncoder;
@Autowired private JwtUtil jwtUtil;
	@Override
	public CommonResponseDto<?> RegisterUser(AuthDto authDto) {
		  CommonResponseDto<String> response = new CommonResponseDto<>();

		    Optional<UserEntity> existingUser = authRepository.findByUserEmailOrUserPhone(
		            authDto.getUserEmail(), authDto.getUserPhone());

		    if (existingUser.isPresent()) {
		        response.setStatusCode("FAILED");
		        response.setStatusdescription("User already exists with this email or phone.");
		        return response;
		    }

		    UserEntity newUser = new UserEntity();
		    newUser.setUserName(authDto.getUserName());
		    newUser.setUserEmail(authDto.getUserEmail());
		    newUser.setUserPhone(authDto.getUserPhone());
		    newUser.setUserPassword(passwordEncoder.encode(authDto.getUserPassword()));
		    newUser.setStatus("PENDING_VERIFICATION");
		    newUser.setRole(authDto.getRole());

		    authRepository.save(newUser);

		    response.setStatusCode("SUCCESS");
		    response.setStatusdescription("User registered successfully. Please verify your email/phone.");
		    return response;
		}
	@Override
	public CommonResponseDto<?> login(LoginDto dto) {
		 CommonResponseDto<Map<String,Object>> resp = new CommonResponseDto<>();
	        Optional<UserEntity> opt = authRepository.findByUserEmail(dto.getUserEmail());

	        if (opt.isEmpty()) {
	            resp.setStatusCode("FAILED");
	            resp.setStatusdescription("Invalid credentials");
	            return resp;
	        }

	        UserEntity user = opt.get();
	        if (!passwordEncoder.matches(dto.getUserPassword(), user.getUserPassword())) {
	            resp.setStatusCode("FAILED");
	            resp.setStatusdescription("Invalid credentials");
	            return resp;
	        }

	        String token = jwtUtil.generateToken(user.getUserEmail(), user.getRole(), user.getUserId());

	        Map<String,Object> data = new HashMap<>();
	        data.put("token", token);
	        data.put("role", user.getRole());
	        data.put("userId", user.getUserId());

	        resp.setStatusCode("SUCCESS");
	        resp.setStatusdescription("Login successful");
	        resp.setResponseData(data);
	        return resp;
	    }
	}
