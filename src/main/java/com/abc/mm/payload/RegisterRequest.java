package com.abc.mm.payload;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotEmpty(message = "Please provide username")
        @Size(min = 5,message = "Invalid username ")
        String username,
        @NotEmpty(message = "Please provide email")
        @Email(message = "Invalid mail format")
        String email,
        @NotEmpty
        @Size(min = 8,max = 12,message = "Min 8 Character and Max 12")
        String password
) {
}
