package com.reliaquest.api.controller;

import com.reliaquest.api.exception.DataAccessException;
import com.reliaquest.api.exception.DataNotFoundException;
import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.SalaryResponse;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerFindHighestSalaryTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    private static int salary;
    private static String currency;

    @BeforeAll
    static void setup() {
        salary = 232323;
        currency = "EURO";
    }

    @Test
    void findHighestSalary_ShouldReturnSalaryResponse() throws Exception {

        // Mocked service method
        when(employeeService.findHighestSalary()).thenReturn(getSalaryResponse());

        mockMvc.perform(get("/api/v1/employees/highest-salary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.salary").value(salary))
                .andExpect(jsonPath("$.currency").value(currency));

        verify(employeeService).findHighestSalary();
    }

    @Test
    void findHighestSalary_WithNoEmployeesExist_ShouldReturnNotFound() throws Exception {

        // Mocked service method
        when(employeeService.findHighestSalary())
                .thenThrow(new DataNotFoundException());

        mockMvc.perform(get("/api/v1/employees/highest-salary"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(HttpStatus.NOT_FOUND.value()));

        verify(employeeService).findHighestSalary();
    }

    @Test
    void findById_WithInvalidId_ShouldReturnBadRequest() throws Exception {
        String exceptionMessage = "Database connection fail";
        // Mocked service method
        when(employeeService.findHighestSalary())
                .thenThrow(new DataAccessException(exceptionMessage));

        mockMvc.perform(get("/api/v1/employees/highest-salary"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                .andExpect(jsonPath("$.message").value(exceptionMessage));

        verify(employeeService).findHighestSalary();
    }

    private SalaryResponse getSalaryResponse() {
        return new SalaryResponse(salary);
    }
}