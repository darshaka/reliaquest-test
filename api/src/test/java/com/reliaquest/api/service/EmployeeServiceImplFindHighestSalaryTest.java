package com.reliaquest.api.service;

import com.reliaquest.api.exception.DataAccessException;
import com.reliaquest.api.exception.DataNotFoundException;
import com.reliaquest.api.model.SalaryResponse;
import com.reliaquest.api.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplFindHighestSalaryTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private static String currency;

    @BeforeAll
    static void setup() {
        currency = "EURO";
    }

    @Test
    void findHighestSalary_WithValidHighestSalary_ShouldReturnSalaryInfo() {

        int salary = 345678;

        when(employeeRepository.findHighestSalary())
                .thenReturn(OptionalInt.of(salary));

        SalaryResponse highestSalary = employeeService.findHighestSalary();

        assertNotNull(highestSalary);
        assertEquals(salary, highestSalary.salary());
        assertEquals(currency, highestSalary.currency());

        verify(employeeRepository, times(1)).findHighestSalary();

    }

    @Test
    void findHighestSalary_WithEmployeeNotFound_ShouldThrowDataNotFoundException() {

        when(employeeRepository.findHighestSalary())
                .thenReturn(OptionalInt.empty());

        assertThrows(DataNotFoundException.class, () -> employeeService.findHighestSalary());

        verify(employeeRepository, times(1)).findHighestSalary();

    }

    @Test
    void findHighestSalary_WhenRepositoryThrowsDataAccessException() {

        when(employeeRepository.findHighestSalary())
                .thenThrow(new DataAccessException("Database connection fail"));

        assertThrows(DataAccessException.class, () -> employeeService.findHighestSalary());

        verify(employeeRepository, times(1)).findHighestSalary();
    }

}