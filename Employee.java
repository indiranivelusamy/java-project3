package com.example.Company_Project;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long emp_id;
    private String emp_name;
    private String lastName;
    private String gender;
    private LocalDate DateOfJoining;
    private LocalDate DateOfBirth;
    private String email;
    private String address;
    private Long mobile_no;
    private double salary;
    private String designation;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;

}
