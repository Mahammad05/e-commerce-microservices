package az.turing.ecommerce.ms_auth.service;

import az.turing.ecommerce.ms_auth.dto.AuthResponse;
import az.turing.ecommerce.ms_auth.dto.LoginRequest;
import az.turing.ecommerce.ms_auth.dto.RegisterRequest;

public interface AuthenticationService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(String refreshToken);
}
