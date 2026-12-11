package com.example.hospitalcrud.dao.repositories.jdbc;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.dao.model.Medication;
import com.example.hospitalcrud.dao.repositories.MedicationDao;
import com.example.hospitalcrud.dao.utilities.DBConnectionPool;
import com.example.hospitalcrud.dao.utilities.SQLQueries;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class MedicationRepository implements MedicationDao {

    private final DBConnectionPool connectionPool;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public MedicationRepository(DBConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    @Override
    public List<Medication> getMedicationByRecord(int id) {
        List<Medication> medications = new ArrayList<>();

        try(Connection connection = connectionPool.getConnection();
            PreparedStatement selectMedication = connection.prepareStatement(SQLQueries.SELECT_MEDICATION)
        ) {

            selectMedication.setInt(1, id);
            ResultSet rs = selectMedication.executeQuery();

            while (rs.next()){
                //int medicationId = rs.getInt("id");
                String medicationName = rs.getString("medication_name");
                int medRecordId = rs.getInt("med_record_id");
                String dosage = rs.getString("dosage");

                Medication med = new Medication(medicationName, medRecordId, dosage);
                medications.add(med);
            }

        } catch (SQLException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }
        return medications;
    }
}
