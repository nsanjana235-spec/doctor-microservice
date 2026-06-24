package com.abc.demo.DoctorApp.ENTITY;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="doctors")
public class DoctorEntity {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int doctorId;
	@Size(min = 3,max = 50,message = "Please enter min 3 Characters and maximum 50 Characters")

	private String doctorName;
	@Min(value = 25,message = "minimum age required is 25 years")
	@Max(value = 60, message = "maximum age is up to 60 years")
	private int doctorAge;
	@NotBlank
	private String doctorSpeciality;

	private int doctorSalary;
	private int hospitalId;
	public int getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}
	public int getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public int getDoctorAge() {
		return doctorAge;
	}
	public void setDoctorAge(int doctorAge) {
		this.doctorAge = doctorAge;
	}
	public String getDoctorSpeciality() {
		return doctorSpeciality;
	}
	public void setDoctorSpeciality(String doctorSpeciality) {
		this.doctorSpeciality = doctorSpeciality;
	}
	public int getDoctorSalary() {
		return doctorSalary;
	}
	public void setDoctorSalary(int doctorSalary) {
		this.doctorSalary = doctorSalary;
	}
	
	}
	
	
	




