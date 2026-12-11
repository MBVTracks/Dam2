package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.model.Payment;
import com.example.hospitalcrud.dao.repositories.jdbc.PatientRepository;
import com.example.hospitalcrud.dao.repositories.jdbc.PaymentRepository;
import com.example.hospitalcrud.domain.model.PatientUI;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final PaymentRepository paymentRepository;

    public PatientService(PatientRepository patientRepository, PaymentRepository paymentRepository) {
        this.patientRepository = patientRepository;
        this.paymentRepository = paymentRepository;
    }

    public List<PatientUI> getPatients(){
        List<PatientUI> patientUI = new ArrayList<>();
        List<Patient> patients = patientRepository.getAll();
        List<Payment> payments = paymentRepository.getPaymentsByPatient();

        for (Patient pa : patients) {
            double amount = 0;
            for (Payment p : payments){
                if (p.getIdPatient() == pa.getId()){
                    amount += p.getAmount();
                }
            }
            Credential credential = pa.getCredential();
            patientUI.add(new PatientUI(
                    pa.getId(),
                    pa.getName(),
                    pa.getBirthDate(),
                    pa.getPhone(),
                    amount,
                    credential
            ));
        }

        return patientUI;
    }

    public int save(PatientUI patientUI){ //Add.
        Patient patient = new Patient(patientUI.getId(),
                patientUI.getName(),
                patientUI.getBirthDate(),
                patientUI.getPhone(),
                new Credential(patientUI.getCredential().getUsername(),patientUI.getCredential().getPassword(),patientUI.getCredential().getPatientId(),patientUI.getCredential().getDoctorId())
        );
        return patientRepository.save(patient);
    }
    public void updatePatient(PatientUI patientUI){
        Patient patient = new Patient(patientUI.getId(),
                patientUI.getName(),
                patientUI.getBirthDate(),
                patientUI.getPhone()
        );
        patientRepository.update(patient);
    }
    public void delete(int id, boolean confirm){
        patientRepository.delete(id, confirm);
    }
}
