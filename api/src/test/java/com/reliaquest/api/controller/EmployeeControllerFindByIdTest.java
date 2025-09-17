package com.reliaquest.api.controller;

import com.reliaquest.api.exception.EmployeeNotFoundException;
import com.reliaquest.api.model.Employee;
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
class EmployeeControllerFindByIdTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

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
    void findById_ShouldReturnOneEmployee() throws Exception {

        UUID randomUUID = UUID.randomUUID();
        // Mocked service method
        when(employeeService.findById(randomUUID)).thenReturn(getEmployee(randomUUID));

        mockMvc.perform(get("/api/v1/employees/{employeeId}", randomUUID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(randomUUID.toString()))
                .andExpect(jsonPath("$.employee_name").value(name))
                .andExpect(jsonPath("$.employee_salary").value(salary))
                .andExpect(jsonPath("$.employee_age").value(age))
                .andExpect(jsonPath("$.employee_title").value(title))
                .andExpect(jsonPath("$.employee_email").value(email));

        verify(employeeService).findById(randomUUID);
    }

    @Test
    void findById_WithNonExistentId_ShouldReturnNotFound() throws Exception {

        UUID randomUUID = UUID.randomUUID();
        // Mocked service method
        when(employeeService.findById(randomUUID))
                .thenThrow(new EmployeeNotFoundException(randomUUID));

        mockMvc.perform(get("/api/v1/employees/{employeeId}", randomUUID))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(HttpStatus.NOT_FOUND.value()))
                .andExpect(jsonPath("$.message").value("Employee with id " + randomUUID + " not found"));

        verify(employeeService).findById(randomUUID);
    }

    @Test
    void findById_WithInvalidId_ShouldReturnBadRequest() throws Exception {

        String invalidUUID = "invalid_uuid";

        mockMvc.perform(get("/api/v1/employees/{employeeId}", invalidUUID))
                .andExpect(status().isBadRequest());
    }

    private Employee getEmployee(UUID uuid) {
        return Employee.builder()
                .email(email)
                .id(uuid)
                .name(name)
                .title(title)
                .age(age)
                .salary(salary)
                .build();
    }
}