package com.reliaquest.api.service;

import com.reliaquest.api.exception.DataNotFoundException;
import com.reliaquest.api.exception.DuplicateEmailException;
import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.model.CreateEmployeeRequest;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.SalaryResponse;
import com.reliaquest.api.model.TopEarnersResponses;
import com.reliaquest.api.repository.EmployeeRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final Faker faker;

    private final EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getEmployees() {
        log.debug("Fetching all employees");
        return employeeRepository.getEmployees();
    }

    @Override
    public List<Employee> searchEmployees(String name) {
        log.debug("Searching employees with name: {}", name);

        if(Objects.isNull(name) || name.isBlank()) {
            log.debug("Attempted search with null or blank name. Returning empty list.");
            return List.of();
        }
        List<Employee> employees = employeeRepository.searchEmployees(name.trim());

        log.debug("Found {} employees for name '{}'", employees.size(), name);
        return employees;
    }

    @Override
    public Employee findById(@NonNull UUID uuid) {
        log.debug("Looking for employee with ID; {}", uuid);

        return employeeRepository.findById(uuid)
                .orElseThrow(() -> {
                    log.debug("Employee with id {} not found", uuid);
                    return new EmployeeNotFoundException(uuid);
                });
    }

    @Override
    @Cacheable("highestSalary")
    public SalaryResponse findHighestSalary() {
        log.debug("Fetching highest salary (not from cache)");

        OptionalInt highestSalaryEmployee = employeeRepository.findHighestSalary();

        return highestSalaryEmployee.stream()
                .mapToObj(salary -> new SalaryResponse(salary))
                .findFirst()
                .orElseThrow(() -> new DataNotFoundException());
    }

    @Override
    public TopEarnersResponses getTopEarningEmployeeNames(int limit) {
        log.debug("Fetching top {} earners names", limit);

        if(limit <= 0) {
            throw new IllegalArgumentException("Limit must be a positive number");
        }
        return TopEarnersResponses.builder().limit(limit).names(employeeRepository.findTopEarningEmployeeNames(limit)).build();
    }

    @Override
    public Employee createEmployee(CreateEmployeeRequest employeeRequest) {
        if(Objects.isNull(employeeRequest)) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        log.debug("Creating a new employee: {}", employeeRequest.getEmail());

        //Checking for duplicate email
        if(employeeRepository.existsByEmail(employeeRequest.getEmail())) {
            log.debug("Email address exists: {}", employeeRequest.getEmail());
            throw new DuplicateEmailException(employeeRequest.getEmail());
        }
        Employee save = employeeRepository.save(employeeRequest);
        log.info("Created new employee with ID: {}", save.getId());

        return save;
    }

    @Override
    public String deleteEmployee(UUID employeeId) {
        if(Objects.isNull(employeeId)) {
            throw new IllegalArgumentException("Employee Id cannot be null");
        }

        log.debug("Attempting to delete employee with ID: {}", employeeId);

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    log.debug("Employee with id {} not found", employeeId);
                    return new EmployeeNotFoundException(employeeId);
                });

        employeeRepository.deleteById(employee.getId());

        log.info("Successfully deleted employee with ID: {}", employeeId);
        return employee.getName();
    }
}
