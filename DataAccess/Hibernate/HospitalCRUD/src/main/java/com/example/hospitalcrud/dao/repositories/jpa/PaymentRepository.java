package com.example.hospitalcrud.dao.repositories.jpa;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.config.ConfigJPA;
import com.example.hospitalcrud.dao.model.Payment;
import com.example.hospitalcrud.dao.repositories.PaymentDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class PaymentRepository implements PaymentDao {
    private final ConfigJPA configJPA;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public PaymentRepository(ConfigJPA configJPA) {
        this.configJPA = configJPA;
    }

    @Override
    public List<Payment> getPaymentsByPatient() {
        List<Payment> payments = new ArrayList<>();

        try (EntityManager em = configJPA.getEntityManager()) {
            payments = em.createQuery("SELECT new Payment (SUM(p.amount), p.idPatient) FROM Payment p GROUP BY p.idPatient", Payment.class)
                    .getResultList();
        } catch (PersistenceException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return payments;
    }
}
