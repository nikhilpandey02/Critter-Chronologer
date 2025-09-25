package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Handles web requests related to Pets.
 */
@RestController
@RequestMapping("/pet")
public class PetController {

    @Autowired
    PetService petService;

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {
        PetModel petModel = petService.savePet(petDTO);
        return convertPetModelToPetDTO(petModel);
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {
        PetModel petModel = petService.getPet(petId);
        return convertPetModelToPetDTO(petModel);
    }

    @GetMapping
    public List<PetDTO> getPets(){
        List<PetModel> petModels = petService.getPets();
        return petModels.stream().map(this::convertPetModelToPetDTO).toList();
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {
        List<PetModel> petModels = petService.getPetsByOwner(ownerId);
        return petModels.stream().map(this::convertPetModelToPetDTO).toList();
    }

    private PetDTO convertPetModelToPetDTO(PetModel petModel) {
        PetDTO petDTO = new PetDTO();
        petDTO.setId(petModel.getId());
        petDTO.setName(petModel.getName());
        petDTO.setType(petModel.getType());
        petDTO.setOwnerId(petModel.getCustomerModel().getId());
        petDTO.setBirthDate(petModel.getBirthDate());
        petDTO.setNotes(petModel.getNotes());
        return petDTO;
    }
}

