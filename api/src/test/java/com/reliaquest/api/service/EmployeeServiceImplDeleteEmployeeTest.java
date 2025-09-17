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

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplDeleteEmployeeTest {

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
    void deleteEmployee_WithExistingId_ShouldDeleteEmployee() {
        UUID employeeId = UUID.randomUUID();
        when(employeeRepository.findById(employeeId)).thenReturn(getEmployee(employeeId));
        doNothing().when(employeeRepository).deleteById(employeeId);

        employeeService.deleteEmployee(employeeId);

        verify(employeeRepository).findById(employeeId);
        verify(employeeRepository).deleteById(employeeId);
    }

    @Test
    void deleteEmployee_WithNonExistingId_ShouldThrowException() {
        UUID nonExistingEmployeeId = UUID.randomUUID();
        when(employeeRepository.findById(nonExistingEmployeeId)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class,
                () -> employeeService.deleteEmployee(nonExistingEmployeeId));

        verify(employeeRepository).findById(nonExistingEmployeeId);
        verify(employeeRepository, never()).deleteById(any());
    }

    @Test
    void deleteEmployee_WithNullId_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> employeeService.deleteEmployee(null));

        verify(employeeRepository, never()).findById(any());
        verify(employeeRepository, never()).deleteById(any());
    }

    @Test
    void deleteEmployee_WhenRepositoryThrowsException_ShouldPropagateException() {
        UUID employeeId = UUID.randomUUID();
        when(employeeRepository.findById(employeeId)).thenReturn(getEmployee(employeeId));
        willThrow(new RuntimeException("Database error")).given(employeeRepository).deleteById(employeeId);

        assertThrows(RuntimeException.class,
                () -> employeeService.deleteEmployee(employeeId));

        verify(employeeRepository).findById(employeeId);
        verify(employeeRepository).deleteById(employeeId);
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