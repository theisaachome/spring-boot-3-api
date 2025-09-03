package com.abc.mm.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(
        @NotEmpty(message = "Please provide email")
        @Email(message = "Invalid mail format")
        String email,
        @NotEmpty
        String password
) {
}
