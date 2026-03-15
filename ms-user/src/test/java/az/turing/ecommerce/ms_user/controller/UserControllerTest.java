package az.turing.ecommerce.ms_user.controller;

import az.turing.ecommerce.ms_user.dto.CreateRequest;
import az.turing.ecommerce.ms_user.dto.UserDto;
import az.turing.ecommerce.ms_user.exception.CustomExceptionHandler;
import az.turing.ecommerce.ms_user.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(CustomExceptionHandler.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @Test
    void createUserShouldReturnCreatedUserWithoutPassword() throws Exception {
        CreateRequest request = new CreateRequest();
        request.setUserName("alice");
        request.setEmail("alice@example.com");

        UserDto response = new UserDto();
        response.setId(1L);
        response.setUserName("alice");
        response.setEmail("alice@example.com");

        when(userService.createUser(any(CreateRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/ms-user/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.successful").value(true))
                .andExpect(jsonPath("$.payload.id").value(1))
                .andExpect(jsonPath("$.payload.userName").value("alice"))
                .andExpect(jsonPath("$.payload.email").value("alice@example.com"))
                .andExpect(jsonPath("$.payload.password").doesNotExist());
    }

    @Test
    void createUserShouldRejectInvalidEmail() throws Exception {
        CreateRequest request = new CreateRequest();
        request.setUserName("alice");
        request.setEmail("not-an-email");

        mockMvc.perform(post("/api/ms-user/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.successful").value(false))
                .andExpect(jsonPath("$.errors[0].source").value("VALIDATION"));
    }
}
