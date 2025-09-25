package com.udacity.jdnd.course3.critter.repository;

import com.udacity.jdnd.course3.critter.model.EmployeeModel;
import com.udacity.jdnd.course3.critter.model.PetModel;
import com.udacity.jdnd.course3.critter.model.ScheduleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SchedulesRepo extends JpaRepository<ScheduleModel, Long> {
    List<ScheduleModel> getAllByPetIdsIn(List<PetModel> petIds);
  //  List<ScheduleModel> getAllByEmployeeIdsIn(List<EmployeeModel> employeeModels);
}


