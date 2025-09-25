package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.model.EmployeeModel;
import com.udacity.jdnd.course3.critter.repository.EmployeeReo;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class EmployeeService {

    @Autowired
    EmployeeReo employeeReo;

    public EmployeeModel saveEmployee(EmployeeModel employeeModel)
    {
        return employeeReo.save(employeeModel);
    }

    public EmployeeModel getEmployee(long id)
    {
        Optional<EmployeeModel> employeeOptional=employeeReo.findById(id);
        if(!employeeOptional.isPresent())
        {
            throw new RuntimeException("Employee not found");
        }
        return employeeOptional.get();
    }

    public void setAvailability(long employeeId, Set<DayOfWeek> daysAvailable)
    {
        EmployeeModel employeeModel=getEmployee(employeeId);
        employeeModel.setDaysAvailable(daysAvailable);
        employeeReo.save(employeeModel);
    }
    public List<EmployeeModel> findEmployeesForService(Set<EmployeeSkill> skills,
                                                       Set<DayOfWeek> daysAvailable)
    {
        List<EmployeeModel> employeeModels=employeeReo.findAll();
        List<EmployeeModel> matchedEmployees=new ArrayList<>();

        for(EmployeeModel employeeModel:employeeModels)
        {
            if(employeeModel.getDaysAvailable().containsAll(daysAvailable) &&
            employeeModel.getSkills().containsAll(skills))
            {
                matchedEmployees.add(employeeModel);
            }
        }
        return matchedEmployees;
    }
}
