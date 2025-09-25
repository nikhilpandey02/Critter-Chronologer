package com.udacity.jdnd.course3.critter.service;


import com.udacity.jdnd.course3.critter.model.CustomerModel;
import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.pet.PetDTO;
import com.udacity.jdnd.course3.critter.repository.CustomerRepo;
import com.udacity.jdnd.course3.critter.repository.PetRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Service
public class PetService {

    private final PetRepo petRepo;
    private final CustomerRepo customerRepo;

    public PetService(PetRepo petRepo, CustomerRepo customerRepo) {
        this.petRepo = petRepo;
        this.customerRepo = customerRepo;
    }

    public PetModel savePet(PetDTO petDTO) {
        PetModel petModel = new PetModel();
        petModel.setName(petDTO.getName());
        petModel.setType(petDTO.getType());
        petModel.setBirthDate(petDTO.getBirthDate());
        petModel.setNotes(petDTO.getNotes());

        CustomerModel customer = customerRepo.findById(petDTO.getOwnerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        petModel.setCustomerModel(customer);
        petModel = petRepo.save(petModel);

        List<PetModel> customerPets = customer.getPets();
        if (customerPets == null) {
            customerPets = new ArrayList<>();
        }
        customerPets.add(petModel);
        customer.setPets(customerPets);
        customerRepo.save(customer);

        return petModel;
    }

    public PetModel getPet(long petId) {
        return petRepo.findById(petId).orElseThrow(() -> new RuntimeException("Pet not found"));
    }

    public List<PetModel> getPets() {
        return petRepo.findAll();
    }

    public List<PetModel> getPetsByOwner(long ownerId) {
        return petRepo.findAllByCustomerModel_Id(ownerId);
    }
}
