package com.udacity.jdnd.course3.critter.repository;

import com.udacity.jdnd.course3.critter.model.EmployeeModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeReo extends JpaRepository<EmployeeModel, Long> {
}
