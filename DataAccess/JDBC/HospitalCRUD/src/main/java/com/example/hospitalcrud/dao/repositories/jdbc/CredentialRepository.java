package com.example.hospitalcrud.dao.repositories.jdbc;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.utilities.DBConnectionPool;
import com.example.hospitalcrud.dao.utilities.SQLQueries;
import com.example.hospitalcrud.dao.repositories.CredentialDao;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class CredentialRepository implements CredentialDao {

    private final DBConnectionPool connectionPool;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public CredentialRepository(DBConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    @Override
    public void save(Patient patient) {
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement insertCredential = connection.prepareStatement(SQLQueries.INSERT_CREDENTIAL)
        ){
            insertCredential.setString(1, patient.getCredential().getUsername());
            insertCredential.setString(2, patient.getCredential().getPassword());
            insertCredential.setInt(3, patient.getId());
            insertCredential.setNull(4, Types.INTEGER);
            insertCredential.executeUpdate();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
        }
    }

    @Override
    public boolean delete(int id) {
        try (Connection connection = connectionPool.getConnection();
        PreparedStatement deleteCredential = connection.prepareStatement(SQLQueries.DELETE_CREDENTIAL)
        ){
            deleteCredential.setInt(1, id);
            int rowsAffected = deleteCredential.executeUpdate();

            if (rowsAffected == 1)
                return true;

            throw new RuntimeException("No existe el registro con id: " + id);

        } catch(SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return false;
    }

    @Override
    public Credential getUserByName(String username) {
        Credential credential = null;

        try (Connection connection = connectionPool.getConnection();
        PreparedStatement getUserByName = connection.prepareStatement(SQLQueries.SELECT_CREDENTIAL)
        ){
            getUserByName.setString(1, username);
            ResultSet rs = getUserByName.executeQuery();

            if (rs.next()){
                String name = rs.getString("username");
                String password = rs.getString("password");
                int patientId = rs.getInt("patient_id");
                int doctorId = rs.getInt("doctor_id");

                credential = new Credential(name,password,patientId,doctorId);
            }

        }catch (SQLException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return credential;
    }
}
