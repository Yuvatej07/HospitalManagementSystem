package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cdgn.model.Doctor;
import com.cdgn.repository.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorRepository repository;

	public Doctor saveDoctor(Doctor doctor) {
		return repository.save(doctor);
	}

	public Doctor findById(Integer id) {
		return repository.findById(id).orElse(null);
	}

	public List<Doctor> findAll() {
		return repository.findAll();
	}
	
	public boolean deleteById(Integer id) {
		if(repository.existsById(id)) {
			repository.deleteById(id);
			return true;
		}
		return false;
	}

	public Doctor updateById(Integer id, Doctor doctor) {
		Doctor response = repository.findById(id).orElse(null);
		if(response!= null) {
			response.setName(doctor.getName());
			response.setAge(doctor.getAge());
			response.setExperience(doctor.getExperience());
			response.setGender(doctor.getGender());
			response.setSalary(doctor.getSalary());
			response.setSpecialization(doctor.getSpecialization());
			return repository.save(response);
		}
		else {
			return null;
		}
	}
}
