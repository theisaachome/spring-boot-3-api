package com.abc.mm.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record EmployeeRequest(
        @NotNull(message = "Department id required")
        Long departmentId,

                @NotEmpty(message = "Please provide employee Name")
                        String fullname,

                @NotEmpty(message = "Please provide phone number")
                        String phone,

                @NotEmpty(message = "Please provide email")
                @Email(message = "Invalid email format")
                        String email,

                @NotEmpty(message = "Please provide address")
                        String addressLine

) { }
