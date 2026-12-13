package org.example.springloginregistroactivmb.dao.repositories.imp;

import jakarta.persistence.EntityManager;
import lombok.extern.log4j.Log4j2;
import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.common.utils.QueriesSQL;
import org.example.springloginregistroactivmb.dao.repositories.UserDao;
import org.example.springloginregistroactivmb.domain.model.User;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Log4j2
@Component
@Repository
public class UserRepository implements UserDao {
    private final EntityManager em;

    public UserRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public User getUserByName(String name) {
        return em.createQuery(QueriesSQL.GET_USER_BY_NAME, User.class)
                .setParameter(Constants.NAME, name)
                .getSingleResultOrNull();
    }

    @Override
    public User getUserByCode(String code) {
        return em.createQuery(QueriesSQL.GET_USER_BY_CODE, User.class)
                .setParameter(Constants.CODE, code)
                .getSingleResultOrNull();
    }

    @Override
    public void register(User user) {
        em.persist(user);
    }
}
