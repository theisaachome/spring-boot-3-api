package com.abc.mm.service;

import com.abc.mm.payload.AuthResponse;
import com.abc.mm.payload.LoginRequest;
import com.abc.mm.payload.RegisterRequest;

public interface AppAuthenticationService {
    AuthResponse login(LoginRequest dto);
    AuthResponse register(RegisterRequest dto);
}
