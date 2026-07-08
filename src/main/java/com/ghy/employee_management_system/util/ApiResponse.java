package com.ghy.employee_management_system.util;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T>{

    private LocalDateTime timestamp;

    private int status;

    private boolean success;

    private String message;

    private T data;

}