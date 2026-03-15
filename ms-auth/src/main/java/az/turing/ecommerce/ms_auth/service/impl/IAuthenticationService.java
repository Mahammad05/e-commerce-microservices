package az.turing.ecommerce.ms_auth.service.impl;

import az.turing.ecommerce.ms_auth.dto.AuthResponse;
import az.turing.ecommerce.ms_auth.dto.LoginRequest;
import az.turing.ecommerce.ms_auth.dto.RegisterRequest;
import az.turing.ecommerce.ms_auth.repository.UserRepository;
import az.turing.ecommerce.ms_auth.service.AuthenticationService;
import az.turing.ecommerce.ms_auth.service.JwtService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IAuthenticationService implements AuthenticationService {

    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;
    final JwtService jwtService;
    final AuthenticationManager authenticationManager;
    final RestTemplate restTemplate;

    @Value("${ms-user.url}")
    String msUserUrl;

    @Override
    public AuthResponse register(RegisterRequest request) {
        
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }

    @Override
    public AuthResponse refreshToken(String refreshToken) {
        return null;
    }
}
