package com.advancedJava.DatabaseFinal.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name ="DietitianJob")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DietitianInfo {

    public DietitianInfo(Long patientID, double currentWeight, double weightChange, String woundLocation, String tubeFeeding, String doctor ){this.patientID=patientID;

    this.currentWeight=currentWeight;
    this.weightChange=weightChange;
    this.woundLocation=woundLocation;

    this.tubeFeeding=tubeFeeding;
    this.doctor=doctor;

    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientID;
    private double currentWeight;
    private double weightChange;
    private String woundLocation;
    private String tubeFeeding;
    private String doctor;







}
