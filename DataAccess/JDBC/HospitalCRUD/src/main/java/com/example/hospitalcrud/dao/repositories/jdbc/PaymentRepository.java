package com.example.hospitalcrud.dao.repositories.jdbc;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.dao.model.Payment;
import com.example.hospitalcrud.dao.repositories.PaymentDao;
import com.example.hospitalcrud.dao.utilities.DBConnectionPool;
import com.example.hospitalcrud.dao.utilities.SQLQueries;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class PaymentRepository implements PaymentDao {

    private final DBConnectionPool connectionPool;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public PaymentRepository(DBConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    @Override
    public List<Payment> getPaymentsByPatient() {
        List<Payment> payments = new ArrayList<>();

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement selectPayment = connection.prepareStatement(SQLQueries.SELECT_PAYMENT)
        ) {
            ResultSet rs = selectPayment.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                int patientId = rs.getInt("patient_id");
                double amount = rs.getDouble("amount");
                LocalDate date = rs.getDate("paymentDate").toLocalDate();

                Payment payment = new Payment(id, patientId, amount, date);
                payments.add(payment);
            }

        } catch (SQLException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }
        return payments;
    }
}
