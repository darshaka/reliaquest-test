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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplSearchEmployeesTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void searchEmployees_WithValidName_ShouldReturnsMatchingEmployees() {
        String searchName = "John";

        when(employeeRepository.searchEmployees(searchName))
                .thenReturn(getListOfEmployee());

        List<Employee> employees = employeeService.searchEmployees(searchName);

        assertNotNull(employees);
        assertEquals(2, employees.size());
        assertTrue(employees.get(0).getName().contains(searchName));

        verify(employeeRepository, times(1)).searchEmployees(searchName);

    }

    @Test
    void searchEmployees_WithNoMatchers_ShouldReturnsEmptyList() {
        String searchName = "John";

        when(employeeRepository.searchEmployees(searchName))
                .thenReturn(List.of());

        List<Employee> employees = employeeService.searchEmployees(searchName);

        assertNotNull(employees);
        assertTrue(employees.isEmpty());

        verify(employeeRepository, times(1)).searchEmployees(searchName);

    }

    @Test
    void searchEmployees_WithNullName_ShouldReturnsEmptyList() {
        String searchName = null;

        List<Employee> employees = employeeService.searchEmployees(searchName);

        assertNotNull(employees);
        assertTrue(employees.isEmpty());
    }

    @Test
    void searchEmployees_WithBlankName_ShouldReturnsEmptyList() {
        String searchName = "";

        List<Employee> employees = employeeService.searchEmployees(searchName);

        assertNotNull(employees);
        assertTrue(employees.isEmpty());

    }

    @Test
    void searchEmployees_WhenRepositoryThrowsDataAccessException() {
        String searchName = "John";
        when(employeeRepository.searchEmployees(searchName))
                .thenThrow(new DataAccessException("Database connection fail"));

        assertThrows(DataAccessException.class, () -> employeeService.searchEmployees(searchName));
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