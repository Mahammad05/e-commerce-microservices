package az.turing.ecommerce.ms_user.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ServiceResponse<T> {

    boolean successful;

    List<Message> warnings;

    List<Message> errors;

    T payload;

    public static  <T> ServiceResponse<T> createSuccessResponse(T payload) {
        return ServiceResponse.<T>builder()
                .successful(true)
                .payload(payload)
                .build();
    }

    public static <T> ServiceResponse<T> createErrorResponse(String code, String source, String message) {

        Message error = new Message(code, source, message);

        return ServiceResponse.<T>builder()
                .successful(false)
                .errors(new ArrayList<>(List.of(error)))
                .build();
    }

}
