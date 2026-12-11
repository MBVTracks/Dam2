package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.model.MedRecord;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.repositories.dao.DoctorRepository;
import com.example.hospitalcrud.dao.repositories.dao.MedRecordRepository;
import com.example.hospitalcrud.dao.repositories.dao.PatientRepository;
import com.example.hospitalcrud.domain.model.MedRecordUI;
import com.example.hospitalcrud.domain.utils.IdManager;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class MedRecordService {
    private final IdManager idManager;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final MedRecordRepository medRecordRepository;

    public MedRecordService(IdManager idManager, DoctorRepository doctorRepository, PatientRepository patientRepository, MedRecordRepository medRecordRepository) {
        this.idManager = idManager;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.medRecordRepository = medRecordRepository;
    }

    public List<MedRecordUI> getMedRecords(int patientId) {
        List<Doctor> doctors = doctorRepository.getAll();
        idManager.fillDoctorIds(doctors);
        List<Patient> patients = patientRepository.getAll();
        idManager.fillPatientIds(patients);

        ObjectId patientObjectId = idManager.getPatientObjectId(patientId);

        List<MedRecord> medRecords = medRecordRepository.getAll(patientObjectId);
        idManager.fillMedicalRecordsIds(medRecords);

        List<MedRecordUI> medRecordUIS = new ArrayList<>();

        medRecords.forEach(medRecord -> medRecordUIS.add(new MedRecordUI(
                idManager.getMedicalRecordsIds().get(medRecord.getId()),
                patientId,
                idManager.getDoctorIntId(medRecord.getDoctorId()),
                medRecord.getDiagnosis(),
                medRecord.getDate(),
                medRecord.getMedications())
                )
        );

        return medRecordUIS;
    }

    public int save(MedRecordUI medRecordUI){
        MedRecord medRecord = new MedRecord(
                idManager.getMedicalRecordObjectId(medRecordUI.getId()),
                idManager.getPatientObjectId(medRecordUI.getIdPatient()),
                idManager.getDoctorObjectId(medRecordUI.getIdDoctor()),
                medRecordUI.getDiagnosis(),
                medRecordUI.getDate(),
                medRecordUI.getMedications()
        );

        ObjectId generatedId = medRecordRepository.save(
                medRecord
        );

        idManager.addMedicalRecordId(generatedId);

        return idManager.getMedicalRecordIntId(generatedId) - 1;
    }

    public void update(MedRecordUI medRecordUI){
        MedRecord medRecord = new MedRecord(
                idManager.getMedicalRecordObjectId(medRecordUI.getId()),
                idManager.getPatientObjectId(medRecordUI.getIdPatient()),
                idManager.getDoctorObjectId(medRecordUI.getIdDoctor()),
                medRecordUI.getDiagnosis(),
                medRecordUI.getDate(),
                medRecordUI.getMedications()
        );
        medRecordRepository.update(medRecord);
    }

    public void delete(int id){
        medRecordRepository.delete(idManager.getMedicalRecordObjectId(id));
    }
}
