package dev.nastyazhabko.springmvchomework.service;

import dev.nastyazhabko.springmvchomework.model.PetDTO;
import dev.nastyazhabko.springmvchomework.repository.UserPetRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PetService {
    private Long idCounter;
    private final UserPetRepository userPetRepository;

    public PetService(UserPetRepository userPetRepository) {
        this.idCounter = 0L;
        this.userPetRepository = userPetRepository;
    }

    public List<PetDTO> getAllPets() {
        return userPetRepository.getAllPets();
    }

    public PetDTO createPet(PetDTO petToCreate) {
        if (userPetRepository.getUser(petToCreate.getUserId()) == null) {
            throw new NoSuchElementException("Pet can not be created, because user with id "
                    + petToCreate.getUserId() + " not found");
        }
        Long newId = ++idCounter;
        PetDTO newPet = new PetDTO();
        newPet.setId(newId);
        newPet.setName(petToCreate.getName());
        newPet.setUserId(petToCreate.getUserId());
        userPetRepository.addPet(newPet);
        userPetRepository.getUser(newPet.getUserId()).getPets().add(newPet);
        return newPet;
    }

    public PetDTO getPetById(Long id) {
        return Optional.ofNullable(userPetRepository.getPet(id))
                .orElseThrow(() -> new NoSuchElementException("Pet with id " + id + " not found"));
    }

    public void deletePet(Long id) {
        var result = userPetRepository.removePet(id);
        if (result == null) {
            throw new NoSuchElementException("Pet with id " + id + " not found");
        }

    }

    public PetDTO updatePet(Long id, PetDTO petToUpdate) {
        if (userPetRepository.getPet(id) == null) {
            throw new NoSuchElementException("Pet with id " + id + " not found");
        }
        if (userPetRepository.getUser(petToUpdate.getUserId()) == null) {
            throw new NoSuchElementException("Pet can not be updated, because user with id "
                    + petToUpdate.getUserId() + " not found");
        }
        userPetRepository.removePet(id);
        PetDTO newPet = new PetDTO();
        newPet.setId(id);
        newPet.setName(petToUpdate.getName());
        newPet.setUserId(petToUpdate.getUserId());
        userPetRepository.addPet(newPet);
        userPetRepository.getUser(newPet.getUserId()).getPets().add(newPet);
        return newPet;
    }
}
