package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.MedRecord;
import com.example.hospitalcrud.dao.model.Medication;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.model.Role;
import com.example.hospitalcrud.dao.repositories.jpa.MedRecordRepository;
import com.example.hospitalcrud.dao.repositories.jpa.MedicationRepository;
import com.example.hospitalcrud.domain.model.MedRecordUI;
import com.example.hospitalcrud.domain.model.MedicationUI;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class MedRecordService {
    private final CredentialService credentialService;
    private final MedRecordRepository medRecordRepository;
    private final MedicationRepository medicationRepository;

    public MedRecordService(CredentialService credentialService, MedRecordRepository medRecordRepository, MedicationRepository medicationRepository) {
        this.credentialService = credentialService;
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
                            m -> m.getMedRecord().getId() == mr.getId())
                            .map(m -> new MedicationUI(
                                    m.getId(),
                                    m.getMedicationName(),
                                    //m.getMedRecordId(),
                                    m.getDosage()
                            ))
                    .toList();

            medRecordUI.add(new MedRecordUI(
                    mr.getId(),
                    mr.getPatient().getId(),
                    mr.getIdDoctor(),
                    mr.getDiagnosis(),
                    mr.getDate(),
                    md
            ));
        });

        return medRecordUI;
    }

    public int save(MedRecordUI medRecordUI){
        List<Medication> medications;
        medications = getMedications(medRecordUI);

        Patient patient = new Patient();
        patient.setId(medRecordUI.getIdPatient());

        MedRecord medRecord = new MedRecord(
                medRecordUI.getId(),
                medRecordUI.getIdDoctor(),
                medRecordUI.getDiagnosis(),
                medRecordUI.getDate(),
                patient,
                medications
        );

        medications.forEach(m -> m.setMedRecord(medRecord));

        if (credentialService.getCurrentUser().getRole().equals(Role.DOCTOR) &&
                credentialService.getCurrentUser().getDoctor().getId() == medRecordUI.getIdDoctor())
            return medRecordRepository.save(medRecord);
        else
            throw new RuntimeException("Access denied.");
    }

    public void update(MedRecordUI medRecordUI){
        List<Medication> medications = getMedications(medRecordUI);

        Patient patient = new Patient();
        patient.setId(medRecordUI.getIdPatient());

        MedRecord medRecord = new MedRecord(
                medRecordUI.getId(),
                medRecordUI.getIdDoctor(),
                medRecordUI.getDiagnosis(),
                medRecordUI.getDate(),
                patient,
                medications
        );

        medications.forEach(m -> m.setMedRecord(medRecord));

        if (credentialService.getCurrentUser().getRole().equals(Role.DOCTOR) &&
                credentialService.getCurrentUser().getDoctor().getId() == medRecordUI.getIdDoctor())
            medRecordRepository.update(medRecord);
    }

    public void delete(int id) {
        MedRecord medRecord = medRecordRepository.getMedRecord(id);

        if (credentialService.getCurrentUser().getRole().equals(Role.DOCTOR) &&
        credentialService.getCurrentUser().getDoctor().getId() == medRecord.getIdDoctor())
            medRecordRepository.delete(id);
    }

    private List<Medication> getMedications(MedRecordUI medRecordUI) {
        return medRecordUI.getMedications().stream()
                .map(m -> new Medication(
                        m.getMedicationName(),
                        m.getDosage()
                ))
                .toList();
    }
}
