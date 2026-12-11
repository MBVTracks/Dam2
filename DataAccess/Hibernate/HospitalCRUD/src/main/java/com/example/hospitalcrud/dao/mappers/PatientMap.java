package com.example.hospitalcrud.dao.mappers;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.model.Patient;
import org.springframework.stereotype.Component;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

@Component
public class PatientMap {
    public Patient mapper(ResultSet rs) throws SQLException {
        int idPatient = rs.getInt("patient_id");
        String namePatient = rs.getString("name");
        LocalDate date = rs.getDate("date_of_birth").toLocalDate();
        String phone = rs.getString("phone");

        return new Patient(idPatient, namePatient, date, phone, new Credential());
    }
}
