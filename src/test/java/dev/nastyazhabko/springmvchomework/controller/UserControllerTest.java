package dev.nastyazhabko.springmvchomework.controller;

import dev.nastyazhabko.springmvchomework.model.UserDTO;
import dev.nastyazhabko.springmvchomework.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserService userService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessCreateUser() throws Exception {
        var user = new UserDTO();
        user.setName("Nastya");
        user.setEmail("nastya@mail.ru");
        user.setAge(26);

        String userJson = objectMapper.writeValueAsString(user);

        String createUserJson = mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
                )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserDTO userResponse = objectMapper.readValue(createUserJson, UserDTO.class);

        Assertions.assertEquals(user.getName(), userResponse.getName());
        Assertions.assertNotNull(userResponse.getId());
    }

    @Test
    void shouldSuccessFindUserById() throws Exception {
        var user = new UserDTO();
        user.setName("Nastya");
        user.setEmail("nastya@mail.ru");
        user.setAge(26);

        user = userService.createUser(user);

        String findUserJson = mockMvc.perform(get("/users/{id}", user.getId()))
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserDTO userResponse = objectMapper.readValue(findUserJson, UserDTO.class);

        org.assertj.core.api.Assertions.assertThat(user)
                .usingRecursiveComparison()
                .isEqualTo(userResponse);
    }

    @Test
    void shouldReturnNotFoundWhenUserIsNotPresent() throws Exception {
        mockMvc.perform(get("/users/{id}", Integer.MAX_VALUE))
                .andExpect(status().is(404));
    }
}