package az.turing.ecommerce.ms_user.service.impl;

import az.turing.ecommerce.ms_user.dto.CreateRequest;
import az.turing.ecommerce.ms_user.dto.UserDto;
import az.turing.ecommerce.ms_user.entity.User;
import az.turing.ecommerce.ms_user.exception.UserAlreadyExistsException;
import az.turing.ecommerce.ms_user.exception.UserNotFoundException;
import az.turing.ecommerce.ms_user.repository.UserRepository;
import az.turing.ecommerce.ms_user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class IUserService implements UserService {

    private final UserRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public UserDto createUser(CreateRequest request) {
        if (repository.existsByUserName(request.getUserName()) || repository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException();
        }
        User user = modelMapper.map(request, User.class);
        repository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserById(Long id) {
        User user = repository.findById(id).orElseThrow(UserNotFoundException::new);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean existByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        List<User> users = repository.findAll();
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }
}
