package com.reliaquest.api.repository;

import com.reliaquest.api.mapper.EmployeeMapper;
import com.reliaquest.api.model.CreateEmployeeRequest;
import com.reliaquest.api.model.Employee;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class EmployeeRepository {

    @Getter
    private final List<Employee> employees;

    public List<Employee> searchEmployees(String name) {
        return getEmployees().stream()
                .filter(employee -> employee.getName().toLowerCase().contains(name.toLowerCase().trim()))
                .collect(Collectors.toUnmodifiableList());
    }

    public Optional<Employee> findById(UUID uuid) {
        return getEmployees().stream()
                .filter(employee -> employee.getId().equals(uuid))
                .findFirst();
    }

    public OptionalInt findHighestSalary() {
        return getEmployees().stream()
                .mapToInt(Employee::getSalary)
                .max();

    }

    public List<String> findTopEarningEmployeeNames(int limit) {
        return getEmployees().stream()
                .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                .limit(limit)
                .map(Employee::getName)
                .collect(Collectors.toUnmodifiableList());
    }

    public Employee save(CreateEmployeeRequest newEmployee) {
        Employee employee = EmployeeMapper.INSTANCE.toEmployee(newEmployee);
        employee.setId(UUID.randomUUID());
        getEmployees().add(employee);
        return employee;
    }

    public boolean existsByEmail(String mail) {
        return getEmployees().stream().anyMatch(employee -> employee.getEmail().equalsIgnoreCase(mail));
    }

    public void deleteById(UUID employeeId) {
        getEmployees().remove(findById(employeeId).get());
    }
}
