package com.udacity.jdnd.course3.critter.model;

import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@NoArgsConstructor
public class ScheduleModel {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EmployeeModel> employeeIds;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PetModel> petIds;


    private LocalDate date;

    @ElementCollection(targetClass = EmployeeSkill.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name="schedule_activities")

    private Set<EmployeeSkill> activities=new HashSet<>();

    public static void setEmployees(List<EmployeeModel> employee) {
    }
}
