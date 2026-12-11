
INSERT INTO PATIENT (name, date_of_birth, phone)
VALUES('John Smith','1990-01-01','123456789'),
      ('Jane Doe','1990-02-02','987654321'),
      ('Alice Johnson','1990-03-03','456789123'),
      ('Bob Brown','1990-04-04','789123456'),
      ('Charlie White','1990-05-05','32165498');

INSERT INTO DOCTOR(name, specialization)
VALUES('Dr. John Smith', 'Cardiologist'),
      ('Dr. Sarah Johnson', 'Neurologist'),
      ('Dr. Michael Brown', 'Pediatrician'),
      ('Dr. Emily Davis', 'Dermatologist'),
      ('Dr. James Wilson', 'Oncologist');

INSERT INTO MED_RECORD(id,patient_id, doctor_id, diagnosis, date)
VALUES(1,1, 1, 'Diabetes','2009-01-01'),
      (2,1,1,'High Blood Pressure','2009-01-01');

INSERT INTO MEDICATION(med_record_id, medication_name)
VALUES(1,'Insulin'),
      (1,'Glyburide'),
      (2,'Hydrochlorothiazide');

INSERT INTO CREDENTIAL(patient_id, doctor_id, username, password)
VALUES(-1,null,'root', 'root'),
      (1,null,'john01', 'john01'),
      (null,100,'drj01','doc01');