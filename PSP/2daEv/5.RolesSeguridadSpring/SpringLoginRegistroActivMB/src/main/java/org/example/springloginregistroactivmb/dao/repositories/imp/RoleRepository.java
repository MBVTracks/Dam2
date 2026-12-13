package org.example.springloginregistroactivmb.dao.repositories.imp;

import jakarta.persistence.EntityManager;
import lombok.extern.log4j.Log4j2;
import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.common.utils.QueriesSQL;
import org.example.springloginregistroactivmb.dao.repositories.RoleDao;
import org.example.springloginregistroactivmb.domain.model.Role;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Log4j2
@Component
@Repository
public class RoleRepository implements RoleDao {
    private final EntityManager em;

    public RoleRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public Role getRoleByRoleName(String name) {
        return em.createQuery(QueriesSQL.GET_ROLE_BY_NAME, Role.class)
                .setParameter(Constants.NAME, name)
                .getSingleResultOrNull();
    }
}
