package az.turing.ecommerce.ms_user.controller;

import az.turing.ecommerce.ms_user.dto.CreateRequest;
import az.turing.ecommerce.ms_user.dto.UserDto;
import az.turing.ecommerce.ms_user.model.ServiceResponse;
import az.turing.ecommerce.ms_user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("api/ms-user/users")
public class UserController {

    private final UserService service;

    @Operation(summary = "Create new User")
    @PostMapping
    public ResponseEntity<ServiceResponse<UserDto>> createUser(@Validated @RequestBody CreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ServiceResponse.createSuccessResponse(service.createUser(request))
        );
    }

    @Operation(summary = "Get User by Id")
    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponse<UserDto>> getUserById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ServiceResponse.createSuccessResponse(service.getUserById(id))
        );
    }

    @Operation(summary = "Check if user exist by email")
    @GetMapping("/exists")
    public ResponseEntity<ServiceResponse<Boolean>> existByEmail(@RequestParam String email) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ServiceResponse.createSuccessResponse(service.existByEmail(email))
        );
    }

    @Operation(summary = "Get all Users")
    @GetMapping
    public ResponseEntity<ServiceResponse<List<UserDto>>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(
                ServiceResponse.createSuccessResponse(service.getAllUsers())
        );
    }
}
