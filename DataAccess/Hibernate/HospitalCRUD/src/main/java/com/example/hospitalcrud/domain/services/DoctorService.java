package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.repositories.jpa.DoctorRepository;
import com.example.hospitalcrud.domain.model.DoctorUI;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<DoctorUI> getAll() {
        List<Doctor> doctorList = doctorRepository.getDoctors();
        List<DoctorUI> doctorUI = new ArrayList<>();

        doctorList.forEach(doctor -> doctorUI.add(new DoctorUI(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization()
                ))
        );

        return doctorUI;
    }
}
