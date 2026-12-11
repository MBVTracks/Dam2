package com.example.hospitalcrud.dao.repositories.jdbc;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.dao.model.Medication;
import com.example.hospitalcrud.dao.utilities.SQLQueries;
import com.example.hospitalcrud.dao.model.MedRecord;
import com.example.hospitalcrud.dao.repositories.MedRecordDao;
import com.example.hospitalcrud.dao.utilities.DBConnectionPool;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class MedRecordRepository implements MedRecordDao {

    private final DBConnectionPool connectionPool;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public MedRecordRepository(DBConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    @Override
    public List<MedRecord> getAll(int id) {
        List<MedRecord> medRecordList = new ArrayList<>();

        try(Connection connection = connectionPool.getConnection();
            PreparedStatement statement = connection.prepareStatement(SQLQueries.SELECT_MED_RECORD)
            ) {

            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();

            while(rs.next()){
                MedRecord medRecord = mapper(rs);
                medRecordList.add(medRecord);
            }

        } catch (SQLException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }
        return medRecordList;
    }

    private MedRecord mapper(ResultSet resultSet) throws SQLException {
        int idMedRecord = resultSet.getInt("id");
        int idPatient = resultSet.getInt("patient_id");
        int idDoctor = resultSet.getInt("doctor_id");
        String diagnosis = resultSet.getString("diagnosis");
        LocalDate date = resultSet.getDate("date").toLocalDate();

        return new MedRecord(idMedRecord, idPatient, idDoctor, diagnosis, date, null);
    }

    @Override
    public int save(MedRecord medRecord) { //Add.
        try(Connection connection = connectionPool.getConnection()
        ){
            connection.setAutoCommit(false);

            try(PreparedStatement insertMedRecordStatement = connection.prepareStatement(SQLQueries.INSERT_MED_RECORD, Statement.RETURN_GENERATED_KEYS);
            PreparedStatement insertMedication = connection.prepareStatement(SQLQueries.INSERT_MEDICATION)) {
                insertMedRecordStatement.setInt(1, medRecord.getIdPatient());
                insertMedRecordStatement.setInt(2, medRecord.getIdDoctor());
                insertMedRecordStatement.setString(3, medRecord.getDiagnosis());
                insertMedRecordStatement.setDate(4, Date.valueOf(medRecord.getDate()));
                insertMedRecordStatement.executeUpdate();

                ResultSet rs = insertMedRecordStatement.getGeneratedKeys();

                int medRecordId;

                if (rs.next()) {
                    medRecordId = rs.getInt(1);
                    medRecord.setId(medRecordId);
                } else
                    throw new SQLException("No hay un ID generado para este registro médico.");

                if (medRecord.getMedications() != null){
                    for (Medication m: medRecord.getMedications()){
                        insertMedication.setString(1, m.getMedicationName());
                        insertMedication.setInt(2, medRecordId);
                        insertMedication.setString(3, m.getDosage());
                        insertMedication.addBatch();
                    }
                }
                insertMedication.executeBatch();

                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                logger.log(Level.SEVERE, exception.getMessage(), exception);
            }
        } catch (SQLException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }
        return medRecord.getId();
    }

    @Override
    public void update(MedRecord medRecord) {
        try(Connection connection = connectionPool.getConnection()
        ) {
            connection.setAutoCommit(false);

            try(PreparedStatement updateMedRecord = connection.prepareStatement(SQLQueries.UPDATE_MED_RECORD);
            PreparedStatement deleteMedication = connection.prepareStatement(SQLQueries.DELETE_MEDICATION);
            PreparedStatement insertMedication = connection.prepareStatement(SQLQueries.INSERT_MEDICATION))
            {
                updateMedRecord.setString(1, medRecord.getDiagnosis());
                updateMedRecord.setDate(2, Date.valueOf(medRecord.getDate()));
                updateMedRecord.setInt(3, medRecord.getId());
                int rowsAffected = updateMedRecord.executeUpdate();

                if (rowsAffected == 0){
                    throw new RuntimeException("No existe ningún informe médico con id: " + medRecord.getId());
                }

                deleteMedication.setInt(1, medRecord.getId());
                deleteMedication.executeUpdate();

                if (medRecord.getMedications() != null){
                    for (Medication m : medRecord.getMedications()){
                        insertMedication.setString(1, m.getMedicationName());
                        insertMedication.setInt(2, medRecord.getId());
                        insertMedication.setString(3, m.getDosage());
                        insertMedication.addBatch();
                    }
                }
                insertMedication.executeBatch();

                connection.commit();
            } catch (SQLException ex) {
                connection.rollback();
                logger.log(Level.SEVERE, ex.getMessage(), ex);
            }
        } catch(SQLException exception){
            logger.log(Level.SEVERE, exception.getMessage(), exception);
        }
    }

    @Override
    public int delete(int id) {
        int rowsAffected = 0;

        try (Connection connection = connectionPool.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(SQLQueries.DELETE_MED_RECORD)) {
            preparedStatement.setInt(1, id);

            rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected == 0)
                throw new RuntimeException("No existe ningún informe médico con id " + id);
        } catch (SQLException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }

        return rowsAffected;
    }
}
