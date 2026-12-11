package com.example.hospitalcrud.ui;

import com.example.hospitalcrud.domain.model.MedRecordUI;
import com.example.hospitalcrud.domain.services.MedRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class RestMedicalRecord {
    private final MedRecordService medRecordService;

    public RestMedicalRecord(MedRecordService medRecordService) {
        this.medRecordService = medRecordService;
    }

    //Find patient medRecords
    @GetMapping("/patients/{idPatient}/medRecords")
    public List<MedRecordUI> getAll(@PathVariable int idPatient){
        return medRecordService.getMedRecords(idPatient).stream()
                .filter(record -> record.getIdPatient() == idPatient)
                .collect(Collectors.toList());
    }
    //Add
    @PostMapping("/patients/medRecords")
    public int addMedRecord(@RequestBody MedRecordUI medRecordUI) {
        return medRecordService.save(medRecordUI);
    }
    //Update
    @PutMapping("/patients/medRecords")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateMedRecord(@RequestBody MedRecordUI medRecordUI){
        medRecordService.update(medRecordUI);
    }
    //Delete
    @DeleteMapping("patients/medRecords/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMedRecord(@PathVariable int id){
        medRecordService.delete(id);
    }
}
