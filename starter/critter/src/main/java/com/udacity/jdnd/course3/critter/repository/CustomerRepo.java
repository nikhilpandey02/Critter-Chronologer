package com.udacity.jdnd.course3.critter.repository;

import com.udacity.jdnd.course3.critter.model.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<CustomerModel, Long> {
}
