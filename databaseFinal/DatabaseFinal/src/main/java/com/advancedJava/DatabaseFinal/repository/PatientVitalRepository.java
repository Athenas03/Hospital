package com.advancedJava.DatabaseFinal.repository;

import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientVitalRepository extends CrudRepository<PatientVitals,Long > {

}
