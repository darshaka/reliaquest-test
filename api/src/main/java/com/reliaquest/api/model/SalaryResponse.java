package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SalaryResponse(
        @JsonProperty("salary") int salary,
        @JsonProperty("currency") String currency) {

    public SalaryResponse(int salary) {
        this(salary, "EURO");
    }
}
