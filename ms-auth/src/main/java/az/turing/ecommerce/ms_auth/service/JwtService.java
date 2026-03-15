package az.turing.ecommerce.ms_auth.service;

import io.jsonwebtoken.Claims;

import java.util.Date;
import java.util.function.Function;

public interface JwtService {

    String generateAccessToken(Long userId, String email);

    String generateRefreshToken(Long userId, String email);

    Boolean validateToken(String token);

    Long extractUserId(String token);

    String extractEmail(String token);

    String extractTokenType(String token);

    Boolean isTokenExpired(String token);

    Date extractExpiration(String token);

    <T> T extractClaim(String token, Function<Claims, T> claimsResolver);

    String refreshAccessToken(String refreshToken);

    String extractTokenFromHeader(String bearerToken);
}
