package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.repositories.dao.DoctorRepository;
import com.example.hospitalcrud.domain.model.DoctorUI;
import com.example.hospitalcrud.domain.utils.IdManager;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {
    private final IdManager idManager;
    private final DoctorRepository doctorRepository;

    public DoctorService(IdManager idManager, DoctorRepository doctorRepository) {
        this.idManager = idManager;
        this.doctorRepository = doctorRepository;
    }

    public List<DoctorUI> getAll(){
        List<Doctor> doctorList = doctorRepository.getAll();
        List<DoctorUI> doctorUIS = new ArrayList<>();

        idManager.fillDoctorIds(doctorList);

        doctorList.forEach(doctor -> doctorUIS.add(new DoctorUI(
                idManager.getDoctorIds().get(doctor.getId()),
                doctor.getName()
                ))
        );
        return doctorUIS;
    }
}
