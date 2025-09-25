package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.model.CustomerModel;
import com.udacity.jdnd.course3.critter.model.EmployeeModel;
import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.model.ScheduleModel;
import com.udacity.jdnd.course3.critter.repository.CustomerRepo;
import com.udacity.jdnd.course3.critter.repository.EmployeeReo;  // Assuming your repo name is EmployeeReo, keep consistent
import com.udacity.jdnd.course3.critter.repository.PetRepo;
import com.udacity.jdnd.course3.critter.repository.SchedulesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private SchedulesRepo schedulesRepo;

    @Autowired
    private EmployeeReo employeeReo;

    @Autowired
    private PetRepo petRepo;

    @Autowired
    private CustomerRepo customerRepo;

    public ScheduleModel save(ScheduleModel scheduleModel) {
        return schedulesRepo.save(scheduleModel);
    }

    public List<ScheduleModel> getAllSchedules() {
        return schedulesRepo.findAll();
    }

    public List<ScheduleModel> getScheduleForPet(long petId) {
        PetModel pet = petRepo.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet not found"));
        return schedulesRepo.getAllByPetIdsIn(List.of(pet));
    }

    public List<ScheduleModel> getScheduleForEmployee(long employeeId) {
        EmployeeModel employee = employeeReo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        List<ScheduleModel> allSchedules = schedulesRepo.findAll();
        List<ScheduleModel> result = new ArrayList<>();
        for (ScheduleModel scheduleModel : allSchedules) {
            if (scheduleModel.getEmployeeIds().contains(employee)) {
                result.add(scheduleModel);
            }
        }
        return result;
    }

    public List<ScheduleModel> getScheduleForCustomer(long customerId) {
        List<PetModel> customerPets = petRepo.findAllByCustomerModel_Id(customerId);
        if (customerPets.isEmpty()) {
            return Collections.emptyList();
        }
        return schedulesRepo.getAllByPetIdsIn(customerPets);
    }
}
