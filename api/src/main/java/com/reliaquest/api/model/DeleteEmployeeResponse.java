package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DeleteEmployeeResponse(
        @JsonProperty("name") String name,
        @JsonProperty("status") String status) {

    public DeleteEmployeeResponse(String name) {
        this(name, "DELETED");
    }
}
