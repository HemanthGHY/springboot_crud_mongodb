package com.ghy.employee_management_system.service;

import com.ghy.employee_management_system.dto.EmployeeRequest;
import com.ghy.employee_management_system.dto.EmployeeResponse;
import org.springframework.data.domain.Page;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse getEmployeeById(String id);

    Page<EmployeeResponse> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction
    );

    EmployeeResponse updateEmployee(
            String id,
            EmployeeRequest request
    );

    void deleteEmployee(String id);

}

