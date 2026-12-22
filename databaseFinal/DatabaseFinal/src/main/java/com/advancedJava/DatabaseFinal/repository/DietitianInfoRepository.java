package com.advancedJava.DatabaseFinal.repository;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DietitianInfoRepository extends CrudRepository<DietitianInfo,Long>{

}
