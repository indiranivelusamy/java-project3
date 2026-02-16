package com.example.Company_Project;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dept_id;
    private String dept_name;
    @OneToMany(
            mappedBy = "department", cascade = CascadeType.REMOVE)
            private List<Employee> employee=new ArrayList<>();
}
