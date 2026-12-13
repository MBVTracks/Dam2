package org.example.springloginregistroactivmb.dao.repositories;

import org.example.springloginregistroactivmb.domain.model.Role;

public interface RoleDao {
    Role getRoleByRoleName(String name);
}
