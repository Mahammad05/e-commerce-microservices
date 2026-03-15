package az.turing.ecommerce.ms_auth.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthResponse {

    String accessToken;

    String refreshToken;

    @Builder.Default
    String tokenType = "Bearer";

    Long userId;

    String userName;

    String email;

}
