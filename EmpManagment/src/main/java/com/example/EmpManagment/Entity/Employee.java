package com.example.EmpManagment.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    private String name;
    private String department;
    private double salary;
    private boolean active;

    @OneToOne
    private Users user; // link to Users
}
