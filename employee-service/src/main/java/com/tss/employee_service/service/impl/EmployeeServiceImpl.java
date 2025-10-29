package com.tss.employee_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.tss.employee_service.dto.DepartmentDto;
import com.tss.employee_service.dto.EmployeeApiResponse;
import com.tss.employee_service.dto.EmployeeRequestDto;
import com.tss.employee_service.dto.EmployeeResponseDto;
import com.tss.employee_service.entity.Employee;
import com.tss.employee_service.repo.EmployeeRepository;
import com.tss.employee_service.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
//    private final RestTemplate restTemplate;
    private final WebClient webClient;

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto) {
        Employee employee = new Employee();
        employee.setName(requestDto.getName());
        employee.setSalary(requestDto.getSalary());
        Employee savedEmployee = employeeRepository.save(employee);
        return mapToResponseDto(savedEmployee);
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeApiResponse getEmployeeById(long id) {
        // Step 1: Find employee
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

//        // Step 2 (Option 1): Using RestTemplate
//        ResponseEntity<DepartmentDto> departmentResponse = restTemplate.getForEntity(
//                "http://localhost:8081/deptservice/departments/" + employee.getDeptId(),
//                DepartmentDto.class
//        );

        // Step 2 (Option 2): Using WebClient
        DepartmentDto departmentWebClient = webClient
                .get()
                .uri("http://localhost:8081/deptservice/departments/" + employee.getDeptId())
                .retrieve()
                .bodyToMono(DepartmentDto.class)
                .block(); // Waits synchronously for the response

        // Step 3: Build combined response
        EmployeeApiResponse response = new EmployeeApiResponse();
        response.setEmployee(mapToResponseDto(employee));

        // Choose which one you want to return
        response.setDepartment(departmentWebClient); // using WebClient
        // response.setDepartment(departmentResponse.getBody()); // or use RestTemplate

        return response;
    }

    private EmployeeResponseDto mapToResponseDto(Employee employee) {
        return new EmployeeResponseDto(
                employee.getEmployeeId(),
                employee.getName(),
                employee.getSalary()
        );
    }
}
