package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.model.EmployeeModel;
import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.model.ScheduleModel;
import com.udacity.jdnd.course3.critter.service.EmployeeService;
import com.udacity.jdnd.course3.critter.service.PetService;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles web requests related to Schedules.
 */
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    ScheduleService scheduleService;

    @Autowired
    PetService petService;

    @Autowired
    EmployeeService employeeService;



        @PostMapping
        public ScheduleDTO createSchedule(@RequestBody ScheduleDTO scheduleDTO) {
            ScheduleModel scheduleModel = new ScheduleModel();

            List<EmployeeModel> employees = new ArrayList<>();
            for (Long empId : scheduleDTO.getEmployeeIds()) {
                employees.add(employeeService.getEmployee(empId));
            }
            scheduleModel.setEmployeeIds(employees);

            List<PetModel> pets = new ArrayList<>();
            for (Long petId : scheduleDTO.getPetIds()) {
                pets.add(petService.getPet(petId));
            }
            scheduleModel.setPetIds(pets);
            scheduleModel.setDate(scheduleDTO.getDate());
            scheduleModel.setActivities(scheduleDTO.getActivities());

            ScheduleModel savedSchedule = scheduleService.save(scheduleModel);
            return convertScheduleModelToDTO(savedSchedule);
        }

        // throw new UnsupportedOperationException();


    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        List<ScheduleModel> scheduleModels=scheduleService.getAllSchedules();
        List<ScheduleDTO> scheduleDTOS=new ArrayList<>();
        for(ScheduleModel scheduleModel:scheduleModels)
        {
            scheduleDTOS.add(convertScheduleModelToDTO(scheduleModel));
        }
        return scheduleDTOS;
     //   throw new UnsupportedOperationException();
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {
        List<ScheduleModel> scheduleModels=scheduleService.getScheduleForPet(petId);
        List<ScheduleDTO> scheduleDTOS=new ArrayList<>();
        for(ScheduleModel scheduleModel:scheduleModels)
        {
            scheduleDTOS.add(convertScheduleModelToDTO(scheduleModel));
        }
        return scheduleDTOS;
       // throw new UnsupportedOperationException();
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {
       List<ScheduleModel> scheduleModels=scheduleService.getScheduleForEmployee(employeeId);
       List<ScheduleDTO> scheduleDTOS=new ArrayList<>();
       for(ScheduleModel scheduleModel:scheduleModels)
       {
              scheduleDTOS.add(convertScheduleModelToDTO(scheduleModel));
       }
       return scheduleDTOS;
       // throw new UnsupportedOperationException();
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {
        List<ScheduleModel> scheduleModels=scheduleService.getScheduleForCustomer(customerId);
        List<ScheduleDTO> scheduleDTOS=new ArrayList<>();

        for(ScheduleModel scheduleModel:scheduleModels)
        {
            scheduleDTOS.add(convertScheduleModelToDTO(scheduleModel));
        }
        return scheduleDTOS;
       // throw new UnsupportedOperationException();
    }
    public ScheduleDTO convertScheduleModelToDTO(ScheduleModel scheduleModel)
    {
        ScheduleDTO dto=new ScheduleDTO();
        dto.setId(scheduleModel.getId());

        List<Long> employeeIds=new ArrayList<>();

        if(scheduleModel.getEmployeeIds()!=null)
        {
            for(EmployeeModel employee:scheduleModel.getEmployeeIds())
            {
                employeeIds.add(employee.getId());
            }
        }
        dto.setEmployeeIds(employeeIds);

        List<Long > petIds=new ArrayList<>();
        if(scheduleModel.getPetIds()!=null)
        {
            for(PetModel pet:scheduleModel.getPetIds())
            {
                petIds.add(pet.getId());
            }
        }
        dto.setPetIds(petIds);

        dto.setDate(scheduleModel.getDate());
        dto.setActivities(scheduleModel.getActivities());


        return dto;

    }
}
