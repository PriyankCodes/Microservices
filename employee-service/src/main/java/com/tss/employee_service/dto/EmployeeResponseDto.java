package com.tss.employee_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDto {
    private long employeeId;
    private String name;
    private double salary;
}
