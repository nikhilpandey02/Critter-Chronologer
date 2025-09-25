package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.model.CustomerModel;
import com.udacity.jdnd.course3.critter.model.EmployeeModel;
import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.service.CustomerService;
import com.udacity.jdnd.course3.critter.service.EmployeeService;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * Handles web requests related to Users.
 *
 * Includes requests for both customers and employees. Splitting this into separate user and customer controllers
 * would be fine too, though that is not part of the required scope for this class.
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    CustomerService customerService;

    @Autowired
    PetService petService;

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/customer")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO){
        CustomerModel customerModel = new CustomerModel();
        customerModel.setName(customerDTO.getName());
        customerModel.setPhoneNumber(customerDTO.getPhoneNumber());
        customerModel.setNotes(customerDTO.getNotes());

        List<Long> petIds = customerDTO.getPetIds();
        CustomerModel savedCustomer = customerService.saveCustomer(customerModel, petIds);
        return convertCustomerModelToDTO(savedCustomer);
    }

    @GetMapping("/customer")
    public List<CustomerDTO> getAllCustomers(){
        List<CustomerModel> customerModels = customerService.getAllCustomers();
        List<CustomerDTO> customerDTOS = new ArrayList<>();

        for(CustomerModel customerModel : customerModels) {
            customerDTOS.add(convertCustomerModelToDTO(customerModel));
        }
        return customerDTOS;
    }

    @GetMapping("/customer/pet/{petId}")
    public CustomerDTO getOwnerByPet(@PathVariable long petId){
        PetModel petModel = petService.getPet(petId);
        if(petModel == null) return null;
        CustomerModel customerModel = petModel.getCustomerModel();
        return convertCustomerModelToDTO(customerModel);
    }

    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        EmployeeModel employeeModel = new EmployeeModel();
        employeeModel.setName(employeeDTO.getName());
        employeeModel.setSkills(employeeDTO.getSkills());
        employeeModel.setDaysAvailable(employeeDTO.getDaysAvailable());
        EmployeeModel savedEmployee = employeeService.saveEmployee(employeeModel);
        return convertEmployeeModelToDTO(savedEmployee);
    }

    @PostMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable long employeeId) {
        EmployeeModel employeeModel = employeeService.getEmployee(employeeId);
        return convertEmployeeModelToDTO(employeeModel);
    }

    @PutMapping("/employee/{employeeId}")
    public void setAvailability(@RequestBody Set<DayOfWeek> daysAvailable, @PathVariable long employeeId) {
        employeeService.setAvailability(employeeId, daysAvailable);
    }

    @GetMapping("/employee/availability")
    public List<EmployeeDTO> findEmployeesForService(@RequestBody EmployeeRequestDTO employeeDTO) {
        List<EmployeeModel> employeeModels = employeeService.findEmployeesForService(employeeDTO.getSkills(),
                Collections.singleton(employeeDTO.getDate().getDayOfWeek()));
        List<EmployeeDTO> employeeDTOS = new ArrayList<>();
        for (EmployeeModel employeeModel : employeeModels) {
            employeeDTOS.add(convertEmployeeModelToDTO(employeeModel));
        }
        return employeeDTOS;
    }

    public EmployeeDTO convertEmployeeModelToDTO(EmployeeModel employeeModel) {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(employeeModel.getId());
        employeeDTO.setName(employeeModel.getName());
        employeeDTO.setSkills(employeeModel.getSkills());
        employeeDTO.setDaysAvailable(employeeModel.getDaysAvailable());
        return employeeDTO;
    }

    public CustomerDTO convertCustomerModelToDTO(CustomerModel customerModel) {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setId(customerModel.getId());
        customerDTO.setName(customerModel.getName());
        customerDTO.setPhoneNumber(customerModel.getPhoneNumber());
        customerDTO.setNotes(customerModel.getNotes());
        List<PetModel> petModels = customerModel.getPets();
        if (petModels != null && !petModels.isEmpty()) {
            List<Long> petIds = petModels.stream().map(PetModel::getId).toList();
            customerDTO.setPetIds(petIds);
        }
        return customerDTO;
    }
}
