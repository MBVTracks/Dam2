package com.example.hospitalcrud.dao.repositories.jdbc;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.dao.mappers.PatientMap;
import com.example.hospitalcrud.dao.utilities.SQLQueries;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.repositories.PatientDao;
import com.example.hospitalcrud.dao.utilities.DBConnectionPool;
import com.example.hospitalcrud.domain.error.DUPLICATED_USERNAME;
import com.example.hospitalcrud.domain.error.FOREIGN_KEY;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class PatientRepository implements PatientDao {

    private final PatientMap map;
    private final DBConnectionPool connectionPool;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public PatientRepository(PatientMap map, DBConnectionPool connectionPool) {
        this.map = map;
        this.connectionPool = connectionPool;
    }

    @Override
    public List<Patient> getAll() {
        List<Patient> patients = new ArrayList<>();

        try (Connection connection = connectionPool.getConnection();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(SQLQueries.SELECT_PATIENT)) {
            while(rs.next()) {
                Patient patient = map.mapper(rs);
                patients.add(patient);
            }
        } catch (SQLException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }
        return patients;
    }

    @Override
    public int save(Patient patient) {
        try(Connection connection = connectionPool.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement insertPatient = connection.prepareStatement(SQLQueries.INSERT_PATIENT, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement insertCredential = connection.prepareStatement(SQLQueries.INSERT_CREDENTIAL)) {

                insertPatient.setString(1, patient.getName());
                insertPatient.setDate(2, Date.valueOf(patient.getBirthDate()));
                insertPatient.setString(3, patient.getPhone());
                insertPatient.executeUpdate();

                ResultSet rs = insertPatient.getGeneratedKeys();

                int patientId;

                if (rs.next()){
                    patientId = rs.getInt(1);
                    patient.setId(patientId);
                } else
                    throw new SQLException("No hay un ID generado para este paciente.");

                insertCredential.setString(1, patient.getCredential().getUsername());
                insertCredential.setString(2, patient.getCredential().getPassword());
                insertCredential.setInt(3, patientId);
                insertCredential.executeUpdate();

                connection.commit();
            } catch (SQLIntegrityConstraintViolationException e) {
                connection.rollback();
                logger.log(Level.SEVERE, e.getMessage(), e);
                throw new DUPLICATED_USERNAME();
            } catch (SQLException ex) {
                connection.rollback();
                logger.log(Level.SEVERE, ex.getMessage(), ex);
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return patient.getId();
    }

    @Override
    public void update(Patient patient) {
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueries.UPDATE_PATIENT)) {
            preparedStatement.setString(1, patient.getName());
            preparedStatement.setDate(2, Date.valueOf(patient.getBirthDate()));
            preparedStatement.setString(3, patient.getPhone());
            preparedStatement.setInt(4, patient.getId());

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected == 0){
                throw new RuntimeException("No existe ningún paciente con id " + patient.getId());
            }
        } catch (SQLException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }
    }

    @Override
    public int delete(int id, boolean confirm) {
        int rowsAffected = 0;

        if (!confirm)
            return 0;

        try (Connection connection = connectionPool.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement deletePatient = connection.prepareStatement(SQLQueries.DELETE_PATIENT);
                 PreparedStatement deleteCredential = connection.prepareStatement(SQLQueries.DELETE_CREDENTIAL)
            ) {
                deleteCredential.setInt(1, id);
                deleteCredential.executeUpdate();

                deletePatient.setInt(1, id);
                rowsAffected = deletePatient.executeUpdate();

                if (rowsAffected == 0) {
                    throw new RuntimeException("No existe ningún paciente con id " + id);
                }

                connection.commit();
            } catch (SQLIntegrityConstraintViolationException e) {
                connection.rollback();
                logger.log(Level.SEVERE, e.getMessage(), e);
                throw new FOREIGN_KEY();
            } catch (SQLException ex) {
                connection.rollback();
                logger.log(Level.SEVERE, ex.getMessage(), ex);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rowsAffected;
    }
}
