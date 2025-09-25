package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.model.CustomerModel;
import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.repository.CustomerRepo;
import com.udacity.jdnd.course3.critter.repository.PetRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private PetRepo petRepo;

    @Autowired
    private CustomerRepo customerRepo;

    public List<CustomerModel> getAllCustomers() {
        return customerRepo.findAll();
    }

    public CustomerModel saveCustomer(CustomerModel customerModel, List<Long> petIds) {
        if (petIds != null && !petIds.isEmpty()) {
            List<PetModel> validPets = new ArrayList<>();
            for (Long petId : petIds) {
                PetModel petModel = petRepo.findById(petId).orElse(null);
                if (petModel != null) {
                    validPets.add(petModel);
                }
            }
            customerModel.setPets(validPets);
        }
        return customerRepo.save(customerModel);
    }

    public CustomerModel getCustomerById(long id) {
        Optional<CustomerModel> customerOptional = customerRepo.findById(id);
        if (!customerOptional.isPresent()) {
            throw new RuntimeException("Customer not found");
        }
        return customerOptional.get();
    }
}
