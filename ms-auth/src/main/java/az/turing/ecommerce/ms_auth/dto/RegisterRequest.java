package az.turing.ecommerce.ms_auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterRequest {

    @NotBlank
    @Size(min = 3, max = 50)
    String userName;

    @NotBlank
    @Email
    @Size(max = 100)
    String email;

    @NotBlank
    @Size(min = 6, max = 100)
    String password;
}
