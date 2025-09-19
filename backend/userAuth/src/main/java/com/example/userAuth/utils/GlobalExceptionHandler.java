package com.example.userAuth.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.userAuth.dto.CommonResponseDto;
@ControllerAdvice
public class GlobalExceptionHandler {
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<CommonResponseDto<String>> handleValidationExceptions(
	            MethodArgumentNotValidException ex) {

	        String errorMessage = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();

	        CommonResponseDto<String> response = new CommonResponseDto<>();
	        response.setStatusCode("FAILED");
	        response.setStatusdescription(errorMessage);

	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
	}

