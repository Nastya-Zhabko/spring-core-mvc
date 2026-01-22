package dev.nastyazhabko.springmvchomework.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.nastyazhabko.springmvchomework.model.PetDTO;
import dev.nastyazhabko.springmvchomework.model.UserDTO;
import dev.nastyazhabko.springmvchomework.service.PetService;
import dev.nastyazhabko.springmvchomework.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class PetControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserService userService;
    @Autowired
    private PetService petService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void createPet() throws Exception {
        var user = new UserDTO();
        user.setName("Nastya");
        user.setEmail("nastya@mail.ru");
        user.setAge(26);

        var pet = new PetDTO();
        pet.setName("Cat");
        pet.setUserId(1L);

        user = userService.createUser(user);

        String petJson = objectMapper.writeValueAsString(pet);

        String createPetJson = mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(petJson)
        )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        PetDTO petDTO = objectMapper.readValue(createPetJson, PetDTO.class);

        Assertions.assertEquals(petDTO.getName(), pet.getName());
        Assertions.assertNotNull(petDTO.getId());
    }

    @Test
    void shouldSuccessFindPetById() throws Exception {
        var user = new UserDTO();
        user.setName("Nastya");
        user.setEmail("nastya@mail.ru");
        user.setAge(26);

        var pet = new PetDTO();
        pet.setName("Cat");
        pet.setUserId(1L);

        user = userService.createUser(user);
        pet = petService.createPet(pet);

        String findPetJson = mockMvc.perform(get("/pets/{id}", pet.getId()))
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();

        PetDTO petDTO = objectMapper.readValue(findPetJson, PetDTO.class);

        org.assertj.core.api.Assertions.assertThat(pet)
                .usingRecursiveComparison()
                .isEqualTo(petDTO);
    }

    @Test
    void shouldReturnNotFoundWhenPetIsNotPresent() throws Exception {
        mockMvc.perform(get("/pets/{id}", Integer.MAX_VALUE))
                .andExpect(status().is(404));
    }

    @Test
    void shouldSuccessDeletePet() throws Exception {
        var user = new UserDTO();
        user.setName("Nastya");
        user.setEmail("nastya@mail.ru");
        user.setAge(26);

        var pet = new PetDTO();
        pet.setName("Cat");
        pet.setUserId(1L);

        user = userService.createUser(user);
        pet = petService.createPet(pet);

        mockMvc.perform(delete("/pets/{id}", pet.getId()))
                .andExpect(status().is(204));
    }
}