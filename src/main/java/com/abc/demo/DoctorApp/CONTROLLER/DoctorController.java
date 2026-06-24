package com.abc.demo.DoctorApp.CONTROLLER;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.SERVICE.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

//	collect the data from postman ==> create a method
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping("/create")
	public void recieveData(@RequestBody DoctorEntity doctorDetails)
	{
       
		doctorService.createDoctor(doctorDetails);
	
	
	}
	@GetMapping("/read")
    public List<DoctorEntity> getAllDoctors() {
        return doctorService.readAllDoctors();
    }

    // READ BY ID
    @GetMapping("/read/{id}")
    public ArrayList getDoctorById(@PathVariable int id) {
        return doctorService.readParticularDoctor(id);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteDoctor(@PathVariable int id) {
        doctorService.deleteParticularDoctor(id);
    }
	
	 
}
