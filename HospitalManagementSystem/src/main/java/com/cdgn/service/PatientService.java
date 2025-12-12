package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Doctor;
import com.cdgn.model.Patient;
import com.cdgn.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	private PatientRepository repository;

	public Patient savePatient(Patient patient) {
		return repository.save(patient);
	}

	public Patient findById(Integer id) {
		return repository.findById(id).orElse(null);
	}

	public List<Patient> findAll() {
		return repository.findAll();
	}

	public boolean deleteById(Integer id) {
		if(repository.existsById(id)) {
			repository.deleteById(id);
			return true;
		}
		return false;
	}

	public Patient updateById(Integer id, Patient patient) {
		Patient response = repository.findById(id).orElse(null);
		if(response != null) {
			response.setName(patient.getName());
			response.setAge(patient.getAge());
			response.setDisease(patient.getDisease());
			response.setFee(patient.getFee());
			response.setGender(patient.getGender());
			response.setDoctor(patient.getDoctor());
			return repository.save(response);
		}
		return null;
	}
}
