package com.reliaquest.api.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ApiError(
        int status,
        String error,
        String path,
        String message,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
        LocalDateTime timeStamp) {

    public ApiError(HttpStatus status, String message, String path) {
        this(status.value(), status.getReasonPhrase(), path, message, LocalDateTime.now());
    }
}
