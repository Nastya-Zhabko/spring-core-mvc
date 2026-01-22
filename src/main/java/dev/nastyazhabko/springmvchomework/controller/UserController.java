package dev.nastyazhabko.springmvchomework.controller;

import dev.nastyazhabko.springmvchomework.model.UserDTO;
import dev.nastyazhabko.springmvchomework.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDTO> getAllUsers() {
        log.info("get all users");
        return userService.getAllUsers();
    }

    @PostMapping("/users")
    public ResponseEntity<UserDTO> createUser(@RequestBody @Valid UserDTO userToCreate) {
        log.info("create user {}", userToCreate);
        UserDTO createdUser = userService.createUser(userToCreate);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdUser);
    }

    @GetMapping("/users/{id}")
    public UserDTO getUserById(@PathVariable("id") Long id) {
        log.info("get user by id {}", id);
        return userService.getUserById(id);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id) {
        log.info("delete user by id {}", id);
        userService.deleteUser(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @PutMapping("/users/{id}")
    public UserDTO updateUser(
            @PathVariable("id") Long id,
            @RequestBody @Valid UserDTO userToUpdate
    ) {
        log.info("update user by id {}", id);
        return userService.updateUser(id, userToUpdate);
    }
}
