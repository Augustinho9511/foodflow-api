package com.foodflow.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse extends RuntimeException {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
