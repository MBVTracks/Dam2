USE WebStore;

DROP TABLE IF EXISTS MEDICATION;
DROP TABLE IF EXISTS MED_RECORD;
DROP TABLE IF EXISTS CREDENTIAL;
DROP TABLE IF EXISTS PATIENT;
DROP TABLE IF EXISTS DOCTOR;
DROP TABLE IF EXISTS PAYMENT;

CREATE TABLE PATIENT(
                        patient_id INT PRIMARY KEY auto_increment,
                        name VARCHAR(100) NOT NULL,
                        date_of_birth DATE,
                        phone VARCHAR(20)
);
CREATE TABLE DOCTOR(
                       doctor_id INT PRIMARY KEY auto_increment,
                       name VARCHAR(100) NOT NULL,
                       specialization VARCHAR(50),
                       phone VARCHAR(20)
);
CREATE TABLE CREDENTIAL(
                           username VARCHAR(50) UNIQUE NOT NULL,
                           password VARCHAR(100) NOT NULL,
                           patient_id INT,
                           doctor_id INT,

                               CONSTRAINT fk_credential_patient
                               FOREIGN KEY (patient_id)
                                   REFERENCES PATIENT(patient_id)
                                   ON DELETE RESTRICT
                                   ON UPDATE CASCADE,
                           CONSTRAINT fk_credential_doctor
                               FOREIGN KEY (doctor_id)
                                   REFERENCES DOCTOR(doctor_id)
                                   ON DELETE CASCADE
                                   ON UPDATE CASCADE
);
CREATE TABLE MED_RECORD(
                           id INT PRIMARY KEY auto_increment,
                           patient_id INT NOT NULL,
                           doctor_id INT NOT NULL,
                           diagnosis VARCHAR(100) NOT NULL ,
                           date DATE,

                           CONSTRAINT fk_patient
                               FOREIGN KEY (patient_id)
                                   REFERENCES PATIENT(patient_id)
                                   ON DELETE CASCADE
                                   ON UPDATE CASCADE,
                           CONSTRAINT fk_doctor
                               FOREIGN KEY (doctor_id)
                                   REFERENCES DOCTOR(doctor_id)
                                   ON DELETE CASCADE
                                   ON UPDATE CASCADE
);
CREATE TABLE MEDICATION(
                           id INT PRIMARY KEY auto_increment,
                           medication_name VARCHAR(60),
                           med_record_id INT NOT NULL,
                           dosage VARCHAR(60),

                           CONSTRAINT fk_med_record
                               FOREIGN KEY (med_record_id)
                                   REFERENCES MED_RECORD(id)
                                   ON DELETE CASCADE
);
CREATE TABLE PAYMENT(
                        id INT PRIMARY KEY auto_increment,
                        patient_id INT NOT NULL,
                        amount DOUBLE NOT NULL,
                        payment_date DATE,

                        CONSTRAINT fk_patient_id
                            FOREIGN KEY (patient_id)
                                REFERENCES PATIENT(patient_id)
                                ON DELETE CASCADE
);
