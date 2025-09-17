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
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerGetEmployeesTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void getEmployees_ShouldReturnListOfEmployee() throws Exception {

        // Mocked service method
        when(employeeService.getEmployees()).thenReturn(getListOfEmployee());

        mockMvc.perform(get("/api/v1/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));

    }

    @Test
    void getAllEmployees_WhenNoEmployees_ShouldReturnNoContent() throws Exception {

        // Mocked service to return empty response
        when(employeeService.getEmployees()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/employees"))
                .andExpect(status().isNoContent());

    }

    @Test
    void getAllEmployees_WhenServiceThrowsException_ShouldReturnInternalServerError() throws Exception {

        String exceptionMessage = "Database connection fail";
        // Mocked service to return empty response
        when(employeeService.getEmployees()).thenThrow(new DataAccessException(exceptionMessage));

        mockMvc.perform(get("/api/v1/employees"))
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