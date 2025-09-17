package com.reliaquest.api.controller;

import com.reliaquest.api.model.TopEarnersResponses;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerFindTopEarnersTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void getTopEarners_WithValidLimit_ShouldReturnTopEarners() throws Exception {

        int limit = 3;
        TopEarnersResponses mockTopEarners = TopEarnersResponses.builder().limit(3).names(List.of("Antione Gislason", "Jane Smith", "Bob Johnson")).build();
        when(employeeService.getTopEarningEmployeeNames(limit)).thenReturn(mockTopEarners);

        mockMvc.perform(get("/api/v1/employees/top-earners")
                        .param("limit", String.valueOf(limit)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.names", hasSize(3)))
                .andExpect(jsonPath("$.names[0]").value("Antione Gislason"))
                .andExpect(jsonPath("$.names[1]").value("Jane Smith"))
                .andExpect(jsonPath("$.names[2]").value("Bob Johnson"));
    }

    @Test
    void getTopEarners_WithDefaultLimit_ShouldUseDefaultValue() throws Exception {

        TopEarnersResponses mockTopEarners = TopEarnersResponses.builder().names(List.of("John Doe", "Jane Smith")).limit(2).build();
        when(employeeService.getTopEarningEmployeeNames(10)).thenReturn(mockTopEarners); //default limit 10

        mockMvc.perform(get("/api/v1/employees/top-earners"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.names", hasSize(2)));
    }

    @Test
    void getTopEarners_WithInvalidLimit_ShouldReturnBadRequest() throws Exception {
        // Test negative limit
        mockMvc.perform(get("/api/v1/employees/top-earners")
                        .param("limit", "-1"))
                .andExpect(status().isBadRequest());

        // Test zero limit
        mockMvc.perform(get("/api/v1/employees/top-earners")
                        .param("limit", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getTopEarners_WhenNoEmployeesExist_ShouldReturnNoContent() throws Exception {

        // Mocked service to return empty response
        when(employeeService.getTopEarningEmployeeNames(5)).thenReturn(TopEarnersResponses.builder().limit(0).names(List.of()).build());

        mockMvc.perform(get("/api/v1/employees/top-earners")
                        .param("limit", "5"))
                .andExpect(status().isNoContent());
    }

}