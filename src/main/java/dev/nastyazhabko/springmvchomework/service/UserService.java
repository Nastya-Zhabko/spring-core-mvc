package dev.nastyazhabko.springmvchomework.service;

import dev.nastyazhabko.springmvchomework.model.UserDTO;
import dev.nastyazhabko.springmvchomework.repository.UserPetRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {
    private Long idCounter;
    private final UserPetRepository userPetRepository;

    public UserService(UserPetRepository userPetRepository) {
        this.idCounter = 0L;
        this.userPetRepository = userPetRepository;
    }

    public List<UserDTO> getAllUsers() {
        return userPetRepository.getAllUsers();
    }

    public UserDTO createUser(UserDTO userToCreate) {
        Long newId = ++idCounter;
        UserDTO newUser = new UserDTO();
        newUser.setId(newId);
        newUser.setName(userToCreate.getName());
        newUser.setEmail(userToCreate.getEmail());
        newUser.setAge(userToCreate.getAge());
        userPetRepository.addUser(newUser);
        /* Вопросы:
        1. Можно ли как-то добавлять сразу pet при добавлении user? Пробовала так,
        но pet просто не добавляются пользователю и не добавляются в список всех pet в petService
        if(userToCreate.getPets() != null) {
            for(PetDTO pet : userToCreate.getPets()) {
                pet.setUserId(newId);
                petService.createPet(pet);
                users.get(newId).getPets().add(pet);
            }
        }
        2. Если нельзя, то можно ли как-то валидировать поле pets, что в нем не указаны значения? С аннотацией @Null не получается,
        так как инициализирую лист pets в конструкторе, других аннотаций в классе по названию подходящих не нашла
        */
        return newUser;
    }

    public UserDTO getUserById(Long id) {
        return Optional.ofNullable(userPetRepository.getUser(id))
                .orElseThrow(() -> new NoSuchElementException("User with id " + id + " not found"));
    }

    public void deleteUser(Long id) {
        UserDTO userToDelete = userPetRepository.getUser(id);
        if (userToDelete == null) {
            throw new NoSuchElementException("User with id " + id + " not found");
        }
        userPetRepository.removeUser(id);
    }

    public UserDTO updateUser(Long id, UserDTO userToUpdate) {
        if (userPetRepository.getUser(id) == null) {
            throw new NoSuchElementException("User with id " + id + " not found");
        }
        UserDTO newUser = userPetRepository.getUser(id);
        newUser.setName(userToUpdate.getName());
        newUser.setEmail(userToUpdate.getEmail());
        newUser.setAge(userToUpdate.getAge());
        userPetRepository.addUser(newUser);
        return newUser;
    }
}
