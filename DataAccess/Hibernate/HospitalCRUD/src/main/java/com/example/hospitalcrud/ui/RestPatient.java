package com.example.hospitalcrud.ui;

import com.example.hospitalcrud.domain.model.PatientUI;
import com.example.hospitalcrud.domain.services.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestPatient {
    private final PatientService patientService;

    public RestPatient(PatientService patientService) {
        this.patientService = patientService;
    }

    @CrossOrigin(origins = "http://127.0.0.1:5500")
    @GetMapping("/patients/{username}")
    public PatientUI getPatient(@PathVariable String username){
        return patientService.getPatient(username);
    }

    @CrossOrigin(origins = "http://127.0.0.1:5500")
    @GetMapping("/patients")
    public List<PatientUI> getAllPatients(){
        return patientService.getAllPatients();
    }

    @CrossOrigin(origins = "http://127.0.0.1:5500")
    @PostMapping("/patients")
    public int savePatient(@RequestBody PatientUI patientUI){
        return patientService.save(patientUI);
    }

    @CrossOrigin(origins = "http://127.0.0.1:5500")
    @PutMapping("/patients")
    public void updatePatient (@RequestBody PatientUI patientUI) {
        patientService.updatePatient(patientUI);
    }
}
