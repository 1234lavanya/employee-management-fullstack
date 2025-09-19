package com.example.userAuth.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.userAuth.dto.CommonResponseDto;
import com.example.userAuth.dto.EmployeeDto;
import com.example.userAuth.dto.EmployeeUpdateDto;
import com.example.userAuth.entity.EmployeeEntity;
import com.example.userAuth.repository.EmployeeRepository;
import com.example.userAuth.service.EmployeeService;

@Service
public class EmmployeeServiceImpl implements EmployeeService{
	@Autowired
	EmployeeRepository employeeRepository;

	@Override
	public CommonResponseDto<?> CreateEmployee(EmployeeDto employeeDto) {
		 CommonResponseDto<String> response = new CommonResponseDto<>();

	        if (employeeDto.getName() == null || employeeDto.getDepartment() == null) {
	            response.setStatusCode("FAILED");
	            response.setStatusdescription("Name and Department are required!");
	            return response;
	        }

	        EmployeeEntity employee = new EmployeeEntity();
	        employee.setName(employeeDto.getName());
	        employee.setDepartment(employeeDto.getDepartment());
	        employee.setSalary(employeeDto.getSalary());

	        employeeRepository.save(employee);

	        response.setStatusCode("SUCCESS");
	        response.setStatusdescription("Employee created successfully.");
	        return response;
	    }

	@Override
	public CommonResponseDto<?> getAllEmployees() {
		 CommonResponseDto<List<EmployeeEntity>> response = new CommonResponseDto<>();
	        List<EmployeeEntity> employees = employeeRepository.findAll();

	        if (employees.isEmpty()) {
	            response.setStatusCode("FAILED");
	            response.setStatusdescription("No employees found.");
	            response.setResponseData(employees);
	        } else {
	            response.setStatusCode("SUCCESS");
	            response.setStatusdescription("Employees retrieved successfully.");
	            response.setResponseData(employees);
	        }
	        return response;
	    }

	@Override
	public CommonResponseDto<?> getEmployeeById(Long id) {
		CommonResponseDto<EmployeeEntity> response = new CommonResponseDto<>();
        Optional<EmployeeEntity> employeeOpt = employeeRepository.findById(id);

        if (employeeOpt.isEmpty()) {
            response.setStatusCode("FAILED");
            response.setStatusdescription("Employee not found with ID: " + id);
        } else {
            response.setStatusCode("SUCCESS");
            response.setStatusdescription("Employee retrieved successfully.");
            response.setResponseData(employeeOpt.get());
        }
        return response;
    }

	@Override
	public CommonResponseDto<?> updateEmplyeeById(Long id, EmployeeUpdateDto employeeDto) {
		 CommonResponseDto<String> response = new CommonResponseDto<>();
	        Optional<EmployeeEntity> employeeOpt = employeeRepository.findById(id);

	        if (employeeOpt.isEmpty()) {
	            response.setStatusCode("FAILED");
	            response.setStatusdescription("Employee not found with ID: " + id);
	            return response;
	        }

	        EmployeeEntity employee = employeeOpt.get();
	        employee.setName(employeeDto.getName());
	        employee.setDepartment(employeeDto.getDepartment());
	        employee.setSalary(employeeDto.getSalary());

	        employeeRepository.save(employee);

	        response.setStatusCode("SUCCESS");
	        response.setStatusdescription("Employee updated successfully.");
	        return response;
	    }
	@Override
	public CommonResponseDto<?> deleteEmployee(Long id) {
		CommonResponseDto<String> response = new CommonResponseDto<>();
        Optional<EmployeeEntity> employeeOpt = employeeRepository.findById(id);

        if (employeeOpt.isEmpty()) {
            response.setStatusCode("FAILED");
            response.setStatusdescription("Employee not found with ID: " + id);
            return response;
        }

        employeeRepository.delete(employeeOpt.get());

        response.setStatusCode("SUCCESS");
        response.setStatusdescription("Employee deleted successfully.");
        return response;
    }
}
