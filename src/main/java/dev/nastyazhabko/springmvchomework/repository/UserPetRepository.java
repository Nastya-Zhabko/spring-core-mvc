package dev.nastyazhabko.springmvchomework.repository;

import dev.nastyazhabko.springmvchomework.model.PetDTO;
import dev.nastyazhabko.springmvchomework.model.UserDTO;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class UserPetRepository {
    private final Map<Long, UserDTO> users;
    private final Map<Long, PetDTO> pets;

    public UserPetRepository() {
        this.users = new HashMap<>();
        this.pets = new HashMap<>();
    }

    public UserDTO getUser(long id) {
        return users.get(id);
    }

    public PetDTO getPet(long id) {
        return pets.get(id);
    }

    public void addUser(UserDTO user) {
        users.put(user.getId(), user);
    }

    public void addPet(PetDTO petDTO) {
        pets.put(petDTO.getId(), petDTO);
    }

    public UserDTO removeUser(long id) {
        pets.values().removeIf(petDTO -> petDTO.getUserId() == id);
        return users.remove(id);
    }

    public PetDTO removePet(long id) {
        users.values()
                .forEach(users -> users.getPets()
                        .removeIf(petDTO -> petDTO.getId() == id));
        return pets.remove(id);
    }

    public List<UserDTO> getAllUsers() {
        return users.values()
                .stream()
                .toList();
    }

    public List<PetDTO> getAllPets() {
        return pets.values()
                .stream()
                .toList();
    }


}
