package com.example.hospitalcrud.dao.repositories.jdbc;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.dao.utilities.SQLQueries;
import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.repositories.DoctorDao;
import com.example.hospitalcrud.dao.utilities.DBConnectionPool;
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
public class DoctorRepository implements DoctorDao {

    private final DBConnectionPool connectionPool;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public DoctorRepository(DBConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    @Override
    public List<Doctor> getAll() {
        List<Doctor> doctorList = new ArrayList<>();

        try (Connection connection = connectionPool.getConnection();
             Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = statement.executeQuery(SQLQueries.SELECT_DOCTOR)) {

            while(rs.next()){
                int idDoctor = rs.getInt("doctor_id");
                String nameDoctor = rs.getString("name");
                String specialization = rs.getString("specialization");

                Doctor doctor = new Doctor(idDoctor, nameDoctor, specialization, null);
                doctorList.add(doctor);
            }

        } catch (SQLException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }
        return doctorList;
    }
}
