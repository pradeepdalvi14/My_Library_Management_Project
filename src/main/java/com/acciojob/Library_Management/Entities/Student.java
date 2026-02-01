package com.acciojob.Library_Management.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "student_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollId;
    @Column(nullable = false)
    private String name;
    private String branch;
    @Column(nullable = false)
    private double cgpa;
    @Column(unique = true)
    private String emailId;

}

