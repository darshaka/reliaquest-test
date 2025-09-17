package com.reliaquest.api.controller;

import com.reliaquest.api.model.CreateEmployeeRequest;
import com.reliaquest.api.model.DeleteEmployeeResponse;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.SalaryResponse;
import com.reliaquest.api.model.TopEarnersResponses;
import com.reliaquest.api.service.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Slf4j
@Validated
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees() {
        log.info("GET /api/v1/employees request received");

        List<Employee> employees = employeeService.getEmployees();
        if(employees.isEmpty()) {
            log.info("GET /api/v1/employees returning 'noContent' response.");
            return ResponseEntity.noContent().build();
        }
        log.info("GET /api/v1/employees returning {} employees", employees.size());
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployees(
            @RequestParam @NotBlank(message = "The 'name' parameter is mandatory") String name) {
        log.info("GET /api/v1/employees/search request received with parameter: name={}", name);

        List<Employee> employees = employeeService.searchEmployees(name.trim());
        if(employees.isEmpty()) {
            log.info("GET /api/v1/employees/search returning 'noContent' response.");
            return ResponseEntity.noContent().build();
        }
        log.info("GET /api/v1/employees/search found {} employees for name '{}'", employees.size(), name);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable("id") UUID uuid) {
        log.info("GET /api/v1/employees/{employeeId} request received", uuid.toString());

        Employee employee = employeeService.findById(uuid);
        log.info("GET /api/v1/employees/{} - Employee found", uuid);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/highest-salary")
    public ResponseEntity<SalaryResponse> getHighestSalary() {
        log.info("GET /api/v1/employees/highest-salary request received");

        SalaryResponse salaryResponse = employeeService.findHighestSalary();
        log.info("GET /api/v1/employees/highest-salary found");
        return ResponseEntity.ok(salaryResponse);
    }

    @GetMapping("/top-earners")
    public ResponseEntity<TopEarnersResponses> getTopEarningEmployeeNames(
            @RequestParam(defaultValue = "10") @Min(value = 1, message = "Limit must be a at lease 1") int limit) {
        log.info("GET /api/v1/employees/top-earners request received");

        TopEarnersResponses topEarnersResponses = employeeService.getTopEarningEmployeeNames(limit);
        if(topEarnersResponses.getNames().isEmpty()) {
            log.info("GET /api/v1/employees/top-earners returning 'noContent' response.");
            return ResponseEntity.noContent().build();
        }
        log.info("GET /api/v1/employees/top-earners found");
        return ResponseEntity.ok(topEarnersResponses);
    }

    @PostMapping
    public ResponseEntity<Employee> createNewEmployee(@Valid @RequestBody CreateEmployeeRequest employeeRequest) {
        log.info("POST /api/v1/employees request received");

        Employee employee = employeeService.createEmployee(employeeRequest);
        if(Objects.isNull(employee.getId())) {
            log.info("POST /api/v1/employees returning InternalServerError");
            return ResponseEntity.internalServerError().build();
        }
        log.info("POST /api/v1/employees created");
        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteEmployeeResponse> deleteEmployee(@PathVariable("id") UUID uuid) {
        log.info("DELETE /api/v1/employees/{employeeId} request received", uuid.toString());

        String deletedEmployee = employeeService.deleteEmployee(uuid);
        return ResponseEntity.ok(new DeleteEmployeeResponse(deletedEmployee));
    }

}
