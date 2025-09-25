package com.udacity.jdnd.course3.critter.repository;

import com.udacity.jdnd.course3.critter.model.PetModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PetRepo extends JpaRepository<PetModel, Long> {
  List<PetModel> findAllByCustomerModel_Id(Long customerId);
}

