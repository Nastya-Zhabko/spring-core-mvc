package dev.nastyazhabko.springmvchomework.controller;

import dev.nastyazhabko.springmvchomework.model.PetDTO;
import dev.nastyazhabko.springmvchomework.service.PetService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PetController {
    private static final Logger log = LoggerFactory.getLogger(PetService.class);
    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/pets")
    public List<PetDTO> getAllPets() {
        log.info("get all pets");
        return petService.getAllPets();
    }

    @PostMapping("/pets")
    public ResponseEntity<PetDTO> createPet(@RequestBody @Valid PetDTO petToCreate) {
        log.info("create pet {}", petToCreate);
        PetDTO createdPet = petService.createPet(petToCreate);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdPet);
    }

    @GetMapping("/pets/{id}")
    public PetDTO getPetById(@PathVariable Long id) {
        log.info("get pet by id {}", id);
        return petService.getPetById(id);
    }

    @DeleteMapping("/pets/{id}")
    public ResponseEntity<PetDTO> deletePet(@PathVariable Long id) {
        log.info("delete pet by id {}", id);
        petService.deletePet(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @PutMapping("/pets/{id}")
    public PetDTO updatePet(@PathVariable Long id,
                            @RequestBody @Valid PetDTO petToUpdate) {
        log.info("update pet by id {}", id);
        return petService.updatePet(id, petToUpdate);
    }
}
