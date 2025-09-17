package com.reliaquest.api.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder(toBuilder = true)
public class CreateEmployeeRequest {
    @NotNull
    @NotBlank
    private String name;
    @NotNull
    @Min(1)
    private Integer salary;
    @NotNull
    @Min(16)
    private Integer age;
    @NotNull
    private String title;
    @NotNull
    @Email
    private String email;
}
