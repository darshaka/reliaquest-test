package com.reliaquest.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reliaquest.api.exception.DuplicateEmailException;
import com.reliaquest.api.model.CreateEmployeeRequest;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerCreateEmployeeTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private static String name;
    private static String email;
    private static String invalidEmail;
    private static String duplicateEmail;
    private static Integer salary;
    private static Integer age;
    private static String title;

    @BeforeAll
    static void setup() {
        name = "Camilla Keebler";
        email = "lotlux@company.com";
        invalidEmail = "invalid_email";
        duplicateEmail = "duplicate@mail.com";
        salary = 23454;
        age = 24;
        title = "lotlux@company.com";
    }

    @Test
    void createEmployee_WithValidData_ShouldReturnCreatedEmployee() throws Exception {

        UUID uuid = UUID.randomUUID();
        // 1. Arrange
        CreateEmployeeRequest newEmployee = new CreateEmployeeRequest(name, salary, age, title, email);
        Employee employee = new Employee(uuid, name, salary, age, title, email);

        when(employeeService.createEmployee(newEmployee))
                .thenReturn(employee);

        // 2. Act & Assert
        mockMvc.perform(post("/api/v1/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newEmployee)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(uuid.toString()))
                .andExpect(jsonPath("$.employee_name").value(name))
                .andExpect(jsonPath("$.employee_salary").value(salary))
                .andExpect(jsonPath("$.employee_age").value(age))
                .andExpect(jsonPath("$.employee_title").value(title))
                .andExpect(jsonPath("$.employee_email").value(email));
    }

    @Test
    void createEmployee_WithInvalidData_ShouldReturnBadRequest() throws Exception {

        // Test with missing required fields
        CreateEmployeeRequest invalidRequest = new CreateEmployeeRequest(name, salary, age, title, invalidEmail);

        mockMvc.perform(post("/api/v1/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createEmployee_WithDuplicateEmail_ShouldReturnConflict() throws Exception {
        // 1. Arrange
        CreateEmployeeRequest duplicateEmailRequest = new CreateEmployeeRequest(name, salary, age, title, duplicateEmail);

        when(employeeService.createEmployee(any(CreateEmployeeRequest.class)))
                .thenThrow(new DuplicateEmailException("duplicate@email.com"));

        // 2. Act & Assert
        mockMvc.perform(post("/api/v1/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicateEmailRequest)))
                .andExpect(status().isConflict());
    }

    @Test
    void createEmployee_WithoutEmail_ShouldReturnBadRequest() throws Exception {
        // 1. Arrange
        CreateEmployeeRequest employeeWithoutEmail = new CreateEmployeeRequest(name, salary, age, title, null);

        // 2. Act & Assert
        mockMvc.perform(post("/api/v1/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employeeWithoutEmail)))
                .andExpect(status().isBadRequest());
    }
}