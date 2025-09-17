package com.reliaquest.api.controller;

import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerDeleteEmployeeTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void deleteEmployee_WithExistingId_ShouldReturnNoContent() throws Exception {
        // 1. Arrange
        UUID employeeId = UUID.randomUUID();
        String name = "Tharanga";
        when(employeeService.deleteEmployee(employeeId)).thenReturn(name);

        // 2. Act & Assert
        mockMvc.perform(delete("/api/v1/employees/{id}", employeeId))
                .andExpect(status().isOk());

        verify(employeeService).deleteEmployee(employeeId);
    }

    @Test
    void deleteEmployee_WithNonExistingId_ShouldReturnNotFound() throws Exception {
        // 1. Arrange
        UUID nonExistingId = UUID.randomUUID();
        willThrow(new EmployeeNotFoundException(nonExistingId))
                .given(employeeService).deleteEmployee(nonExistingId);

        // 2. Act & Assert
        mockMvc.perform(delete("/api/v1/employees/{id}", nonExistingId))
                .andExpect(status().isNotFound());

        verify(employeeService).deleteEmployee(nonExistingId);
    }

    @Test
    void deleteEmployee_WithInvalidId_ShouldReturnBadRequest() throws Exception {
        // Test with invalid ID format
        mockMvc.perform(delete("/api/v1/employees/{id}", "invalid-id"))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).deleteEmployee(any());
    }

}