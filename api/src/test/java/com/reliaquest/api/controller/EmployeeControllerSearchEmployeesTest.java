package com.reliaquest.api.controller;

import com.reliaquest.api.exception.DataAccessException;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerSearchEmployeesTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void searchEmployees_ShouldReturnListOfEmployee() throws Exception {

        String searchName = "john";
        // Mocked service method
        when(employeeService.searchEmployees(searchName)).thenReturn(getListOfEmployee());

        mockMvc.perform(get("/api/v1/employees/search")
                        .queryParam("name", searchName))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));

        verify(employeeService).searchEmployees(searchName);
    }

    @Test
    void searchEmployees_WhenNoEmployees_ShouldReturnNoContent() throws Exception {

        String searchName = "john";
        // Mocked service to return empty response
        when(employeeService.getEmployees()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/employees/search")
                        .queryParam("name", searchName))
                .andExpect(status().isNoContent());

        verify(employeeService).searchEmployees(searchName);
    }

    @Test
    void searchEmployees_WithMissingNameParam_ShouldReturnBadRequest() throws Exception {

        // Mocked service to return empty response
        when(employeeService.getEmployees()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/employees/search"))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).searchEmployees(anyString());

    }

    @Test
    void searchEmployees_WithEmptyNameParam_ShouldReturnBadRequest() throws Exception {

        String searchName = " ";

        mockMvc.perform(get("/api/v1/employees/search")
                        .queryParam("name", searchName))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).searchEmployees(anyString());

    }

    @Test
    void searchEmployees_WhenServiceThrowsException_ShouldReturnInternalServerError() throws Exception {

        String searchName = "John";
        String exceptionMessage = "Database connection fail";

        // Mocked service to return empty response
        when(employeeService.searchEmployees(searchName)).thenThrow(new DataAccessException(exceptionMessage));

        mockMvc.perform(get("/api/v1/employees/search")
                        .queryParam("name", searchName))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                .andExpect(jsonPath("$.message").value(exceptionMessage));

    }

    private List<Employee> getListOfEmployee() {
        Employee employee1 = Employee.builder()
                .email("lotlux@company.com")
                .id(UUID.randomUUID())
                .name("Camilla Keebler")
                .title("Legacy Consulting Developer")
                .age(64)
                .salary(343613)
                .build();

        Employee employee2 = Employee.builder()
                .email("lotlux@company.com")
                .id(UUID.randomUUID())
                .name("Albert Braun")
                .title("International Officer")
                .age(61)
                .salary(334027)
                .build();
        return List.of(employee1, employee2);
    }
}