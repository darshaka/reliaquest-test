package com.reliaquest.api.service;

import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplFindByIdTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private static String name;
    private static String email;
    private static Integer salary;
    private static Integer age;
    private static String title;

    @BeforeAll
    static void setup() {
        name = "Camilla Keebler";
        email = "lotlux@company.com";
        salary = 23454;
        age = 24;
        title = "lotlux@company.com";
    }


    @Test
    void findByIdEmployees_WhenEmployeeExist_ShouldReturnsEmployees() {

        UUID uuid = UUID.randomUUID();

        when(employeeRepository.findById(uuid))
                .thenReturn(getEmployee(uuid));

        Employee employees = employeeService.findById(uuid);

        assertNotNull(employees);
        assertEquals(name, employees.getName());
        assertEquals(age, employees.getAge());
        assertEquals(salary, employees.getSalary());
        assertEquals(title, employees.getTitle());
        assertEquals(email, employees.getEmail());
        assertEquals(uuid, employees.getId());

        verify(employeeRepository, times(1)).findById(uuid);

    }

    @Test
    void findByIdEmployees_WithNoEmployeeExist_ShouldThrowEmployeeNotFoundException() {

        UUID uuid = UUID.randomUUID();

        when(employeeRepository.findById(uuid))
                .thenThrow(new EmployeeNotFoundException(uuid));

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.findById(uuid));

        verify(employeeRepository, times(1)).findById(uuid);

    }

    private Optional<Employee> getEmployee(UUID uuid) {
        return Optional.of(Employee.builder()
                .email(email)
                .id(uuid)
                .name(name)
                .title(title)
                .age(age)
                .salary(salary)
                .build());
    }
}