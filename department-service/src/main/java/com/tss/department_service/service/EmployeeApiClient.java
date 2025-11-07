package com.tss.department_service.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.tss.department_service.dto.EmployeeDto;

@FeignClient(name = "employee-service")
public interface EmployeeApiClient {

	@GetMapping("/empservice/-employees/department/{deptId}")
	public List<EmployeeDto> getEmployeesByDepartment(@PathVariable Long deptId);
	
	@GetMapping("/empservice/-employees/{empId}")
	public EmployeeDto getEmployeeById(@PathVariable Long empId);

}
