package com.abc.mm.payload;

public record AuthResponse(
        String status,
        String token
) {
}
