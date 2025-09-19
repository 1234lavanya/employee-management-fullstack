package com.example.userAuth.service;

import org.springframework.stereotype.Service;

import com.example.userAuth.dto.CommonResponseDto;
import com.example.userAuth.dto.EmployeeDto;
import com.example.userAuth.dto.EmployeeUpdateDto;

@Service
public interface EmployeeService {

	CommonResponseDto<?> CreateEmployee(EmployeeDto employeeDto);

	CommonResponseDto<?> getAllEmployees();

	CommonResponseDto<?> getEmployeeById(Long id);

	CommonResponseDto<?> updateEmplyeeById(Long id, EmployeeUpdateDto employeeDto);

	CommonResponseDto<?> deleteEmployee(Long id);

}
