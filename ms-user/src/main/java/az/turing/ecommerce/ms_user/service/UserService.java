package az.turing.ecommerce.ms_user.service;

import az.turing.ecommerce.ms_user.dto.CreateRequest;
import az.turing.ecommerce.ms_user.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(CreateRequest request);

    UserDto getUserById(Long id);

    Boolean existByEmail(String email);

    List<UserDto> getAllUsers();
}
