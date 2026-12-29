package com.workintech.faculty.exception;

import java.time.LocalDateTime;

public record FacultyErrorResponse(
        int status,
        String message,
        LocalDateTime timestamo ) { }
