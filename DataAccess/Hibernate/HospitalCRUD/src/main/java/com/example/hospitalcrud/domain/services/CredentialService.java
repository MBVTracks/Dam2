package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.repositories.jpa.CredentialRepository;
import org.springframework.stereotype.Service;

@Service
public class CredentialService {
    private Credential currentUser = null;
    private final CredentialRepository credentialRepository;

    public CredentialService(CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }

    public Credential login(String username, String password){
        Credential log = credentialRepository.getUserByName(username);

        if (log == null)
            return null;
        else {
            if (log.getPassword().equals(password)){
                currentUser = log;
                return currentUser;
            }
        }

        return null;
    }

    public Credential getCurrentUser() {
        return currentUser;
    }
}
