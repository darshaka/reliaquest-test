package com.reliaquest.api.service;

import com.reliaquest.api.exception.DataAccessException;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplGetEmployeesTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void getEmployees_WhenEmployeeExist_ShouldReturnsListOfEmployees() {

        when(employeeRepository.getEmployees())
                .thenReturn(getListOfEmployee());

        List<Employee> employees = employeeService.getEmployees();

        assertNotNull(employees);
        assertEquals(2, employees.size());

        verify(employeeRepository, times(1)).getEmployees();

    }

    @Test
    void getEmployees_WithNoEmployeeExist_ShouldReturnsEmptyList() {

        when(employeeRepository.getEmployees())
                .thenReturn(List.of());

        List<Employee> employees = employeeService.getEmployees();

        assertNotNull(employees);
        assertTrue(employees.isEmpty());

        verify(employeeRepository, times(1)).getEmployees();

    }

    @Test
    void getEmployees_WhenRepositoryThrowsDataAccessException() {

        when(employeeRepository.getEmployees())
                .thenThrow(new DataAccessException("Database connection fail"));

        assertThrows(DataAccessException.class, () -> employeeService.getEmployees());
    }

    private List<Employee> getListOfEmployee() {
        Employee employee1 = Employee.builder()
                .email("Camilla@company.com")
                .id(UUID.randomUUID())
                .name("Camilla John Keebler")
                .title("Legacy Consulting Developer")
                .age(64)
                .salary(343613)
                .build();

        Employee employee2 = Employee.builder()
                .email("Albert@company.com")
                .id(UUID.randomUUID())
                .name("Albert John Braun")
                .title("International Officer")
                .age(61)
                .salary(334027)
                .build();
        return List.of(employee1, employee2);
    }
}