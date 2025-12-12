package com.cdgn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdgn.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer>{

}
