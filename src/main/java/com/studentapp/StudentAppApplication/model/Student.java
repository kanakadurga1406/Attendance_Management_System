package com.studentapp.StudentAppApplication.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    
    @Column(unique = true)
    private String rollNumber;
    
    private int year;
    private String department;
    private String section;
    private String phonenumber;
    private String parentPhoneNumber;
}