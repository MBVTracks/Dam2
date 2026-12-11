package com.example.hospitalcrud.dao.utilities;

public class SQLQueries {
    public static final String SELECT_PATIENT = "SELECT * FROM PATIENT";
    public static final String INSERT_PATIENT = "INSERT INTO PATIENT(name, birthDate, phone) VALUES(?, ?, ?)";
    public static final String UPDATE_PATIENT = "UPDATE PATIENT SET NAME = ?, BIRTH_DATE = ?, PHONE = ? WHERE ID = ?";
    public static final String DELETE_PATIENT = "DELETE FROM PATIENT WHERE ID = ?";

    public static final String SELECT_DOCTOR = "SELECT * FROM DOCTOR";

    public static final String SELECT_MED_RECORD = "SELECT * FROM MED_RECORD WHERE patient_id = ?";
    public static final String INSERT_MED_RECORD = "INSERT INTO MED_RECORD(patient_id, doctor_id, diagnosis, date) VALUES(?, ?, ?, ?)";
    public static final String UPDATE_MED_RECORD = "UPDATE MED_RECORD SET DIAGNOSIS = ?, DATE = ? WHERE ID = ?";
    public static final String DELETE_MED_RECORD = "DELETE FROM MED_RECORD WHERE ID = ?";

    public static final String INSERT_CREDENTIAL = "INSERT INTO CREDENTIAL(username, password, role, id) VALUES(?, ?, ?, ?)";
    public static final String DELETE_CREDENTIAL = "DELETE FROM CREDENTIAL WHERE patient_id = ?";
    public static final String SELECT_CREDENTIAL = "SELECT * FROM CREDENTIAL WHERE username = ?";

    public static final String INSERT_MEDICATION = "INSERT INTO MEDICATION(medication_name, med_record_id, dosage) VALUES(?, ?, ?)";
    public static final String DELETE_MEDICATION = "DELETE FROM MEDICATION WHERE med_record_id = ?";
    public static final String SELECT_MEDICATION = "SELECT * FROM MEDICATION where med_record_id = ?";

    public static final String SELECT_PAYMENT = "SELECT SUM(amount), patient_id FROM PAYMENT GROUP BY patient_id";
}
