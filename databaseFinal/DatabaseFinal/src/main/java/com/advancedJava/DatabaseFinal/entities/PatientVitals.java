package com.advancedJava.DatabaseFinal.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name ="PatientVitals")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientVitals {

    public PatientVitals(String firstName, String lastName, String middleName, String ssn, Integer age, double height, double weight, String birthday, String symptoms, Diagnosis diagnosis){

        this.firstName= firstName;
        this.lastName=lastName;
        this.middleName=middleName;
        this.ssn=ssn;
        this.age=age;
        this.height=height;
        this.weight=weight;
        this.birthday=birthday;
        this.symptoms=symptoms;
        this.diagnosis=diagnosis;

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String firstName;
    private String lastName;
    private String middleName;
    private String ssn;
    private Integer age;
    private double height;
    private double weight;
    private String birthday;
    private String symptoms;

    @Enumerated(EnumType.STRING)
    private Diagnosis diagnosis;



}
