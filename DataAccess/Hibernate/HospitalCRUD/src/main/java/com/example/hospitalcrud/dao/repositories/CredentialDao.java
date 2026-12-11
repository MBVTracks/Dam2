package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.model.Patient;


public interface CredentialDao {
    void save(Credential credential);
    boolean delete (int id);
    Credential getUserByName(String username);
}
