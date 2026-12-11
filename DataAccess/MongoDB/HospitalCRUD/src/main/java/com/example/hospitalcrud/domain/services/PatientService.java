package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.model.Payment;
import com.example.hospitalcrud.dao.repositories.dao.PatientRepository;
import com.example.hospitalcrud.dao.repositories.dao.PaymentRepository;
import com.example.hospitalcrud.domain.model.PatientUI;
import com.example.hospitalcrud.domain.utils.IdManager;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    private final IdManager idManager;
    private final PaymentRepository paymentRepository;
    private final PatientRepository patientRepository;
    private final CredentialService credentialService;

    public PatientService(IdManager idManager, PaymentRepository paymentRepository, PatientRepository patientRepository, CredentialService credentialService) {
        this.idManager = idManager;
        this.paymentRepository = paymentRepository;
        this.patientRepository = patientRepository;
        this.credentialService = credentialService;
    }

    public List<PatientUI> getPatients(){
        List<PatientUI> patientUI = new ArrayList<>();
        List<Patient> patients = patientRepository.getAll();

        idManager.fillPatientIds(patients);

        for (Patient pa : patients) {
            double amount = 0;
            List<Payment> payments = paymentRepository.getPaymentsByPatient(pa.getId());

            for (Payment p : payments){
                amount += p.getAmount();
            }

            patientUI.add(new PatientUI(
                    idManager.getPatientIntId(pa.getId()),
                    pa.getName(),
                    pa.getBirthDate(),
                    pa.getPhone(),
                    amount
            ));
        }

        return patientUI;
    }

    public ObjectId save(PatientUI patientUI){ //Add.
        Patient patient = new Patient(
                idManager.getPatientObjectId(patientUI.getId()),
                patientUI.getName(),
                patientUI.getBirthDate(),
                patientUI.getPhone(),
                patientUI.getPaid()
        );

        ObjectId newId = patientRepository.save(patient);

        if (newId != null) {
            try {
                Credential credential = new Credential(patientUI.getName(), patientUI.getPassword(), "PATIENT");
                credentialService.save(credential);
            } catch (RuntimeException e) {
                deletePatient(idManager.getPatientIntId(newId));
                throw new RuntimeException("User already exist!");
            }
        }

        return newId;
    }

    public void updatePatient(PatientUI patientUI){
        Patient patient = new Patient(
                idManager.getPatientObjectId(patientUI.getId()),
                patientUI.getName(),
                patientUI.getBirthDate(),
                patientUI.getPhone(),
                patientUI.getPaid()
        );

        patientRepository.update(patient);
    }

    public boolean delete(int id) {
        return patientRepository.delete(
                idManager.getPatientObjectId(id),
                true
        );
    }

    private void deletePatient(int id) {
        patientRepository.delete(
                idManager.getPatientObjectId(id),
                true
        );
    }
}
