package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Credential;
import org.bson.types.ObjectId;

public interface CredentialDao {

    ObjectId save(Credential credential);
    boolean delete(ObjectId id);
    Credential getUser(Credential credential);


}
