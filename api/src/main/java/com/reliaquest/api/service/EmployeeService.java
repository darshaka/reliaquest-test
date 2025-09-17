package com.reliaquest.api.service;

import com.reliaquest.api.model.CreateEmployeeRequest;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.SalaryResponse;
import com.reliaquest.api.model.TopEarnersResponses;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    List<Employee> getEmployees();
    List<Employee> searchEmployees(String name);
    Employee findById(@NonNull UUID uuid);
    SalaryResponse findHighestSalary();
    TopEarnersResponses getTopEarningEmployeeNames(int limit);
    Employee createEmployee(CreateEmployeeRequest newEmployee);
    String deleteEmployee(UUID employeeId);
}
