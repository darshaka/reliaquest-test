package com.reliaquest.api.service;

import com.reliaquest.api.exception.DataAccessException;
import com.reliaquest.api.model.TopEarnersResponses;
import com.reliaquest.api.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplFindTopEarnersTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void getTopEarningEmployeeNames_WithValidLimit_ShouldReturnNames() {

        // 1. Arrange
        int limit = 2;
        List<String> names = Arrays.asList("John Doe", "Jane Smith");
        when(employeeRepository.findTopEarningEmployeeNames(limit)).thenReturn(names);

        // 2. Act
        TopEarnersResponses result = employeeService.getTopEarningEmployeeNames(limit);

        // 3. Assert
        assertEquals(2, result.getNames().size());
        assertEquals("John Doe", result.getNames().get(0));
        assertEquals("Jane Smith", result.getNames().get(1));
        verify(employeeRepository).findTopEarningEmployeeNames(limit);
    }

    @Test
    void getTopEarningEmployeeNames_WhenRepositoryReturnsEmpty_ShouldReturnEmptyList() {

        int limit = 3;
        when(employeeRepository.findTopEarningEmployeeNames(limit))
                .thenReturn(List.of());

        TopEarnersResponses result = employeeService.getTopEarningEmployeeNames(limit);

        assertNotNull(result);
        assertEquals(0, result.getNames().size());

        verify(employeeRepository, times(1)).findTopEarningEmployeeNames(anyInt());
    }

    @Test
    void getTopEarningEmployeeNames_WithZeroLimit_ShouldReturnIllegalArgumentException() {

        assertThrows(IllegalArgumentException.class,
                () -> employeeService.getTopEarningEmployeeNames(0));

        verify(employeeRepository, never()).findTopEarningEmployeeNames(anyInt());
    }

    @Test
    void getTopEarningEmployeeNames_WithNegativeLimit_ShouldReturnIllegalArgumentException() {

        assertThrows(IllegalArgumentException.class,
                () -> employeeService.getTopEarningEmployeeNames(-5));

        verify(employeeRepository, never()).findTopEarningEmployeeNames(anyInt());
    }

    @Test
    void getEmployees_WhenRepositoryThrowsDataAccessException() {

        when(employeeRepository.getEmployees())
                .thenThrow(new DataAccessException("Database connection fail"));

        assertThrows(DataAccessException.class, () -> employeeService.getEmployees());
    }
}