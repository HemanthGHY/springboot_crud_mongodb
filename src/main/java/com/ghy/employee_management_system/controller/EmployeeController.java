package com.ghy.employee_management_system.controller;

import com.ghy.employee_management_system.constants.AppConstants;
import com.ghy.employee_management_system.dto.EmployeeRequest;
import com.ghy.employee_management_system.dto.EmployeeResponse;
import com.ghy.employee_management_system.service.EmployeeService;
import com.ghy.employee_management_system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(

            @Valid
            @RequestBody EmployeeRequest request

    ) {

        EmployeeResponse response =
                service.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(

                        ApiResponse.<EmployeeResponse>builder()
                                .success(true)
                                .message(AppConstants.EMPLOYEE_CREATED)
                                .data(response)
                                .build()

                );

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployee(

            @PathVariable String id

    ) {

        EmployeeResponse response =
                service.getEmployeeById(id);

        return ResponseEntity.ok(

                ApiResponse.<EmployeeResponse>builder()
                        .success(true)
                        .message("Employee fetched successfully")
                        .data(response)
                        .build()

        );

    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<EmployeeResponse>>> getAllEmployees(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "name") String sortBy,

            @RequestParam(defaultValue = "asc") String direction

    ) {

        Page<EmployeeResponse> response =
                service.getAllEmployees(
                        page,
                        size,
                        sortBy,
                        direction
                );

        return ResponseEntity.ok(

                ApiResponse.<Page<EmployeeResponse>>builder()
                        .success(true)
                        .message("Employees fetched successfully")
                        .data(response)
                        .build()

        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(

            @PathVariable String id,

            @Valid
            @RequestBody EmployeeRequest request

    ) {

        EmployeeResponse response =
                service.updateEmployee(id, request);

        return ResponseEntity.ok(

                ApiResponse.<EmployeeResponse>builder()
                        .success(true)
                        .message(AppConstants.EMPLOYEE_UPDATED)
                        .data(response)
                        .build()

        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteEmployee(

            @PathVariable String id

    ) {

        service.deleteEmployee(id);

        return ResponseEntity.ok(

                ApiResponse.<String>builder()
                        .success(true)
                        .message(AppConstants.EMPLOYEE_DELETED)
                        .data(id)
                        .build()

        );

    }

}