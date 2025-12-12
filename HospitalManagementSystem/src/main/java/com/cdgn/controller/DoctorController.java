package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdgn.model.Doctor;
import com.cdgn.repository.DoctorRepository;
import com.cdgn.service.DoctorService;


@RestController
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorRepository doctorRepository;
	@Autowired
	private DoctorService service;

    DoctorController(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
	@PostMapping
	public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor){
		Doctor response = service.saveDoctor(doctor);
		if(response != null) {
			return new ResponseEntity<>(response,HttpStatus.CREATED);
		}
		else {
			return new ResponseEntity<>("Transaction Failed",HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable Integer id){
		Doctor response = service.findById(id);
		if(response !=null) {
			return new ResponseEntity<>(response,HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("Invalid Id....",HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping
	public ResponseEntity<?> findAll(){
		List<Doctor> doctors = service.findAll();
		if(doctors.size() > 1) {
			return new ResponseEntity<>(doctors,HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("No Doctors",HttpStatus.NOT_FOUND);
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Integer id){
		boolean response = service.deleteById(id);
		if(response) {
			return new ResponseEntity<>("Transaction Successful",HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Invalid Id",HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateById(@PathVariable Integer id, @RequestBody Doctor doctor){
		Doctor response = service.updateById(id,doctor);
		if(response!=null) {
			return new ResponseEntity<>(response,HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Invalid Id",HttpStatus.NOT_FOUND);
		}
	}
	
}
