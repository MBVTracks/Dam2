package com.example.hospitalcrud.ui;

import com.example.hospitalcrud.domain.model.DoctorUI;
import com.example.hospitalcrud.domain.model.MedRecordUI;
import com.example.hospitalcrud.domain.services.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class RestDoctor {
    private final DoctorService doctorService;

    public RestDoctor(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
    @GetMapping("/patients/doctors")
    public List<DoctorUI> index(){
        return doctorService.getAll();
    }
    //Add
//    @PostMapping("/patients/doctors")
//    public int addMedRecord(@RequestBody DoctorUI doctorUI){
//        return doctorService.(doctorUI);
//    }
}
