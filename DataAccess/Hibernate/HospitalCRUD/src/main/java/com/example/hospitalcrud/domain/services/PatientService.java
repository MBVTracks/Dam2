package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.model.Payment;
import com.example.hospitalcrud.dao.model.Role;
import com.example.hospitalcrud.dao.repositories.jpa.PatientRepository;
import com.example.hospitalcrud.dao.repositories.jpa.PaymentRepository;
import com.example.hospitalcrud.domain.model.PatientUI;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    private final CredentialService credentialService;
    private final PatientRepository patientRepository;
    private final PaymentRepository paymentRepository;

    public PatientService(CredentialService credentialService, PatientRepository patientRepository, PaymentRepository paymentRepository) {
        this.credentialService = credentialService;
        this.patientRepository = patientRepository;
        this.paymentRepository = paymentRepository;
    }

    public PatientUI getPatient(String username) {
        double amount = 0;
        Patient patient = patientRepository.getPatient(username);
        List<Payment> payments = paymentRepository.getPaymentsByPatient();

        for (Payment p : payments ){
            if (p.getIdPatient() == patient.getId()){
                amount += p.getAmount();
            }
        }

        PatientUI patientUI = new PatientUI(patient.getId(),
                patient.getName(),
                patient.getBirthDate(),
                patient.getPhone(),
                amount,
                patient.getCredential());

        if (credentialService.getCurrentUser().getPatient().getId() == patientUI.getId() && credentialService.getCurrentUser().getRole().equals(Role.PATIENT)) {
            return patientUI;
        }
        else
            return null;
    }

    public List<PatientUI> getAllPatients() {
        List<PatientUI> patientsUI = new ArrayList<>();
        List<Patient> patients = patientRepository.getAllPatients();
        List<Payment> payments = paymentRepository.getPaymentsByPatient();

        for (Patient pa : patients) {
            double amount = 0;

            for (Payment p : payments){
                if (p.getIdPatient() == pa.getId()){
                    amount += p.getAmount();
                }
            }

            patientsUI.add(new PatientUI(
                    pa.getId(),
                    pa.getName(),
                    pa.getBirthDate(),
                    pa.getPhone(),
                    amount,
                    pa.getCredential()
            ));
        }

        if (credentialService.getCurrentUser().getRole().equals(Role.DOCTOR))
            return patientsUI;
        else
            return null;
    }

    public int save(PatientUI patientUI){//Add.
        if (credentialService.getCurrentUser().getRole().equals(Role.DOCTOR)) {
            Patient patient = new Patient(patientUI.getId(),
                    patientUI.getName(),
                    patientUI.getBirthDate(),
                    patientUI.getPhone(),
                    patientUI.getCredential()
            );
            return patientRepository.save(patient);
        }
        else
            throw new RuntimeException("Only doctors can add patients");
    }

    public void updatePatient(PatientUI patientUI) {
        if (credentialService.getCurrentUser().getRole().equals(Role.DOCTOR)){
            Patient patient = new Patient(patientUI.getId(),
                    patientUI.getName(),
                    patientUI.getBirthDate(),
                    patientUI.getPhone(),
                    patientUI.getCredential()
            );

            patientRepository.update(patient);

        } else if (credentialService.getCurrentUser().getPatient().getId() == patientUI.getId()
                && credentialService.getCurrentUser().getRole().equals(Role.PATIENT)) {
            Patient patient = new Patient(patientUI.getId(),
                    patientUI.getName(),
                    patientUI.getBirthDate(),
                    patientUI.getPhone(),
                    patientUI.getCredential()
            );

            patientRepository.update(patient);
        }
    }
}
