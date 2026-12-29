package com.workintech.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DepartmentRequest(

        @NotBlank(message="Department name can not be blank")
        @Size(min=5, max=100)
        String name,

        @NotBlank(message="Department code can not be blank")
        @Size(min=5, max=10)
        String code,

        @Size(min=5, max=255)
        String description
) {
}
