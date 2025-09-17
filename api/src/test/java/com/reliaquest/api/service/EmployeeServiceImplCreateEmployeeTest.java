package com.reliaquest.api.service;

import com.reliaquest.api.exception.DuplicateEmailException;
import com.reliaquest.api.model.CreateEmployeeRequest;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplCreateEmployeeTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private static String name;
    private static String email;
    private static String duplicateEmail;
    private static Integer salary;
    private static Integer age;
    private static String title;

    @BeforeAll
    static void setup() {
        name = "Camilla Keebler";
        email = "lotlux@company.com";
        duplicateEmail = "duplicate@mail.com";
        salary = 23454;
        age = 24;
        title = "lotlux@company.com";
    }

    @Test
    void createEmployee_WithNullCreateEmployeeRequest_ShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> employeeService.createEmployee(null));
    }

    @Test
    void createEmployee_WithValidData_ShouldReturnSavedEmployee() {
        UUID uuid = UUID.randomUUID();
        // 1. Arrange
        CreateEmployeeRequest newEmployee = new CreateEmployeeRequest(name, salary, age, title, email);
        Employee employee = new Employee(uuid, name, salary, age, title, email);

        when(employeeRepository.save(newEmployee)).thenReturn(employee);
        when(employeeRepository.existsByEmail(email)).thenReturn(false);

        // 2. Act
        Employee result = employeeService.createEmployee(newEmployee);

        // 3. Assert
        assertNotNull(result.getId());
        assertEquals(name, result.getName());
        assertEquals(title, result.getTitle());
        assertEquals(email, result.getEmail());
        assertEquals(salary, result.getSalary());
        assertEquals(age, result.getAge());

        verify(employeeRepository).existsByEmail(email);
        verify(employeeRepository).save(newEmployee);
    }

    @Test
    void createEmployee_WithDuplicateEmail_ShouldThrowException() {
        // 1. Arrange
        CreateEmployeeRequest newEmployee = new CreateEmployeeRequest(name, salary, age, title, duplicateEmail);

        when(employeeRepository.existsByEmail(duplicateEmail)).thenReturn(true);

        // 2. Act & Assert
        assertThrows(DuplicateEmailException.class,
                () -> employeeService.createEmployee(newEmployee));

        verify(employeeRepository).existsByEmail(duplicateEmail);
        verify(employeeRepository, never()).save(any());
    }

}