package com.ghy.employee_management_system.service;

import com.ghy.employee_management_system.constants.AppConstants;
import com.ghy.employee_management_system.dto.EmployeeRequest;
import com.ghy.employee_management_system.dto.EmployeeResponse;
import com.ghy.employee_management_system.exception.ResourceNotFoundException;
import com.ghy.employee_management_system.mapper.EmployeeMapper;
import com.ghy.employee_management_system.model.Employee;
import com.ghy.employee_management_system.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    AppConstants.EMAIL_ALREADY_EXISTS
            );
        }

        Employee employee = mapper.toEntity(request);

        employee = repository.save(employee);

        log.info("Employee created {}", employee.getId());

        return mapper.toResponse(employee);

    }

    @Override
    public EmployeeResponse getEmployeeById(String id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found {}", id);
                    return new ResourceNotFoundException(
                            AppConstants.EMPLOYEE_NOT_FOUND
                    );
                });

        return mapper.toResponse(employee);

    }

    @Override
    public Page<EmployeeResponse> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findAll(pageable)
                .map(mapper::toResponse);

    }

    @Override
    public EmployeeResponse updateEmployee(
            String id,
            EmployeeRequest request
    ) {

        Employee employee = repository.findById(id)
                .orElseThrow(() -> {
                        log.warn("Employee not found {}", id);
                        return new ResourceNotFoundException(
                                AppConstants.EMPLOYEE_NOT_FOUND);
                });


        if (!employee.getEmail().equals(request.getEmail())
                && repository.existsByEmail(request.getEmail())) {

            throw new IllegalArgumentException(
                    AppConstants.EMAIL_ALREADY_EXISTS);
        }

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());

        Employee updatedEmployee = repository.save(employee);

        log.info("Employee updated {}", updatedEmployee.getId());

        return mapper.toResponse(updatedEmployee);

    }

    @Override
    public void deleteEmployee(String id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found {}", id);
                    return new ResourceNotFoundException(
                            AppConstants.EMPLOYEE_NOT_FOUND
                    );
                });

        repository.delete(employee);

        log.info("Employee deleted {}", id);
    }

}
