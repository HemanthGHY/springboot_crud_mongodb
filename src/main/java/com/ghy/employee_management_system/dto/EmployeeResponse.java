package com.ghy.employee_management_system.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class EmployeeResponse {

    private String id;

    private String name;

    private String email;

    private String department;

    private Double salary;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
