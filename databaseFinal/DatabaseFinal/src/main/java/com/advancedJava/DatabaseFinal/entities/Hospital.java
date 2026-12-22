package com.advancedJava.DatabaseFinal.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name ="PatientHospital")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Hospital {
    public Hospital(Long patientID, RoomType roomType, Integer roomNumber ){

        this.patientID=patientID;
        this.roomType=roomType;
        this.roomNumber=roomNumber;


    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientID;
    private Integer roomNumber;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;





}
