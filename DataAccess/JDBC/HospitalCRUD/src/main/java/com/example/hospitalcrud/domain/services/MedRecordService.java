package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.MedRecord;
import com.example.hospitalcrud.dao.model.Medication;
import com.example.hospitalcrud.dao.repositories.jdbc.MedRecordRepository;
import com.example.hospitalcrud.dao.repositories.jdbc.MedicationRepository;
import com.example.hospitalcrud.domain.model.MedRecordUI;
import com.example.hospitalcrud.domain.model.MedicationUI;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class MedRecordService {
    private final MedRecordRepository medRecordRepository;
    private final MedicationRepository medicationRepository;

    public MedRecordService(MedRecordRepository medRecordRepository, MedicationRepository medicationRepository) {
        this.medRecordRepository = medRecordRepository;
        this.medicationRepository = medicationRepository;
    }

    public List<MedRecordUI> getMedRecords(int id){
        List<MedRecordUI> medRecordUI = new ArrayList<>();

        List<MedRecord> medRecords = medRecordRepository.getAll(id);
        List<Medication> medications = medicationRepository.getMedicationByRecord(id);

        medRecords.forEach(mr -> {
            List<MedicationUI> md =
                    medications.stream().filter(
                            m -> m.getMedRecordId() == mr.getId())
                            .map(m -> new MedicationUI(
                                    m.getId(),
                                    m.getMedicationName(),
                                    m.getMedRecordId(),
                                    m.getDosage()
                            ))
                    .toList();

            medRecordUI.add(new MedRecordUI(
                    mr.getId(),
                    mr.getIdPatient(),
                    mr.getIdDoctor(),
                    mr.getDiagnosis(),
                    mr.getDate(),
                    md
            ));
        });

        return medRecordUI;
    }

    public int save(MedRecordUI medRecordUI){
        List<Medication> medications = medRecordUI.getMedications().stream()
                .map(m -> new Medication(
                        m.getMedicationName(),
                        m.getMedRecordId(),
                        m.getDosage()
                ))
                .toList();

        MedRecord medRecord = new MedRecord(
                medRecordUI.getId(),
                medRecordUI.getIdPatient(),
                medRecordUI.getIdDoctor(),
                medRecordUI.getDiagnosis(),
                medRecordUI.getDate(),
                medications
        );
        return medRecordRepository.save(medRecord);
    }

    public void update(MedRecordUI medRecordUI){
        List<Medication> medications = medRecordUI.getMedications().stream()
                .map(m -> new Medication(
                        m.getMedicationName(),
                        m.getMedRecordId(),
                        m.getDosage()
                ))
                .toList();

        MedRecord medRecord = new MedRecord(
                medRecordUI.getId(),
                medRecordUI.getIdPatient(),
                medRecordUI.getIdDoctor(),
                medRecordUI.getDiagnosis(),
                medRecordUI.getDate(),
                medications
        );
        medRecordRepository.update(medRecord);
    }

    public void delete(int id){
        medRecordRepository.delete(id);
    }
}
