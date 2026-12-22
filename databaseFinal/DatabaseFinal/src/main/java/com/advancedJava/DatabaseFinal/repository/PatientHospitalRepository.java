package com.advancedJava.DatabaseFinal.repository;


import com.advancedJava.DatabaseFinal.entities.Hospital;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientHospitalRepository extends CrudRepository<Hospital,Long> {

}
