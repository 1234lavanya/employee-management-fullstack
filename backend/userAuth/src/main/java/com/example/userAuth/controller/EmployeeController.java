package com.example.userAuth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.userAuth.dto.CommonResponseDto;
import com.example.userAuth.dto.EmployeeDto;
import com.example.userAuth.dto.EmployeeUpdateDto;
import com.example.userAuth.service.EmployeeService;
@RestController
@RequestMapping("/Employee/Details")
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	@PostMapping("/createEmployee")
	public CommonResponseDto<?>CreateEmployee(@RequestBody EmployeeDto employeeDto){
		return employeeService.CreateEmployee(employeeDto);
	}
	 @GetMapping("/getAllEmployees")
	    public CommonResponseDto<?> getAllEmployees() {
	        return employeeService.getAllEmployees();
	    }
	 @GetMapping("/getEmployeeById")
	    public CommonResponseDto<?> getEmployeeById(@RequestParam Long id) {
	        return employeeService.getEmployeeById(id);
	    }
	 @PutMapping("/updateEmplyeeById")
	    public CommonResponseDto<?> updateEmplyeeById(@RequestParam Long id, @RequestBody EmployeeUpdateDto employeeDto) {
	        return employeeService.updateEmplyeeById(id, employeeDto);
	    }
	  @DeleteMapping("/deleteEmployee")
	    public CommonResponseDto<?> deleteEmployee(@RequestParam Long id) {
	        return employeeService.deleteEmployee(id);
	    }
}
